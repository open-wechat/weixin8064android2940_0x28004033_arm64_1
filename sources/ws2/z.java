package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import rs2.c1;
import rs2.e1;
import rs2.g0;
import rs2.h1;
import rs2.l1;
import rs2.x1;

/* loaded from: classes9.dex */
public class z extends com.tencent.mm.plugin.fts.ui.a {

    /* renamed from: o, reason: collision with root package name */
    public long f416934o;

    /* renamed from: p, reason: collision with root package name */
    public String f416935p;

    @Override // is2.k
    public int getType() {
        return 8208;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public g0 m(int i16, is2.i iVar) {
        int i17 = this.f272325f;
        if (i17 != 1 && i17 != 2 && i17 != 5) {
            return new g0(i16);
        }
        l1 l1Var = new l1(i16);
        if (iVar instanceof y) {
            l1Var.f349084v = ((y) iVar).f416933k;
        } else {
            l1Var.f349084v = t(iVar.f272334f);
        }
        return l1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = i16 - iVar.f272329a;
        if (iVar.f272330b) {
            i17--;
        }
        if (i17 < iVar.f272334f.size() && i17 >= 0) {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            int i18 = wVar.f233143c;
            int i19 = this.f272325f;
            if (i18 == 55) {
                h1 h1Var = new h1(i16);
                h1Var.l(wVar.f233142b, wVar.f233143c);
                h1Var.f283910h = i19;
                h1Var.f349056q = wVar;
                h1Var.f283907e = iVar.f272335g;
                h1Var.f283909g = -21;
                h1Var.f283911i = i16;
                h1Var.f283908f = 7;
                if (i16 != iVar.f272334f.size() - 1) {
                    return h1Var;
                }
                h1Var.f283906d = true;
                return h1Var;
            }
            if (i18 == 56) {
                e1 e1Var = new e1(i16);
                e1Var.l(wVar.f233142b, wVar.f233143c);
                e1Var.f283910h = i19;
                c1 c1Var = e1Var.f349031x;
                if (c1Var != null) {
                    c1Var.f348991b = i19;
                }
                e1Var.f349024q = wVar;
                e1Var.f283907e = iVar.f272335g;
                e1Var.f283909g = -21;
                e1Var.f283911i = i16;
                e1Var.f283908f = 7;
                return e1Var;
            }
            if (i18 == 57) {
                x1 x1Var = new x1(i16);
                x1Var.l(wVar.f233142b, wVar.f233143c);
                x1Var.f283910h = i19;
                x1Var.f349182q = wVar;
                x1Var.f283907e = iVar.f272335g;
                x1Var.f283909g = -21;
                x1Var.f283911i = i16;
                x1Var.f283908f = 7;
                return x1Var;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233112d = this.f416935p;
        tVar.f233120l = hs2.e.f264702d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        int i16 = this.f272325f;
        if (i16 == 5) {
            boolean z16 = x8.f182599a;
            this.f416934o = System.currentTimeMillis();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27229, 1, 5, this.f129688h, 0, 0, 0);
        }
        if (i16 == 1 || i16 == 2) {
            tVar.f233110b = 1;
        } else if (i16 == 3) {
            tVar.f233110b = 10;
        } else if (i16 == 4) {
            tVar.f233110b = 12;
        } else if (i16 != 5) {
            tVar.f233110b = 0;
        } else {
            tVar.f233110b = 11;
        }
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(12, tVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    @Override // com.tencent.mm.plugin.fts.ui.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(fs2.u r14, java.util.HashSet r15) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ws2.z.s(fs2.u, java.util.HashSet):void");
    }

    public final int t(List list) {
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            fs2.w wVar = (fs2.w) it.next();
            if (wVar != null && wVar.f233143c == 55) {
                i16++;
            }
        }
        return i16;
    }
}
