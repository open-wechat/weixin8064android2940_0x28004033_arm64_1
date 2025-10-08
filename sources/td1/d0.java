package td1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.a6;
import com.tencent.mm.plugin.appbrand.appusage.c1;
import com.tencent.mm.plugin.appbrand.widget.recent.g1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rd5.t0;

/* loaded from: classes8.dex */
public final class d0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public long f363634a = Database.DictDefaultMatchValue;

    /* renamed from: b, reason: collision with root package name */
    public boolean f363635b = true;

    /* renamed from: c, reason: collision with root package name */
    public a6 f363636c;

    @Override // td1.y
    public synchronized List a() {
        ArrayList arrayList;
        List listM0;
        arrayList = new ArrayList();
        if (this.f363636c == null) {
            this.f363636c = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.c();
        }
        a6 a6Var = this.f363636c;
        if (a6Var != null) {
            listM0 = ((g1) a6Var).m0(com.tencent.mm.plugin.appbrand.widget.recent.q0.f86762b.f86693b);
        } else {
            listM0 = null;
        }
        boolean z16 = true;
        if (listM0 != null) {
            Iterator it = ((ArrayList) ph5.n0.T(listM0)).iterator();
            while (it.hasNext()) {
                LocalUsageInfo localUsageInfo = (LocalUsageInfo) it.next();
                n0 n0Var = new n0(1);
                n0Var.f363664a = localUsageInfo;
                arrayList.add(n0Var);
                kotlin.jvm.internal.o.e(localUsageInfo, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo");
                this.f363634a = ((AppBrandRecentTaskInfo) localUsageInfo).C;
            }
        }
        if (arrayList.size() < com.tencent.mm.plugin.appbrand.widget.recent.q0.f86762b.f86693b) {
            z16 = false;
        }
        this.f363635b = z16;
        return arrayList;
    }

    @Override // td1.y
    public void b(l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).getClass();
        if (!c1.q0()) {
            ((t0) t0.f344539d).p(new b0(this, callback));
        } else {
            boolean z16 = x8.f182599a;
            c1.G0().t0(System.currentTimeMillis(), false, null, 3, 2, 32, -1L, new com.tencent.mm.feature.appbrand.support.b0(new c0(this, callback)), null);
        }
    }

    @Override // td1.y
    public boolean c() {
        return this.f363635b;
    }

    @Override // td1.y
    public String d() {
        String strR = is4.a.r(a3.f181960a, R.string.a0k);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        return strR;
    }

    @Override // td1.y
    public int e() {
        return 1;
    }
}
