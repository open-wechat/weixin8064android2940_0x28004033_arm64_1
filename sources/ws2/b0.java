package ws2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import pp2.ia;
import xr.w1;
import yr.x3;

/* loaded from: classes9.dex */
public class b0 extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 16;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233048c = 2;
        eVar.f233052g = String.valueOf(wVar.hashCode());
        int i17 = wVar.f233142b;
        if (i17 == 131075) {
            eVar.f233053h = 4;
        } else if (i17 == 131072) {
            eVar.f233053h = 3;
        } else if (i17 == 262144) {
            eVar.f233053h = 10;
        } else if (i17 == 131076) {
            eVar.f233053h = 5;
            eVar.f233055j = wVar.f233145e;
        } else if (i17 == 2097171) {
            eVar.f233053h = 34;
            eVar.f233055j = wVar.f233145e;
        } else if (i17 == 393216) {
            eVar.f233053h = 19;
            s10.i iVar2 = (s10.i) n0.c(s10.i.class);
            String str = wVar.f233145e;
            ((r10.k) iVar2).getClass();
            AppBrandRecentTaskInfo appBrandRecentTaskInfoAa = ((w1) ((x3) n0.c(x3.class))).aa(str);
            String str2 = appBrandRecentTaskInfoAa != null ? appBrandRecentTaskInfoAa.f71948w : "";
            if (!x8.K0(str2)) {
                eVar.f233055j = str2;
            }
        } else if (i17 == 589824) {
            eVar.f233053h = 31;
            eVar.f233055j = wVar.f233145e;
        } else if (i17 == 131090 || i17 == 131089) {
            eVar.f233053h = 33;
            eVar.f233055j = wVar.f233145e;
        } else {
            if (i17 != 655360) {
                return null;
            }
            eVar.f233053h = 36;
            eVar.f233055j = wVar.f233145e;
        }
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        com.tencent.mm.plugin.fts.ui.a aVar;
        int i17 = (i16 - iVar.f272329a) - 1;
        js2.g gVarP = null;
        if (i17 < iVar.f272334f.size() && i17 >= 0) {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            int i18 = wVar.f233142b;
            int i19 = this.f272325f;
            is2.j jVar = this.f272323d;
            Context context = this.f272324e;
            if (i18 == 131075) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(48, context, jVar, i19);
            } else if (i18 == 131072) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(32, context, jVar, i19);
            } else if (i18 == 262144) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(64, context, jVar, i19);
            } else if (i18 == 131076) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(96, context, jVar, i19);
            } else if (i18 == 2097171) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(97, context, jVar, i19);
            } else if (i18 == 393216) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(144, context, jVar, i19);
            } else if (i18 == 589824) {
                aVar = (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(133, context, jVar, i19);
                wVar.f233163w = true;
            } else {
                aVar = (i18 == 131089 || i18 == 131090) ? (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(51, context, jVar, i19) : i18 == 655360 ? (com.tencent.mm.plugin.fts.ui.a) ((d0) ((es2.z) n0.c(es2.z.class))).ya(272, context, jVar, i19) : null;
            }
            if (aVar != null) {
                gVarP = aVar.p(wVar.f233142b, i16, wVar, iVar);
            }
        }
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
            if (i17 == iVar.f272334f.size() - 1) {
                gVarP.f283906d = false;
            }
        }
        return gVarP;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        ArrayList arrayList = new ArrayList();
        arrayList.add(131072);
        arrayList.add(131075);
        arrayList.add(262144);
        arrayList.add(131076);
        arrayList.add(2097171);
        arrayList.add(393216);
        arrayList.add(131090);
        arrayList.add(131089);
        if (!((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            arrayList.add(589824);
        }
        if (((r10.k) ((s10.j) n0.c(s10.j.class))).f341375d) {
            arrayList.add(655360);
        }
        int[] iArr = new int[arrayList.size()];
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            iArr[i16] = ((Integer) arrayList.get(i16)).intValue();
        }
        tVar.f233115g = iArr;
        tVar.f233117i = 3;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233123o = 0;
        tVar.f233118j = hashSet;
        if (this.f129688h.startsWith("@@")) {
            tVar.f233111c = this.f129688h.substring(2);
            return ((d0) ((es2.z) n0.c(es2.z.class))).ob(10000, tVar);
        }
        tVar.f233111c = this.f129688h;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(1, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        boolean z16;
        Iterator it = uVar.f233130e.iterator();
        while (it.hasNext()) {
            hashSet.add(((fs2.w) it.next()).f233145e);
        }
        if (k(uVar.f233130e)) {
            if (uVar.f233129d.f233100b.getBytes(StandardCharsets.UTF_8).length >= 4) {
                Iterator it5 = uVar.f233130e.iterator();
                z16 = false;
                while (it5.hasNext()) {
                    if (String.valueOf(39).equals(((fs2.w) it5.next()).f233145e)) {
                        z16 = true;
                    }
                }
            } else {
                z16 = false;
            }
            List list = this.f129690m;
            if (z16) {
                is2.i iVar = new is2.i();
                iVar.f272333e = -6;
                iVar.f272335g = uVar.f233129d;
                List list2 = uVar.f233130e;
                iVar.f272334f = list2;
                if (list2.size() > 1) {
                    iVar.f272332d = true;
                    iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 1));
                }
                list.add(iVar);
            } else {
                is2.i iVar2 = new is2.i();
                iVar2.f272333e = -8;
                List listSubList = uVar.f233130e;
                if (k(listSubList) && listSubList.size() > 3) {
                    listSubList = listSubList.subList(0, 3);
                }
                iVar2.f272334f = listSubList;
                iVar2.f272332d = false;
                iVar2.f272335g = uVar.f233129d;
                list.add(iVar2);
            }
        }
        List<fs2.w> list3 = uVar.f233130e;
        HashMap map = es2.n.f223678a;
        map.clear();
        for (fs2.w wVar : list3) {
            Object obj = wVar.f233155o;
            if (obj instanceof String) {
                map.put(wVar.f233145e, (String) obj);
            } else {
                map.put(wVar.f233145e, "");
            }
        }
    }
}
