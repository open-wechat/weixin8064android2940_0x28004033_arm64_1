package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.bs;
import wq4.cs;
import wq4.mv3;

/* loaded from: classes8.dex */
public class e0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254399d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f254400e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254401f;

    public e0(int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bs();
        lVar.f66575b = new cs();
        lVar.f66576c = "/cgi-bin/micromsg-bin/cardsync";
        lVar.f66577d = 1047;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254399d = oVarA;
        mv3 mv3Var = new mv3();
        mv3Var.f405199f = (String) j1.u().d().m(y2.USERINFO_CARD_LAYOUT_BUF_DATA_STRING_SYNC, null);
        mv3Var.f405197d = t0.Pa().f231676d;
        mv3Var.f405198e = t0.Pa().f231677e;
        bs bsVar = (bs) oVarA.f66620a.f66594a;
        bsVar.f395892d = i16;
        bsVar.f395894f = mv3Var;
        bsVar.f395895g = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254401f = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f254399d;
        bs bsVar = (bs) oVar.f66620a.f66594a;
        String str = (String) j1.u().d().l(282880, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        byte[] bArrH = x8.h(str);
        this.f254400e = bArrH;
        if (bArrH.length == 0) {
            m2.e("MicroMsg.NetSceneCardSync", "doScene, keyBuf is null, init card sync~~~", null);
        }
        bsVar.f395893e = yy0.j1.a(this.f254400e);
        Object[] objArr = new Object[1];
        byte[] bArr = this.f254400e;
        objArr[0] = Integer.valueOf(bArr == null ? 0 : bArr.length);
        m2.j("MicroMsg.NetSceneCardSync", "doScene, keyBuf.length = %d", objArr);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1047;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0069 A[SYNTHETIC] */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r8, int r9, int r10, java.lang.String r11, com.tencent.mm.network.v0 r12, byte[] r13) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gm1.e0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
