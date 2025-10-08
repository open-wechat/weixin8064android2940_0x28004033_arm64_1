package pt1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.d3;
import com.tencent.mm.pluginsdk.model.f2;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.j4;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.w1;
import wq4.gg0;

/* loaded from: classes10.dex */
public abstract class c {
    public static void a(ArrayList arrayList, f fVar) {
        if (w1.z() && fVar != null && arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d3 d3Var = (d3) it.next();
                if (d3Var != null) {
                    m2.j("MicroMsg.EmojiGoogleMarketTool", "endSeachGoogleMarket: %s", d3Var);
                    j4 j4VarE = fVar.e(d3Var.f178990b);
                    int i16 = d3Var.f178994f;
                    if (i16 == 10232) {
                        j4VarE.f183527e = d3Var.f178991c;
                        new BigDecimal(d3Var.f178993e).divide(new BigDecimal(1000000)).toString();
                        j4VarE.f183525c = 12;
                        int i17 = j4VarE.f183524b;
                        if (!(i17 == 7)) {
                            if (!(i17 == 6)) {
                                j4VarE.a(4);
                            }
                        }
                    } else {
                        j4VarE.f183525c = 10;
                        j4VarE.f183526d = i16;
                        int i18 = j4VarE.f183524b;
                        if (!(i18 == 7)) {
                            if (!(i18 == 6)) {
                                if (!(i18 == 3)) {
                                    j4VarE.a(10);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(f fVar, s70.e eVar) {
        if (w1.z() && fVar != null) {
            ArrayList arrayList = fVar.f330594d;
            if ((arrayList == null ? 0 : arrayList.size()) <= 0 || eVar == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = fVar.iterator();
            while (true) {
                e eVar2 = (e) it;
                if (!eVar2.hasNext()) {
                    break;
                }
                i iVar = (i) eVar2.next();
                if (iVar != null) {
                    if (iVar.f330602a != h.cellset) {
                        gg0 gg0Var = iVar.f330603b;
                        boolean zC = g.c(gg0Var);
                        boolean zA = g.a(gg0Var);
                        if (!zC && !zA) {
                            arrayList2.add(gg0Var.f399871d);
                            fVar.e(gg0Var.f399871d).f183525c = 11;
                        }
                    }
                }
            }
            Context context = a3.f181960a;
            if (arrayList2.size() <= 0 || a0.c()) {
                return;
            }
            s70.f fVar2 = (s70.f) n0.c(s70.f.class);
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            ((r70.e) fVar2).getClass();
            f2.a(context, strArr, eVar);
        }
    }
}
