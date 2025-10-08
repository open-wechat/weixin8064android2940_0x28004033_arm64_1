package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import lb1.j2;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f429045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f429046e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f429047f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f429048g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e65.b f429049h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(j2 j2Var, p5 p5Var, String str, boolean z16, e65.b bVar) {
        super(1);
        this.f429045d = j2Var;
        this.f429046e = p5Var;
        this.f429047f = str;
        this.f429048g = z16;
        this.f429049h = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        e65.b bVar = this.f429049h;
        j2 j2Var = this.f429045d;
        if (iIntValue == -1) {
            if (j2Var != null) {
                j2Var.f297170b = 1L;
            }
            if (j2Var != null) {
                Long lValueOf = Long.valueOf(j2Var.f297171c);
                kotlin.jvm.internal.o.d(lValueOf);
                j2Var.f297171c = lValueOf.longValue() + 1;
            }
            String appId = this.f429046e.getAppId();
            kotlin.jvm.internal.o.f(appId, "getAppId(...)");
            new lb1.m(appId, this.f429047f, this.f429048g).a(new u(bVar));
        } else {
            m2.e("MicroMsg.JsApiGetPhoneNumberNew", "bind wechat phone number fail", null);
            if (j2Var != null) {
                j2Var.f297170b = 0L;
            }
            bVar.a("user cancel");
        }
        return oh5.f0.f319900a;
    }
}
