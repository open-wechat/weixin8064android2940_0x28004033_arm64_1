package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import lb1.j2;
import lb1.l2;

/* loaded from: classes8.dex */
public final class s implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ p5 f429030a;

    /* renamed from: b */
    public final /* synthetic */ int f429031b;

    /* renamed from: c */
    public final /* synthetic */ j0 f429032c;

    public s(p5 p5Var, int i16, j0 j0Var) {
        this.f429030a = p5Var;
        this.f429031b = i16;
        this.f429032c = j0Var;
    }

    @Override // e65.e
    public final void a(Object obj) {
        l2 l2Var = l2.f297218a;
        p5 p5Var = this.f429030a;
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
        boolean z16 = obj instanceof String;
        j0 j0Var = this.f429032c;
        int i16 = this.f429031b;
        if (z16) {
            m2.e("MicroMsg.JsApiGetPhoneNumberNew", "getphonenumber fail:" + obj, null);
            p5Var.a(i16, j0Var.o("fail:" + obj));
            return;
        }
        if (!(obj instanceof Exception)) {
            m2.e("MicroMsg.JsApiGetPhoneNumberNew", "getphonenumber fail", null);
            p5Var.a(i16, j0Var.o("fail"));
            return;
        }
        m2.e("MicroMsg.JsApiGetPhoneNumberNew", "getphonenumber fail:{" + obj + ".message}", null);
        p5Var.a(i16, j0Var.o("fail:{" + obj + ".message}"));
    }
}
