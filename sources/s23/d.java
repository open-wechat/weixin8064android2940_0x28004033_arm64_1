package s23;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f351497d;

    public d(g gVar) {
        this.f351497d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.jsruntime.b bVar = this.f351497d.f351500d;
        if (bVar != null) {
            bVar.destroy();
        } else {
            o.o("rt");
            throw null;
        }
    }
}
