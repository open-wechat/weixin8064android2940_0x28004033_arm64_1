package com.tencent.mm.modelsimple;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import nt0.r8;
import tq4.dg;
import tq4.lf;
import wq4.bd;
import wq4.nh5;
import wq4.oz6;
import wq4.pb;
import wq4.qb;
import wq4.rb;
import wq4.sb;
import wq4.ws6;
import wq4.z25;

/* loaded from: classes11.dex */
public class w extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.network.v0 f67294d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67295e;

    public w() {
        x xVar = new x();
        this.f67294d = xVar;
        dg dgVar = (dg) xVar.getReqObj();
        pb pbVar = new pb();
        sb sbVar = new sb();
        rb rbVar = dgVar.f366591a;
        rbVar.f408930d = sbVar;
        rbVar.f408931e = pbVar;
        pbVar.f407254w = new z25();
        com.tencent.mm.network.j jVar = com.tencent.mm.network.j.f67910e;
        String strA = jVar.a();
        if (TextUtils.isEmpty(strA)) {
            z25 z25Var = pbVar.f407254w;
            z25Var.f415713d = 0;
            nh5 nh5Var = new nh5();
            nh5Var.d(new byte[0]);
            z25Var.f415714e = nh5Var;
            m2.e("MicroMsg.MMDisasterAuth", "get sign key failed", null);
        } else {
            z25 z25Var2 = pbVar.f407254w;
            jVar.b();
            z25Var2.f415713d = jVar.f67911a.f415713d;
            z25 z25Var3 = pbVar.f407254w;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(strA.getBytes(StandardCharsets.ISO_8859_1));
            z25Var3.f415714e = nh5Var2;
            m2.j("MicroMsg.MMDisasterAuth", "disaster auth add public key , length " + strA.length(), null);
        }
        SharedPreferences sharedPreferencesA = r8.a();
        String string = sharedPreferencesA.getString("_auth_key", "");
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(string == null ? -1 : string.length());
        m2.j("MicroMsg.MMDisasterAuth", "disasterauths KEY_SP_SUFFIX keyStr[%s]", objArr);
        byte[] bArrH = x8.h(string);
        qb qbVar = new qb();
        if (x8.M0(bArrH)) {
            ql3.f.INSTANCE.idkeyStat(148L, 16L, 1L, false);
            nh5 nh5Var3 = new nh5();
            nh5Var3.d(new byte[0]);
            pbVar.f407239e = nh5Var3;
        } else {
            nh5 nh5Var4 = new nh5();
            nh5Var4.d(bArrH);
            pbVar.f407239e = nh5Var4;
            m2.j("MicroMsg.MMDisasterAuth", "disasterauths keyBuf[%s, %s]", Integer.valueOf(nh5Var4.f405660f.f181696a.length), Integer.valueOf(bArrH.length));
            try {
                qbVar.parseFrom(bArrH);
            } catch (IOException e16) {
                ql3.f.INSTANCE.idkeyStat(148L, 15L, 1L, false);
                m2.n("MicroMsg.MMDisasterAuth", e16, "summerauthkey Failed parse autoauthkey buf", new Object[0]);
            }
        }
        nh5 nh5Var5 = qbVar.f408168d;
        if (nh5Var5 != null) {
            sbVar.f409762d = nh5Var5;
            m2.s("MicroMsg.MMDisasterAuth", "disasterauths AesEncryptKey [%s][%s]", Integer.valueOf(nh5Var5.f405660f.f181696a.length), x8.j(qbVar.f408168d.f405660f.f181696a));
        } else {
            ql3.f.INSTANCE.idkeyStat(148L, 17L, 1L, false);
            nh5 nh5Var6 = new nh5();
            nh5Var6.d(new byte[0]);
            sbVar.f409762d = nh5Var6;
            m2.s("MicroMsg.MMDisasterAuth", "disasterauths AesEncryptKey null!", null);
        }
        rg0.j1.i();
        String string2 = (String) rg0.j1.u().d().l(2, null);
        string2 = string2 == null ? "" : string2;
        rg0.j1.i();
        rj.v vVar = new rj.v(x8.j1((Integer) rg0.j1.u().d().l(9, null), 0));
        string2 = x8.K0(string2) ? vVar.toString() : string2;
        sharedPreferencesA.getInt("key_auth_update_version", 0);
        int i16 = lf.f366620a;
        dgVar.setSceneStatus(2);
        bd bdVar = new bd();
        bdVar.f395459i = 1;
        nh5 nh5Var7 = new nh5();
        nh5Var7.d(new byte[0]);
        bdVar.f395458h = nh5Var7;
        nh5 nh5Var8 = new nh5();
        nh5Var8.d(new byte[0]);
        bdVar.f395457g = nh5Var8;
        ws6 ws6Var = new ws6();
        bdVar.f395455e = ws6Var;
        ws6Var.f413701e = "";
        ws6Var.f413700d = "";
        ws6Var.f413702f = "";
        oz6 oz6Var = new oz6();
        bdVar.f395456f = oz6Var;
        oz6Var.f406921e = "";
        oz6Var.f406920d = "";
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.MMDisasterAuth", "disasterauths build autoauth Req  , failed  acc not ready", null);
            return;
        }
        rg0.j1.i();
        byte[] bArrD = rg0.j1.b().l().d(vVar.longValue(), "", false);
        pbVar.f407253v = a3.f181961b;
        Object[] objArr2 = new Object[5];
        objArr2[0] = string2;
        objArr2[1] = vVar;
        objArr2[2] = Integer.valueOf(bArrD != null ? bArrD.length : -1);
        objArr2[3] = bArrD == null ? "null" : x8.G1(x8.j(bArrD));
        objArr2[4] = pbVar.f407253v;
        m2.j("MicroMsg.MMDisasterAuth", "disasterauths loginbuf username:%s, qq:%s, len:%d, content:[%s], AndroidPackageName:%s", objArr2);
        nh5 nh5Var9 = new nh5();
        nh5Var9.d(x8.M0(bArrD) ? new byte[0] : bArrD);
        bdVar.f395454d = nh5Var9;
        pbVar.f407238d = bdVar;
        dgVar.f366592b = string2;
        com.tencent.mm.network.i iVar = new com.tencent.mm.network.i();
        com.tencent.mm.network.j jVar2 = com.tencent.mm.network.j.f67910e;
        iVar.f67906b = jVar2.a();
        jVar2.b();
        iVar.f67905a = jVar2.f67912b;
        dgVar.setCGiVerifyKey(iVar);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67295e = u0Var;
        ql3.f.INSTANCE.idkeyStat(148L, 126L, 1L, false);
        return dispatch(sVar, this.f67294d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        ((x) this.f67294d).getClass();
        return 3941;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67295e.onSceneEnd(i17, i18, str, this);
        if (i18 == 0 && i17 == 0) {
            ql3.f.INSTANCE.idkeyStat(148L, 127L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(148L, 128L, 1L, false);
        }
    }
}
