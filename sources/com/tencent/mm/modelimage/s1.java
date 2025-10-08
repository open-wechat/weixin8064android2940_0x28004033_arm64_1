package com.tencent.mm.modelimage;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import nt0.s9;
import org.chromium.net.NetError;
import r53.i3;
import r53.q3;
import wq4.kh6;
import wq4.lh6;
import wq4.nh5;

/* loaded from: classes7.dex */
public class s1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, dv0.q1 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67073d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67074e;

    /* renamed from: f */
    public final e0 f67075f;

    /* renamed from: g */
    public final long f67076g;

    /* renamed from: h */
    public final String f67077h;

    /* renamed from: i */
    public dv0.t1 f67078i;

    /* renamed from: m */
    public final d30.h0 f67079m;

    public s1(int i16, kh6 kh6Var, e0 e0Var, String str, dm.g gVar, d30.h0 h0Var, long j16, long j17, String str2) throws IOException {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kh6();
        lVar.f66575b = new lh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmsgimg";
        lVar.f66577d = 110;
        lVar.f66578e = 9;
        lVar.f66579f = 1000000009;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67074e = oVarA;
        this.f67079m = h0Var;
        this.f67075f = e0Var;
        this.f67076g = j17;
        this.f67077h = str2;
        kh6 kh6Var2 = (kh6) oVarA.f66620a.f66594a;
        kh6Var2.f403134e = kh6Var.f403134e;
        kh6Var2.f403135f = kh6Var.f403135f;
        kh6Var2.f403133d = kh6Var.f403133d;
        kh6Var2.f403141n = kh6Var.f403141n;
        kh6Var2.f403142o = kh6Var.f403142o;
        kh6Var2.H = kh6Var.H;
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(sn0.g0.ch(e0Var.f66889n, e0Var.f66891p), v55.w.f378984i, e0Var.f66882g, "", ""));
        kh6Var2.C = optionsJ0 != null ? optionsJ0.outWidth : 0;
        kh6Var2.B = optionsJ0 != null ? optionsJ0.outHeight : 0;
        kh6Var2.f403162z = gVar.field_fileId;
        int i17 = gVar.field_thumbimgLength;
        kh6Var2.A = i17;
        kh6Var2.f403136g = i17;
        kh6Var2.f403137h = 0;
        kh6Var2.f403138i = i17;
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        kh6Var2.f403140m = nh5Var;
        kh6Var2.f403132J = kh6Var.f403132J;
        kh6Var2.M = kh6Var.M;
        kh6Var2.K = kh6Var.K;
        kh6Var2.L = kh6Var.L;
        kh6Var2.f403157w = 1;
        kh6Var2.Q = str;
        kh6Var2.T = kh6Var.T;
        kh6Var2.Y = kh6Var.Y;
        kh6Var2.X = kh6Var.X;
        if (gVar.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImgForCdn", "summersafecdn isUploadBySafeCDNWithMD5 field_upload_by_safecdn[%b], field_UploadHitCacheType[%d], crc[%d], aeskey[%s]", Boolean.valueOf(gVar.field_upload_by_safecdn), Integer.valueOf(gVar.field_UploadHitCacheType), Integer.valueOf(gVar.field_filecrc), gVar.field_aesKey);
            kh6Var2.I = 1;
            kh6Var2.f403156v = "";
            kh6Var2.D = "";
        } else {
            String str3 = gVar.field_aesKey;
            kh6Var2.f403156v = str3;
            kh6Var2.D = str3;
        }
        kh6Var2.f403143p = kh6Var.f403143p;
        if (kh6Var.f403143p == 1) {
            kh6Var2.f403158x = (int) gVar.field_fileLength;
            kh6Var2.f403160y = gVar.field_midimgLength;
            String str4 = gVar.field_fileId;
            kh6Var2.f403152t = str4;
            kh6Var2.f403154u = str4;
        } else {
            kh6Var2.f403158x = 0;
            int i18 = (int) gVar.field_fileLength;
            kh6Var2.f403160y = i18;
            kh6Var2.f403152t = "";
            kh6Var2.f403154u = gVar.field_fileId;
            kh6Var2.U = i18;
        }
        kh6Var2.G = gVar.field_filecrc;
        kh6Var2.F = gVar.field_filemd5;
        if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(yy0.j1.g(kh6Var.f403135f))) {
            kh6Var2.N = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().X(yy0.j1.g(kh6Var.f403135f));
        }
        if (j16 > 0) {
            kh6Var2.U = (int) j16;
        }
        kh6Var2.W = kh6Var.W;
        kh6Var2.Z = ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ma(j17, kh6Var2.f403135f.f406577d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImgForCdn", "summersafecdn NetSceneUploadMsgImgForCdn MsgForwardType[%d], hitmd5[%d], key[%s], crc[%d], originMd5[%s] pHash:[%s]", Integer.valueOf(kh6Var2.H), Integer.valueOf(kh6Var2.I), x8.G1(kh6Var2.f403156v), Integer.valueOf(kh6Var2.G), kh6Var2.W, kh6Var2.Z);
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadMsgImgForCdn", "cancel", null);
        d30.h0 h0Var = this.f67079m;
        if (h0Var != null) {
            h0Var.a(0L, 0, 3, -1, "");
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67073d = u0Var;
        dv0.t1 t1Var = this.f67078i;
        com.tencent.mm.modelbase.o oVar = this.f67074e;
        if (t1Var != null) {
            if (!((ti1.d1) on.a.f321068a).c(t1Var.f216431b)) {
                String str = ((kh6) oVar.f66620a.f66594a).f403142o;
                String strGa = ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ga(str, this.f67078i.f216440k);
                ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
                ((kh6) oVar.f66620a.f66594a).f403142o = strGa;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImgForCdn", "cdntra req[%s]", ((kh6) oVar.f66620a.f66594a).toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImgForCdn", "Req MsgSource %s", ((kh6) oVar.f66620a.f66594a).f403142o);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f67076g, this.f67077h), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 110;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImgForCdn", "onGYNetEnd errtype:" + i17 + " errcode:" + i18, null);
        lh6 lh6Var = (lh6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadMsgImgForCdn", "onGYNetEnd createtime:%d msgId:%d ", Integer.valueOf(lh6Var.f404071n), Long.valueOf(lh6Var.f404072o));
        if (i17 == 4 || (i17 == 0 && i18 == 0)) {
            ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).ga(lh6Var.f404076s);
        }
        if (this.f67079m != null) {
            e0 e0Var = this.f67075f;
            i8 i8VarCh = sn0.g0.ch(e0Var.f66889n, e0Var.f66891p);
            s9.O(i8VarCh, lh6Var.f404075r, false);
            this.f67079m.a(lh6Var.f404072o, lh6Var.f404071n, i17, i18, i8VarCh.G);
        }
        this.f67073d.onSceneEnd(0, 0, "", this);
    }
}
