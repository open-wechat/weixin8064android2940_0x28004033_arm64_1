package ws2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.ui.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.m0;
import rs2.p0;

/* loaded from: classes9.dex */
public class p extends com.tencent.mm.plugin.fts.ui.a {

    /* renamed from: o */
    public boolean f416907o;

    public p(Context context, is2.j jVar, int i16) {
        super(context, jVar, i16);
        this.f416907o = false;
    }

    @Override // is2.b, is2.k
    public boolean f(View view, js2.g gVar, boolean z16) {
        if (gVar instanceof p0) {
            m2.g(gVar, t(), this.f416907o);
            return false;
        }
        if (!(gVar instanceof m0)) {
            return false;
        }
        m2.g(gVar, t(), this.f416907o);
        return false;
    }

    @Override // is2.k
    public int getType() {
        return 112;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        if (wVar.f233145e.equals("create_talker_message\u200b")) {
            eVar.f233048c = 22;
            return eVar;
        }
        eVar.f233048c = 11;
        if (d3.f4(wVar.f233145e)) {
            eVar.f233053h = 5;
            return eVar;
        }
        if (wVar.f233145e.equals("appbrandcustomerservicemsg")) {
            eVar.f233053h = 6;
            return eVar;
        }
        if (d3.d4(wVar.f233145e)) {
            eVar.f233053h = 4;
            return eVar;
        }
        if (d3.E4(wVar.f233145e)) {
            eVar.f233053h = 2;
            return eVar;
        }
        if (d3.B4(wVar.f233145e)) {
            eVar.f233053h = 1;
            return eVar;
        }
        eVar.f233053h = 7;
        return eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        rs2.a0 a0Var;
        rs2.a0 a0Var2;
        int i17 = i16 - iVar.f272329a;
        if (iVar.f272330b) {
            i17--;
        }
        if (i17 >= iVar.f272334f.size() || i17 < 0) {
            a0Var = null;
        } else {
            fs2.w wVar = (fs2.w) iVar.f272334f.get(i17);
            if (wVar.f233145e.equals("create_talker_message\u200b")) {
                a0Var = new rs2.a0(i16);
                a0Var.f348968q = iVar.f272334f.size() == 1;
                this.f416907o = true;
            } else {
                if (d3.f4(wVar.f233145e) || d3.B3(wVar.f233145e)) {
                    m0 m0Var = new m0(i16);
                    m0Var.f349088q = wVar;
                    m0Var.l(wVar.f233142b, wVar.f233143c);
                    a0Var2 = m0Var;
                } else {
                    p0 p0Var = new p0(i16);
                    p0Var.f349119q = wVar;
                    p0Var.l(wVar.f233142b, wVar.f233143c);
                    a0Var2 = p0Var;
                }
                a0Var = a0Var2;
            }
        }
        if (a0Var != null) {
            a0Var.f283912j = i17 + 1;
            a0Var.f283907e = iVar.f272335g;
            if (i17 == iVar.f272334f.size() - 1) {
                a0Var.f283906d = false;
            }
        }
        return a0Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        this.f416907o = false;
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129688h;
        tVar.f233118j = hashSet;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233110b = 1;
        tVar.f233117i = 3;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(3, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -2;
            iVar.f272335g = uVar.f233129d;
            List list = uVar.f233130e;
            iVar.f272334f = list;
            if (list.size() > 3) {
                if (((fs2.w) uVar.f233130e.get(3)).f233145e.equals("create_talker_message\u200b")) {
                    iVar.f272332d = false;
                    iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 4));
                } else {
                    iVar.f272332d = true;
                    iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 3));
                }
            } else if (uVar.f233130e.size() == 1 && ((fs2.w) uVar.f233130e.get(0)).f233145e.equals("create_talker_message\u200b")) {
                iVar.f272330b = false;
            }
            this.f129690m.add(iVar);
        }
    }

    public int t() {
        return 0;
    }
}
