package g11;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f235018d;

    public c0(b0 b0Var, di5.a aVar) {
        this.f235018d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar = this.f235018d;
        if (aVar != null) {
            aVar.invoke();
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "[hideLoadingSplash] listener invoke2", null);
        }
        return null;
    }
}
