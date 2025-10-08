package ws2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.g0;
import rs2.j0;
import rs2.n1;
import rs2.p1;
import rs2.s0;

/* loaded from: classes9.dex */
public class a0 extends p {

    /* renamed from: p, reason: collision with root package name */
    public String f416900p;

    @Override // ws2.p, is2.b, is2.k
    public boolean f(View view, js2.g gVar, boolean z16) {
        super.f(view, gVar, z16);
        if (gVar instanceof rs2.i) {
            int i16 = 0;
            while (true) {
                List list = this.f129690m;
                if (i16 >= list.size()) {
                    break;
                }
                is2.i iVar = (is2.i) list.get(i16);
                if (iVar.f272331c == gVar.f283904b) {
                    iVar.f272336h = !iVar.f272336h;
                    break;
                }
                i16++;
            }
        }
        return true;
    }

    @Override // ws2.p, is2.k
    public int getType() {
        return 176;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a, is2.k
    public int j(int i16) {
        List list = this.f129690m;
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            is2.i iVar = (is2.i) list.get(i17);
            iVar.f272329a = i16;
            if (iVar.f272330b) {
                i16++;
            }
            if (iVar.f272334f.size() > 3) {
                i16 = iVar.f272336h ? i16 + 3 : i16 + iVar.f272334f.size();
                iVar.f272331c = i16;
                if (iVar.f272332d) {
                    i16++;
                }
            } else {
                i16 += iVar.f272334f.size();
                iVar.f272331c = i16;
            }
        }
        return i16;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public g0 m(int i16, is2.i iVar) {
        n1 n1Var = new n1(i16);
        fs2.w wVar = iVar.f272337i;
        n1Var.A = wVar;
        n1Var.f283907e = wVar.f233162v;
        return n1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public s0 n(int i16, is2.i iVar) {
        rs2.i iVar2 = new rs2.i(i16);
        iVar2.f349062s = R.string.ffy;
        iVar2.f349063t = iVar.f272336h;
        return iVar2;
    }

    @Override // ws2.p, com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = iVar.f272330b ? (i16 - iVar.f272329a) - 1 : i16 - iVar.f272329a;
        if (i17 < 0 || i17 >= iVar.f272334f.size()) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
        if (wVar.f233145e.equals("no_result\u200b")) {
            return new j0(i16);
        }
        p1 p1Var = new p1(i16);
        p1Var.f349119q = wVar;
        p1Var.B = iVar.f272337i;
        p1Var.f283907e = wVar.f233162v;
        p1Var.f283909g = -14;
        p1Var.C = 2;
        p1Var.l(wVar.f233142b, wVar.f233143c);
        return p1Var;
    }

    @Override // ws2.p, com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        this.f416907o = false;
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233120l = hs2.e.f264702d;
        tVar.f233113e = this.f416900p;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233110b = 10;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(3, tVar);
    }

    @Override // ws2.p, com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (uVar.f233128c != 0) {
            return;
        }
        int size = uVar.f233130e.size();
        List list = this.f129690m;
        if (size <= 0) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -2;
            iVar.f272335g = uVar.f233129d;
            iVar.f272330b = false;
            fs2.w wVar = new fs2.w();
            wVar.f233145e = "no_result\u200b";
            ArrayList arrayList = new ArrayList();
            iVar.f272334f = arrayList;
            arrayList.add(wVar);
            list.add(iVar);
            return;
        }
        for (int i16 = 0; i16 < uVar.f233130e.size(); i16++) {
            is2.i iVar2 = new is2.i();
            iVar2.f272330b = true;
            fs2.w wVar2 = (fs2.w) uVar.f233130e.get(i16);
            iVar2.f272337i = wVar2;
            iVar2.f272335g = uVar.f233129d;
            List list2 = (List) wVar2.f233155o;
            iVar2.f272334f = list2;
            if (list2.size() <= 3 || i16 == uVar.f233130e.size() - 1) {
                iVar2.f272336h = false;
                iVar2.f272332d = false;
            } else {
                iVar2.f272336h = true;
                iVar2.f272332d = true;
            }
            list.add(iVar2);
        }
    }

    @Override // ws2.p
    public int t() {
        return 2;
    }
}
