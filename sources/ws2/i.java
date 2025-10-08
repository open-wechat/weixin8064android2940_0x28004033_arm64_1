package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import j61.u0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import rs2.g0;
import rs2.j0;

/* loaded from: classes9.dex */
public class i extends p {

    /* renamed from: p */
    public String f416902p;

    /* renamed from: q */
    public e2 f416903q;

    @Override // ws2.p, is2.k
    public int getType() {
        return 160;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public g0 m(int i16, is2.i iVar) {
        rs2.o oVar = new rs2.o(i16);
        oVar.f349111v = this.f416902p;
        oVar.f349113x = 0;
        Iterator it = iVar.f272334f.iterator();
        while (it.hasNext()) {
            Object obj = ((fs2.w) it.next()).f233155o;
            if (obj instanceof Integer) {
                oVar.f349113x += ((Integer) obj).intValue();
            }
        }
        return oVar;
    }

    @Override // ws2.p, com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        js2.g j0Var;
        int i17 = i16 - iVar.f272329a;
        if (iVar.f272330b) {
            i17--;
        }
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            j0Var = null;
        } else {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            if (wVar.f233145e.equals("create_talker_message\u200b")) {
                rs2.a0 a0Var = new rs2.a0(i16);
                a0Var.f283906d = false;
                a0Var.f348969r = this.f416902p;
                this.f416907o = true;
                j0Var = a0Var;
            } else if (wVar.f233145e.equals("no_result\u200b")) {
                j0Var = new j0(i16);
            } else {
                rs2.k kVar = new rs2.k(i17);
                kVar.f349119q = wVar;
                kVar.f283907e = iVar.f272335g;
                kVar.B = this.f416903q;
                kVar.l(wVar.f233142b, wVar.f233143c);
                j0Var = kVar;
            }
        }
        if (j0Var != null) {
            j0Var.f283912j = i17 + 1;
            j0Var.f283907e = iVar.f272335g;
        }
        return j0Var;
    }

    @Override // ws2.p, com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        this.f416907o = false;
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        String str = this.f416902p;
        tVar.f233112d = str;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        if (str.equals("opencustomerservicemsg")) {
            tVar.f233110b = 114;
        } else if (d3.B3(this.f416902p)) {
            tVar.f233110b = u0.CTRL_INDEX;
        } else {
            tVar.f233110b = 3;
        }
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(3, tVar);
    }

    @Override // ws2.p, com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        List list = uVar.f233130e;
        if (k(list)) {
            int size = list.size();
            List list2 = this.f129690m;
            if (size > 0) {
                fs2.w wVar = (fs2.w) list.get(0);
                if (wVar.f233145e.equals("create_talker_message\u200b")) {
                    is2.i iVar = new is2.i();
                    iVar.f272330b = false;
                    ArrayList arrayList = new ArrayList();
                    iVar.f272334f = arrayList;
                    arrayList.add(wVar);
                    iVar.f272335g = uVar.f233129d;
                    iVar.f272333e = -2;
                    list2.add(iVar);
                    list.remove(0);
                }
            }
            is2.i iVar2 = new is2.i();
            iVar2.f272333e = -2;
            iVar2.f272335g = uVar.f233129d;
            if (list.size() == 0) {
                iVar2.f272330b = false;
                fs2.w wVar2 = new fs2.w();
                wVar2.f233145e = "no_result\u200b";
                ArrayList arrayList2 = new ArrayList();
                iVar2.f272334f = arrayList2;
                arrayList2.add(wVar2);
            } else {
                iVar2.f272334f = list;
            }
            list2.add(iVar2);
        }
    }
}
