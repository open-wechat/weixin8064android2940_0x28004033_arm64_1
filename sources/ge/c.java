package ge;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c implements nb1.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f237646a;

    public c(g gVar) {
        this.f237646a = gVar;
    }

    @Override // nb1.l
    public final void a(nb1.m mVar, boolean z16) {
        m2.j("Luggage.AppBrandWindowLayoutManager", "request orientation result: [%b]", Boolean.valueOf(z16));
        g gVar = this.f237646a;
        if (gVar.getInitConfig() != null) {
            gVar.tuningRtContentView("requestDeviceOrientation done", true);
        }
    }
}
