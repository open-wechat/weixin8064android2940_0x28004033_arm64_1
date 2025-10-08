package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.gs;
import wq4.ml5;
import wq4.o33;
import wq4.p33;

/* loaded from: classes8.dex */
public class k0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254455d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254456e;

    /* renamed from: f */
    public boolean f254457f = false;

    /* renamed from: g */
    public gs f254458g;

    /* renamed from: h */
    public ml5 f254459h;

    /* renamed from: i */
    public int f254460i;

    public k0(double d16, double d17, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o33();
        lVar.f66575b = new p33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcardslayout";
        lVar.f66577d = 1054;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254455d = oVarA;
        o33 o33Var = (o33) oVarA.f66620a.f66594a;
        o33Var.f406220d = d16;
        o33Var.f406221e = d17;
        o33Var.f406222f = i16;
        o33Var.f406223g = (String) j1.u().d().m(y2.USERINFO_CARD_LAYOUT_BUF_DATA_STRING_SYNC, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254456e = u0Var;
        return dispatch(sVar, this.f254455d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1054;
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x036c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r18, int r19, int r20, java.lang.String r21, com.tencent.mm.network.v0 r22, byte[] r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gm1.k0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
