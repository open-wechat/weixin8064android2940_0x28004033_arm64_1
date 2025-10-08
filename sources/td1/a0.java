package td1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.widget.recent.p1;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class a0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public y5 f363626a;

    @Override // td1.y
    public List a() {
        List listNg;
        ArrayList arrayList = new ArrayList();
        if (this.f363626a == null) {
            this.f363626a = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.a();
        }
        y5 y5Var = this.f363626a;
        if (y5Var != null) {
            p1 p1Var = com.tencent.mm.plugin.appbrand.widget.recent.q0.f86761a;
            listNg = ((com.tencent.mm.plugin.appbrand.widget.recent.h) y5Var).Ng(p1Var.f86758b, p1Var.f86759c);
        } else {
            listNg = null;
        }
        if (listNg != null) {
            for (LocalUsageInfo localUsageInfo : ph5.n0.T(listNg)) {
                n0 n0Var = new n0(2);
                n0Var.f363664a = localUsageInfo;
                arrayList.add(n0Var);
            }
        }
        return arrayList;
    }

    @Override // td1.y
    public void b(l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.invoke(ph5.p0.f327427d);
    }

    @Override // td1.y
    public String d() {
        String strR = is4.a.r(a3.f181960a, R.string.a0j);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        return strR;
    }

    @Override // td1.y
    public int e() {
        return 2;
    }
}
