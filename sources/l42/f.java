package l42;

import android.util.ArrayMap;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ca;
import com.tencent.mm.plugin.finder.extension.reddot.l9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.wb0;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import iw1.d0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.n;
import to2.l0;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class f implements d {

    /* renamed from: a */
    public final HashSet f295689a;

    public f() {
        HashSet hashSet = new HashSet();
        hashSet.add("TLFollow");
        hashSet.add("TLRecommendTab");
        hashSet.add("finder_tl_hot_tab");
        this.f295689a = hashSet;
    }

    @Override // l42.d
    public ra a(c chain) {
        String str;
        o.g(chain, "chain");
        g gVar = (g) chain;
        boolean zHb = ((d2) ((pa) n0.c(pa.class))).hb();
        lk2 lk2Var = gVar.f295690a;
        if (zHb) {
            ArrayMap arrayMap = new ArrayMap();
            LinkedList<kr2> linkedList = lk2Var.f404137g;
            if (linkedList != null) {
                for (kr2 kr2Var : linkedList) {
                    HashSet hashSet = this.f295689a;
                    if (kr2Var == null || (str = kr2Var.f403377i) == null) {
                        str = "";
                    }
                    if (hashSet.contains(str)) {
                        String str2 = kr2Var.f403377i;
                        arrayMap.put(str2 != null ? str2 : "", lk2Var);
                    }
                }
            }
            int iIntValue = oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u89c6\u9891\u53f7\u5185\u90e8\u6536\u5230timeline tab\u7ea2\u70b9\u4e22\u5f03\u7b56\u7565", d0.clicfg_finder_tab_red_dot_drop_inner, 0, false, wb0.f120603d, 8, null)).intValue() : ((Number) ((o32.g) ((n) oc0.K).getValue()).p()).intValue();
            m2.j("Finder.InnerDropTabRedDotInterceptor", "interceptTabRedDot dropValue:" + iIntValue, null);
            int i16 = ((l0) u.f207372a.e(w6.class).a(l0.class)).f366278m;
            Iterator it = arrayMap.keySet().iterator();
            if (it.hasNext()) {
                String str3 = (String) it.next();
                o.d(str3);
                m2.j("Finder.InnerDropTabRedDotInterceptor", "filter path:" + str3 + " redDotTabType:" + l9.b(str3) + " currentTabType:" + i16, null);
                ca.f99640a.a(i16, false, iIntValue, new e(this, (lk2) arrayMap.get(str3)));
            }
        }
        if (lk2Var.f404137g.isEmpty()) {
            return null;
        }
        return gVar.a(lk2Var);
    }
}
