package t91;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f362699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f362700f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f362701g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WxaPkgWrappingInfo f362702h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar, String str, String str2, String str3, WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        super(0);
        this.f362698d = zVar;
        this.f362699e = str;
        this.f362700f = str2;
        this.f362701g = str3;
        this.f362702h = wxaPkgWrappingInfo;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f362698d;
        x0 x0VarA = zVar.a();
        m2.j(zVar.f362730e, "onMiniProgramPackageReady appId:" + this.f362699e + ", envVersion:" + this.f362700f + ", appPath:" + this.f362701g + ", bizIsDestroyed:" + x0VarA.G.get(), null);
        kotlinx.coroutines.x0 x0Var = zVar.f362732g;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new s(zVar, this.f362699e, this.f362702h, x0VarA, this.f362700f, this.f362701g, null), 2, null);
        return oh5.f0.f319900a;
    }
}
