package tm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import wk5.n0;

/* loaded from: classes7.dex */
public final class j implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f365906d;

    /* renamed from: e, reason: collision with root package name */
    public final n1 f365907e;

    public j(l0 l0Var, n1 n1Var) {
        this.f365906d = l0Var;
        this.f365907e = n1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String uri;
        String uri2;
        l0 l0Var = this.f365906d;
        if (l0Var != null) {
            l0Var.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        }
        if (!((v0Var == null || (uri2 = v0Var.getUri()) == null || !n0.y(uri2, "mmpay-bin", false)) ? false : true) == true || i17 == 0 || i18 == 0) {
            return;
        }
        if (((v0Var == null || (uri = v0Var.getUri()) == null || !uri.equals("/cgi-bin/mmpay-bin/cpucardgetconfig2")) ? false : true) == true && kotlin.jvm.internal.o.b("autoauth_errmsg_", str)) {
            m2.s("WcPayReport", "ignore bad case", null);
            return;
        }
        v0Var.getUri();
        String uri3 = v0Var.getUri();
        kotlin.jvm.internal.o.f(uri3, "getUri(...)");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i17);
        sb6.append(':');
        sb6.append(i18);
        String errorCode = sb6.toString();
        kotlin.jvm.internal.o.g(errorCode, "errorCode");
        g0.INSTANCE.c(24610, "1", uri3, errorCode, str, "", Integer.valueOf(oj.C() ? 1 : 0), Integer.valueOf(js4.d.b() ? 1 : 0), Integer.valueOf(is4.a.q(a3.f181960a) <= 1.0f ? 0 : 1));
    }
}
