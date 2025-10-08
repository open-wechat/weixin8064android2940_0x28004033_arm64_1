package c81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v0 f20820d;

    /* renamed from: e */
    public final /* synthetic */ String f20821e;

    /* renamed from: f */
    public final /* synthetic */ a0 f20822f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(v0 v0Var, String str, a0 a0Var) {
        super(0);
        this.f20820d = v0Var;
        this.f20821e = str;
        this.f20822f = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f20822f;
        String str = this.f20821e;
        v0 v0Var = this.f20820d;
        try {
            String strA0 = v0Var.a0();
            String str2 = v0Var.E;
            String strC1 = v0Var.C1();
            StringBuilder sb6 = new StringBuilder("requestLoadUrl(url:");
            sb6.append(str);
            sb6.append("), viewHash:");
            com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = v0Var.S1;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("mView");
                throw null;
            }
            sb6.append(oVar.hashCode());
            sb6.append(", currentUrl:");
            sb6.append(strA0);
            sb6.append(", commitUrl:");
            sb6.append(str2);
            sb6.append(", hasStartCalled:");
            sb6.append(v0Var.I);
            sb6.append(", isFirstGetA8KeyResponded:");
            sb6.append(a0Var.f20654a);
            m2.j(strC1, sb6.toString(), null);
            if (v0Var.I) {
                y yVar = new y(str, strA0, v0Var);
                if (a0Var.f20654a) {
                    yVar.invoke();
                } else {
                    a0Var.f20655b.addLast(yVar);
                }
            } else {
                v0.B1(v0Var, str);
            }
            v0Var.Z1 = str;
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            v0Var.Z1 = str;
            throw th6;
        }
    }
}
