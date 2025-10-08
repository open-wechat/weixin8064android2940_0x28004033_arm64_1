package go3;

import java.util.HashMap;

/* loaded from: classes4.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f254920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ de5.c f254921e;

    public i1(Runnable runnable, de5.c cVar) {
        this.f254920d = runnable;
        this.f254921e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objValueOf;
        Runnable runnable = this.f254920d;
        if (runnable instanceof zc5.c) {
            objValueOf = "open_" + ((zc5.c) runnable).hashCode();
        } else if (runnable instanceof zc5.a) {
            objValueOf = "preview_" + ((zc5.a) runnable).hashCode();
        } else {
            objValueOf = Integer.valueOf(runnable.hashCode());
        }
        HashMap map = o1.f254980k;
        String string = objValueOf.toString();
        de5.c futureTask = this.f254921e;
        kotlin.jvm.internal.o.f(futureTask, "$futureTask");
        map.put(string, new n1(futureTask, runnable));
    }
}
