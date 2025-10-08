package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import wq4.ne5;
import wq4.oe5;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f429010d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(p5 p5Var) {
        super(1);
        this.f429010d = p5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String appId = this.f429010d.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        ne5 ne5Var = new ne5();
        ne5Var.f405614d = appId;
        ne5Var.f405615e = zBooleanValue;
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxabusiness/reportusercheckphoneprivacy", appId, ne5Var, oe5.class).u(i1.f428987a)).p(j1.f428990a);
        return oh5.f0.f319900a;
    }
}
