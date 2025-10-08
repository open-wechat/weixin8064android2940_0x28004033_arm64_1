package td1;

import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.a6;
import com.tencent.mm.plugin.appbrand.appusage.c1;
import com.tencent.mm.plugin.appbrand.widget.recent.g1;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d0 f363628d;

    /* renamed from: e */
    public final /* synthetic */ l f363629e;

    public b0(d0 d0Var, l lVar) {
        this.f363628d = d0Var;
        this.f363629e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yr.j jVar = (yr.j) bv4.n0.c(yr.j.class);
        d0 d0Var = this.f363628d;
        l lVar = this.f363629e;
        synchronized (d0Var) {
            ArrayList arrayList = new ArrayList();
            int i16 = com.tencent.mm.plugin.appbrand.widget.recent.q0.f86762b.f86693b;
            ((com.tencent.mm.feature.appbrand.support.c0) jVar).getClass();
            int i17 = 0;
            d0Var.f363635b = c1.q0();
            if (d0Var.f363636c == null) {
                d0Var.f363636c = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.c();
            }
            a6 a6Var = d0Var.f363636c;
            List listAd = a6Var != null ? ((g1) a6Var).ad(d0Var.f363634a, i16 + 1) : null;
            if (listAd != null) {
                Iterator it = ((ArrayList) ph5.n0.T(listAd)).iterator();
                while (it.hasNext()) {
                    LocalUsageInfo localUsageInfo = (LocalUsageInfo) it.next();
                    i17++;
                    if (i17 > i16) {
                        d0Var.f363635b = true;
                    } else {
                        n0 n0Var = new n0(1);
                        n0Var.f363664a = localUsageInfo;
                        arrayList.add(n0Var);
                        kotlin.jvm.internal.o.e(localUsageInfo, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo");
                        d0Var.f363634a = ((AppBrandRecentTaskInfo) localUsageInfo).C;
                    }
                }
            }
            lVar.invoke(arrayList);
        }
    }
}
