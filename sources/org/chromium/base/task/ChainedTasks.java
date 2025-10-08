package org.chromium.base.task;

import android.util.Pair;
import java.util.Iterator;
import java.util.LinkedList;
import org.chromium.base.TraceEvent;

/* loaded from: classes11.dex */
public class ChainedTasks {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private volatile boolean mCanceled;
    private boolean mFinalized;
    private final LinkedList<Pair<Integer, Runnable>> mTasks = new LinkedList<>();
    private int mIterationIdForTesting = PostTask.sTestIterationForTesting;
    private final Runnable mRunAndPost = new Runnable() { // from class: org.chromium.base.task.ChainedTasks.1
        @Override // java.lang.Runnable
        public void run() {
            if (ChainedTasks.this.mIterationIdForTesting != PostTask.sTestIterationForTesting) {
                ChainedTasks.this.cancel();
            }
            if (ChainedTasks.this.mCanceled) {
                return;
            }
            Pair pair = (Pair) ChainedTasks.this.mTasks.pop();
            TraceEvent traceEventScoped = TraceEvent.scoped("ChainedTask.run: ".concat(((Runnable) pair.second).getClass().getName()));
            try {
                ((Runnable) pair.second).run();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                if (ChainedTasks.this.mTasks.isEmpty()) {
                    return;
                }
                PostTask.postTask(((Integer) ((Pair) ChainedTasks.this.mTasks.peek()).first).intValue(), this);
            } catch (Throwable th6) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0() {
        Iterator<Pair<Integer, Runnable>> it = this.mTasks.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next().second).run();
            if (this.mCanceled) {
                return;
            }
        }
    }

    public void add(int i16, Runnable runnable) {
        synchronized (this.mTasks) {
            this.mTasks.add(new Pair<>(Integer.valueOf(i16), runnable));
        }
    }

    public void cancel() {
        synchronized (this.mTasks) {
            this.mFinalized = true;
            this.mCanceled = true;
        }
    }

    public void start(boolean z16) {
        synchronized (this.mTasks) {
            this.mFinalized = true;
        }
        if (this.mTasks.isEmpty()) {
            return;
        }
        if (z16) {
            PostTask.runOrPostTask(((Integer) this.mTasks.peek().first).intValue(), new Runnable() { // from class: org.chromium.base.task.ChainedTasks$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321542d.lambda$start$0();
                }
            });
        } else {
            PostTask.postTask(((Integer) this.mTasks.peek().first).intValue(), this.mRunAndPost);
        }
    }
}
