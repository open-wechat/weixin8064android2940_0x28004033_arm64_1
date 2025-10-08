package ve1;

import java.util.HashMap;

/* loaded from: classes8.dex */
public final /* synthetic */ class c$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oa1.b f381236d;

    public /* synthetic */ c$$a(oa1.b bVar) {
        this.f381236d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ma1.i iVar = this.f381236d.f317497a;
        if (iVar == null) {
            throw new IllegalStateException("You had not called whenCreateJsRuntime!");
        }
        ((qa1.a) ((na1.h) ((HashMap) iVar.f303682e.f303683a).get(1))).d();
    }
}
