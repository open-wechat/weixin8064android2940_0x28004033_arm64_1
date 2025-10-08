package rj4;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.plugin.webview.core.e3;
import gj4.w2;
import java.util.Date;
import rg0.j1;
import rj1.c1;
import sj1.f0;
import vk4.k0;
import wq4.kx6;
import wq4.sz2;
import yb0.m2;

/* loaded from: classes6.dex */
public final class g extends e3 {

    /* renamed from: b */
    public final /* synthetic */ i f346615b;

    public g(i iVar) {
        this.f346615b = iVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void k(int i16, String reqUrl, sz2 response) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(response, "response");
        super.k(i16, reqUrl, response);
        boolean z16 = this.f346615b.f346618c;
    }

    @Override // com.tencent.mm.plugin.webview.core.e3
    public void r(k0 performanceHelper) {
        String[][] strArr;
        kotlin.jvm.internal.o.g(performanceHelper, "performanceHelper");
        if (w2.a()) {
            f0 f0Var = (f0) j1.s(f0.class);
            i iVar = this.f346615b;
            String url = iVar.w();
            String strV = iVar.v();
            ((c1) f0Var).getClass();
            kotlin.jvm.internal.o.g(url, "url");
            p2 p2Var = p2.f89035a;
            String strI = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.i(url, false);
            kx6 kx6VarA = fl1.q.f231303a.a(strI, strV);
            if (kx6VarA != null) {
                strArr = new String[8][];
                strArr[0] = new String[]{"section", "PreAuthInfo"};
                strArr[1] = new String[]{"webId", strI};
                strArr[2] = new String[]{"authorized", String.valueOf(kx6VarA.f403576g)};
                strArr[3] = new String[]{"antiSpam", String.valueOf(kx6VarA.f403575f)};
                String string = new Date(kx6VarA.f403574e).toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                strArr[4] = new String[]{"modifyTime", string};
                strArr[5] = new String[]{"bizScene", String.valueOf(kx6VarA.f403582p)};
                String[] strArr2 = new String[2];
                strArr2[0] = "appId";
                String str = kx6VarA.f403584r;
                if (str == null) {
                    str = "";
                }
                strArr2[1] = str;
                strArr[6] = strArr2;
                String[] strArr3 = new String[2];
                strArr3[0] = "businessData";
                String strB = yy0.j1.b(kx6VarA.f403588v);
                strArr3[1] = strB != null ? strB : "";
                strArr[7] = strArr3;
            } else {
                strArr = null;
            }
            performanceHelper.f384018d = strArr;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.e3
    public void s(k0 performanceHelper) {
        kotlin.jvm.internal.o.g(performanceHelper, "performanceHelper");
        f0 f0VarX = this.f346615b.x();
        m2 m2Var = this.f171787a;
        if (m2Var == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        int iC = ((c1) f0VarX).c(m2Var.i());
        oh5.g gVar = vj4.s.f383556a;
        if (performanceHelper.f384019e) {
            vj4.s.c(1L, 1L, iC);
        }
    }
}
