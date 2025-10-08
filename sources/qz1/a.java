package qz1;

import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import pb0.l3;
import vn.w0;
import wq4.cd;
import wq4.e63;
import wq4.f63;
import wq4.hs6;
import wq4.nh5;
import wq4.pk3;
import xc3.r;

/* loaded from: classes8.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public u0 f341175d;

    /* renamed from: e */
    public final o f341176e;

    /* renamed from: f */
    public f63 f341177f;

    public a(int i16, String str, String str2) {
        this(i16, str, str2, 1, new byte[1]);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f341175d = u0Var;
        return dispatch(sVar, this.f341176e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2696;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetFaceCheckAction", "onGYNetEnd, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f341177f = (f63) ((o) v0Var).f66621b.f66604a;
        this.f341175d.onSceneEnd(i17, i18, str, this);
    }

    public a(int i16, String str, String str2, int i17, byte[] bArr) {
        l lVar = new l();
        lVar.f66574a = new e63();
        lVar.f66575b = new f63();
        lVar.f66577d = 2696;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getfacecheckaction";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f341176e = oVarA;
        e63 e63Var = (e63) oVarA.f66620a.f66594a;
        cd cdVar = new cd();
        e63Var.f397967i = cdVar;
        cdVar.f396333n = w0.n();
        e63Var.f397967i.f396334o = w0.a() ? 1 : 0;
        e63Var.f397967i.f396335p = w0.b() ? 1 : 0;
        e63Var.f397962d = i16;
        e63Var.f397963e = str;
        e63Var.f397964f = str2;
        e63Var.f397965g = i17;
        e63Var.f397966h = g.b(bArr);
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_paysec_spam_report, false)) {
            new pk3();
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            e63Var.f397968m = g.b(hs6Var.toByteArray());
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_paysec_vpn_report, false)) {
            e63Var.f397969n = ((l3) ((qb0.e0) n0.c(qb0.e0.class))).da();
        }
        m2.j("MicroMsg.NetSceneGetFaceCheckAction", "create GetFaceCheckAction, scene: %s, packageName: %s, packageSign: %s", Integer.valueOf(i16), str, str2);
    }
}
