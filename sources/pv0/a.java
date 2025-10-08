package pv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.Iterator;
import java.util.LinkedList;
import r53.i3;
import rg0.j1;
import wq4.j50;
import wq4.nh5;
import wq4.nr;
import wq4.og6;
import wq4.pg6;
import wq4.t4;

/* loaded from: classes.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public u0 f331046d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f331047e;

    /* renamed from: f */
    public final LinkedList f331048f;

    /* renamed from: g */
    public final boolean f331049g;

    /* renamed from: h */
    public final int f331050h;

    /* renamed from: i */
    public final String f331051i;

    /* renamed from: m */
    public final String f331052m;

    public a(String str, LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        this.f331048f = linkedList2;
        this.f331049g = false;
        this.f331050h = 0;
        this.f331051i = str;
        this.f331052m = j1.b().h() + "" + System.currentTimeMillis();
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        this.f331050h = linkedList2.size();
        this.f331049g = this.f331050h == 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f331046d = u0Var;
        m2.j("MicroMsg.NetSceneUploadCardImg", "start upload cgi", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new og6();
        lVar.f66575b = new pg6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadcardimg";
        lVar.f66577d = 575;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f331047e = oVarA;
        og6 og6Var = (og6) oVarA.f66620a.f66594a;
        og6Var.set(6, this.f331051i);
        og6Var.set(2, 0);
        og6Var.set(3, 0);
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        og6Var.set(5, nh5Var);
        og6Var.set(4, 0);
        og6Var.set(1, this.f331052m);
        og6Var.set(7, Integer.valueOf(this.f331050h));
        og6Var.set(8, this.f331048f);
        return dispatch(sVar, this.f331047e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 575;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneUploadCardImg", "upload card img error", null);
            this.f331046d.onSceneEnd(i17, i18, str, this);
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f331051i, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            j50 j50Var = new j50();
            LinkedList linkedList = this.f331048f;
            if (linkedList != null && linkedList.size() > 0) {
                LinkedList linkedList2 = new LinkedList();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    nr nrVar = (nr) it.next();
                    t4 t4Var = new t4();
                    t4Var.f410450d = nrVar.getString(0);
                    t4Var.f410451e = nrVar.getString(1);
                    linkedList2.add(t4Var);
                }
                if (j50Var.f402101d == null) {
                    j50Var.f402101d = new LinkedList();
                }
                j50Var.f402101d.addAll(linkedList2);
                d3VarN.R2(j50Var);
                ((u1) ((i3) j1.s(i3.class))).fa().l0(d3VarN);
            } else if (this.f331049g) {
                d3VarN.R2(null);
                ((u1) ((i3) j1.s(i3.class))).fa().l0(d3VarN);
            }
        }
        this.f331046d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 100;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
