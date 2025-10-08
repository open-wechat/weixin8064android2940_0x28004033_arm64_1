package com.tencent.mm.ui.recyclerview;

import android.os.Looper;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import o35.r;
import oh5.f0;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/ui/recyclerview/SynchronizedAdapter;", "Landroidx/recyclerview/widget/h3;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/c2;", "Landroid/view/View;", "itemView", "", "isAsyncView", "holder", "", "position", "", "", "payloads", "Loh5/f0;", "onBindViewHolder", "(Landroidx/recyclerview/widget/h3;ILjava/util/List;)V", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "isEnableSynchronized", "Z", "()Z", "setEnableSynchronized", "(Z)V", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class SynchronizedAdapter<T extends h3> extends c2 {
    private boolean isEnableSynchronized;
    private final ReentrantLock lock = new ReentrantLock();

    private final boolean isAsyncView(View itemView) {
        return o.b(itemView.getTag(R.id.f39091c5), 1);
    }

    /* renamed from: isEnableSynchronized, reason: from getter */
    public final boolean getIsEnableSynchronized() {
        return this.isEnableSynchronized;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(T holder, int position, List<Object> payloads) {
        Object objM311constructorimpl;
        o.g(holder, "holder");
        o.g(payloads, "payloads");
        if (!this.isEnableSynchronized) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            this.lock.lock();
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    super.onBindViewHolder(holder, position, payloads);
                    objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                HashMap map = r.f316418h;
                String str = (String) r.f316418h.get(Integer.valueOf(hashCode()));
                StringBuilder sb6 = new StringBuilder("[onBindViewHolder] waitLock=");
                sb6.append(jNanoTime2);
                sb6.append("ns position=");
                sb6.append(position);
                sb6.append(" isAsyncView=");
                View itemView = holder.itemView;
                o.f(itemView, "itemView");
                sb6.append(isAsyncView(itemView));
                sb6.append(" throwable=");
                sb6.append(thM314exceptionOrNullimpl != null ? thM314exceptionOrNullimpl.getMessage() : null);
                m2.j(str, sb6.toString(), null);
                if (thM314exceptionOrNullimpl != null) {
                    throw thM314exceptionOrNullimpl;
                }
            } else {
                super.onBindViewHolder(holder, position, payloads);
            }
        } finally {
            if (this.lock.isHeldByCurrentThread()) {
                this.lock.unlock();
            }
        }
    }

    public final void setEnableSynchronized(boolean z16) {
        this.isEnableSynchronized = z16;
    }
}
