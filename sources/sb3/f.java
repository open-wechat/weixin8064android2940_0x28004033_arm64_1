package sb3;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import i50.u;
import j50.x;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import rt.a0;
import wq4.hs6;
import wq4.nh5;
import wq4.pv3;
import wq4.tv3;
import wq4.uv3;
import xc3.r;

/* loaded from: classes8.dex */
public class f extends n1 implements l0, b {

    /* renamed from: d */
    public u0 f354626d;

    /* renamed from: e */
    public final o f354627e;

    public f(int i16, float f16, float f17, int i17, int i18, String str, String str2) {
        if (i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4) {
            m2.e("MicroMsg.NetSceneLbsP", "OpCode Error :" + i16, null);
        }
        l lVar = new l();
        lVar.f66574a = new tv3();
        lVar.f66575b = new uv3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/lbsfind";
        lVar.f66577d = 148;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f354627e = oVarA;
        tv3 tv3Var = (tv3) oVarA.f66620a.f66594a;
        tv3Var.f411085d = i16;
        tv3Var.f411086e = f16;
        tv3Var.f411087f = f17;
        tv3Var.f411088g = i17;
        tv3Var.f411089h = str;
        tv3Var.f411090i = str2;
        tv3Var.f411091m = i18;
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(hs6Var.toByteArray());
            tv3Var.f411093o = nh5Var2;
        } catch (Throwable unused) {
        }
        ((u) ((x) n0.c(x.class))).aa(2001, f16, f17, i17);
    }

    public List K() {
        LinkedList<pv3> linkedList = ((uv3) this.f354627e.f66621b.f66604a).f412005e;
        if (linkedList != null) {
            j1.b().c();
            for (pv3 pv3Var : linkedList) {
                ((nr.a) ((or.e) n0.c(or.e.class))).da(pv3Var.f407688d, 18, pv3Var.C);
            }
        }
        return linkedList;
    }

    public int L() {
        return ((tv3) this.f354627e.f66620a.f66594a).f411085d;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f354626d = u0Var;
        return dispatch(sVar, this.f354627e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 148;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        uv3 uv3Var = (uv3) ((o) v0Var).f66621b.f66604a;
        ArrayList arrayList = new ArrayList();
        for (int i19 = 0; i19 < uv3Var.f412005e.size(); i19++) {
            q0 q0Var = new q0();
            LinkedList linkedList = uv3Var.f412005e;
            q0Var.f66410a = ((pv3) linkedList.get(i19)).f407688d;
            q0Var.f66411b = ((pv3) linkedList.get(i19)).f407695n;
            q0Var.f66414e = ((pv3) linkedList.get(i19)).f407706y;
            q0Var.f66413d = ((pv3) linkedList.get(i19)).f407707z;
            q0Var.f66415f = 1;
            arrayList.add(q0Var);
        }
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.ma().e0(arrayList);
        if (L() == 1 || L() == 3 || L() == 4) {
            if (i17 != 0 && i18 == -2001) {
                j1.u().d().w(8210, 0L);
                this.f354626d.onSceneEnd(i17, i18, str, this);
                return;
            }
            j1.u().d().w(8210, Long.valueOf(System.currentTimeMillis() + (uv3Var.f412007g * 1000)));
        } else if (L() == 2) {
            j1.u().d().w(8210, 0L);
        }
        this.f354626d.onSceneEnd(i17, i18, str, this);
    }
}
