package a31;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import xr.w1;
import yr.x3;

/* loaded from: classes9.dex */
public class f extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f878n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f879o;

    public f(g gVar) {
        this.f879o = gVar;
    }

    @Override // fs2.c
    public String getName() {
        return "UpdateWeAppIndexTask";
    }

    @Override // fs2.c
    public boolean i() {
        ((w1) ((x3) n0.c(x3.class))).getClass();
        LinkedList<AppBrandRecentTaskInfo> linkedList = new LinkedList();
        if (h9.Na() != null) {
            ArrayList arrayListS0 = f3.S0(h9.Na().g1(null, 10000, 0, Integer.MAX_VALUE));
            if (!x8.L0(arrayListS0)) {
                linkedList.addAll(arrayListS0);
            }
        }
        if (linkedList.isEmpty()) {
            m2.j("MicroMsg.FTS.FTS5SearchWeAppLogic", "WeApp recent usage list is nil.", null);
            return true;
        }
        this.f878n = linkedList.size();
        g gVar = this.f879o;
        gVar.f881f.h();
        gVar.f881f.k(es2.d.f223657d);
        for (AppBrandRecentTaskInfo appBrandRecentTaskInfo : linkedList) {
            String str = appBrandRecentTaskInfo.f71947v;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            int iHashCode = str2.hashCode();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = iHashCode;
            gVar.f881f.s(393216, 1, j16, str2, jCurrentTimeMillis, appBrandRecentTaskInfo.f71949x);
            h hVar = gVar.f881f;
            String str3 = appBrandRecentTaskInfo.f71949x;
            hVar.s(393216, 2, j16, str2, jCurrentTimeMillis, es2.n.i(str3, false));
            gVar.f881f.s(393216, 3, j16, str2, jCurrentTimeMillis, es2.n.i(str3, true));
        }
        gVar.f881f.j();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{updateSize: %d}", Integer.valueOf(this.f878n));
    }
}
