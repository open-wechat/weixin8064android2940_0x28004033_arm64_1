package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import lb1.j2;
import lb1.l2;

/* loaded from: classes8.dex */
public final class r implements e65.f {

    /* renamed from: a */
    public final /* synthetic */ p5 f429026a;

    /* renamed from: b */
    public final /* synthetic */ int f429027b;

    /* renamed from: c */
    public final /* synthetic */ j0 f429028c;

    public r(p5 p5Var, int i16, j0 j0Var) {
        this.f429026a = p5Var;
        this.f429027b = i16;
        this.f429028c = j0Var;
    }

    @Override // e65.f
    public void a(Object obj) {
        com.tencent.mm.plugin.appbrand.jsapi.i0 i0Var = (com.tencent.mm.plugin.appbrand.jsapi.i0) obj;
        l2 l2Var = l2.f297218a;
        p5 p5Var = this.f429026a;
        String appId = p5Var.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        j2 j2VarA = l2Var.a(appId);
        if (j2VarA != null) {
            lb1.l1.f297216a.a().D5(j2VarA);
        }
        String appId2 = p5Var.getAppId();
        if (appId2 != null) {
            l2Var.d(appId2);
        }
        StringBuilder sb6 = new StringBuilder("callResult: ");
        sb6.append(i0Var.f76511b);
        sb6.append(' ');
        Map map = i0Var.f76510a;
        sb6.append(map);
        m2.j("MicroMsg.JsApiGetPhoneNumberNew", sb6.toString(), null);
        p5Var.a(this.f429027b, this.f429028c.r(i0Var.f76511b, map));
    }
}
