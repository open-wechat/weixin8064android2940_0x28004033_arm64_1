package s51;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class b implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f351902d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f351903e = new AtomicBoolean(true);

    public final void a() {
        LinkedList linkedList;
        if (this.f351903e.getAndSet(false)) {
            synchronized (this.f351902d) {
                linkedList = new LinkedList(this.f351902d);
                this.f351902d.clear();
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        kotlin.jvm.internal.o.g(command, "command");
        if (!this.f351903e.get()) {
            command.run();
            return;
        }
        synchronized (this.f351902d) {
            this.f351902d.offer(command);
        }
    }
}
