package xk1;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wq4.m96;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(d0 d0Var) {
        super(0);
        this.f424389d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f424389d;
        boolean z16 = !d0Var.p0(-122);
        StringBuilder sb6 = new StringBuilder("history.replaceState({},\"\",\"");
        String str = d0Var.U1;
        if (str == null) {
            kotlin.jvm.internal.o.o("fullUrl");
            throw null;
        }
        sb6.append(str);
        sb6.append("\");");
        d0Var.M(sb6.toString(), new x(d0Var));
        String str2 = d0Var.U1;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("fullUrl");
            throw null;
        }
        d0Var.K(d0Var.f171913q0, str2);
        m96 m96Var = d0Var.K1;
        if (z16) {
            String str3 = d0Var.U1;
            if (str3 == null) {
                kotlin.jvm.internal.o.o("fullUrl");
                throw null;
            }
            String strA = vk4.i.a(str3, d0Var.C1());
            m2.j(d0Var.B1(), "[updateAuth]ok fullUrl:%s", strA);
            d0Var.M("window.onPageAuthOK(" + new JSONObject().put("fullUrl", strA) + ')', new y(d0Var));
            tj4.a.b(m96Var.f404791o, 133, 1, true);
        } else {
            m2.j(d0Var.B1(), "[updateAuth]fail", null);
            d0Var.M("window.onPageAuthFail()", new z(d0Var));
            tj4.a.b(m96Var.f404791o, 134, 1, true);
        }
        return oh5.f0.f319900a;
    }
}
