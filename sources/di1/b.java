package di1;

import android.os.Looper;

/* loaded from: classes3.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final void a(di5.a task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            ah0.v.K("MicroMsg.AudioPanelTaskBarBaseView", true, new a(task));
        } else {
            task.invoke();
        }
    }
}
