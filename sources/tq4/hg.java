package tq4;

import android.text.TextUtils;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import wq4.hs6;
import wq4.lc0;
import wq4.nh5;
import wq4.r74;
import wq4.s74;
import wq4.t74;
import wq4.ws6;
import wq4.z25;

/* loaded from: classes11.dex */
public class hg extends jg {

    /* renamed from: b */
    public final s74 f366603b = new s74();

    /* renamed from: c */
    public boolean f366604c = false;

    @Override // tq4.jg
    public String a() {
        return pf.f366649a ? "/cgi-bin/micromsg-bin/secmanualauth" : "/cgi-bin/micromsg-bin/manualauth";
    }

    @Override // tq4.mg
    public int getFuncId() {
        return pf.f366649a ? 252 : 701;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        int iC;
        int i16;
        rg0.m.f345540w = "";
        if (getSceneStatus() == 16) {
            iC = 1;
        } else if (this.f366604c) {
            iC = 3;
        } else {
            rg0.j1.i();
            iC = rg0.j1.u().f345454a.c(46, 0);
        }
        if (10002 == yy0.o1.f440467q && yy0.o1.f440468r > 0) {
            yy0.o1.f440468r = 0;
            bi.f("", "", 0);
        }
        setRsaInfo(bi.d());
        s74 s74Var = this.f366603b;
        r74 r74Var = s74Var.f409665e;
        r74Var.setBaseRequest(qg.a(this));
        r74Var.f408811e = vn.w0.g(true);
        xc3.r rVar = xc3.r.INSTANCE;
        r74Var.f408812f = rVar.d3(iC);
        r74Var.f408813g = 0;
        r74Var.f408814h = rg0.m.e();
        r74Var.f408815i = com.tencent.mm.sdk.platformtools.x8.i0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r74Var.f408816m = lf.f366623d;
        r74Var.f408817n = com.tencent.mm.storage.i9.e0();
        r74Var.f408818o = com.tencent.mm.sdk.platformtools.k2.d();
        r74Var.f408819p = "" + com.tencent.mm.sdk.platformtools.x8.j0();
        r74Var.f408820q = com.tencent.mm.sdk.platformtools.a0.f181947b;
        if (10012 == yy0.o1.f440467q && (i16 = yy0.o1.f440468r) > 0) {
            r74Var.f408820q = i16;
        }
        r74Var.f408822s = lf.f366621b;
        r74Var.f408823t = lf.f366622c;
        r74Var.f408824u = vn.q.f384896e;
        r74Var.f408825v = vn.w0.o();
        r74Var.C = com.tencent.mm.sdk.platformtools.a3.f181961b;
        rg0.j1.i();
        String str = (String) rg0.j1.u().f345454a.a(18);
        wq4.bd bdVar = r74Var.f408810d;
        int i17 = bdVar.f395459i;
        ws6 ws6Var = bdVar.f395455e;
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.h(str));
        ws6Var.f413703g = nh5Var;
        try {
            byte[] bArrL = rVar.l();
            hs6 hs6Var = new hs6();
            int i18 = r74Var.f408829z;
            if (2 == i18 || 1 == i18 || i18 == 0) {
                if (rVar.Sd("ie_login_id")) {
                    rVar.W6("ie_login_id");
                }
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(rVar.mg("ie_login_id"));
                hs6Var.f401005d = nh5Var2;
                nh5 nh5Var3 = new nh5();
                nh5Var3.d(rVar.Ug("ce_login_id"));
                hs6Var.f401006e = nh5Var3;
                String strUe = rVar.ue("ce_login_id");
                if (strUe != null) {
                    nh5 nh5Var4 = new nh5();
                    nh5Var4.d(strUe.getBytes());
                    hs6Var.f401012n = nh5Var4;
                }
            }
            nh5 nh5Var5 = new nh5();
            nh5Var5.d(rVar.J8());
            hs6Var.f401011m = nh5Var5;
            nh5 nh5Var6 = new nh5();
            nh5Var6.d(bArrL);
            hs6Var.f401007f = nh5Var6;
            nh5 nh5Var7 = new nh5();
            nh5Var7.d(hs6Var.toByteArray());
            r74Var.B = nh5Var7;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ManualReq", th6, "cc throws exception.", new Object[0]);
        }
        t74 t74Var = s74Var.f409664d;
        nh5 nh5Var8 = new nh5();
        nh5Var8.d(com.tencent.mm.sdk.platformtools.x8.r0());
        t74Var.f410532d = nh5Var8;
        lc0 lc0Var = new lc0();
        lc0Var.f403946d = 713;
        PByteArray pByteArray = new PByteArray();
        PByteArray pByteArray2 = new PByteArray();
        MMProtocalJni.generateECKey(lc0Var.f403946d, pByteArray, pByteArray2);
        byte[] bArr = pByteArray.value;
        byte[] bArr2 = pByteArray2.value;
        this.f366608a = bArr2 != null ? bArr2 : new byte[0];
        r74Var.D = new z25();
        com.tencent.mm.network.j jVar = com.tencent.mm.network.j.f67910e;
        String strA = jVar.a();
        if (TextUtils.isEmpty(strA)) {
            z25 z25Var = r74Var.D;
            z25Var.f415713d = 0;
            nh5 nh5Var9 = new nh5();
            nh5Var9.d(new byte[0]);
            z25Var.f415714e = nh5Var9;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManualReq", "get sign key failed", null);
        } else {
            z25 z25Var2 = r74Var.D;
            jVar.b();
            z25Var2.f415713d = jVar.f67911a.f415713d;
            z25 z25Var3 = r74Var.D;
            nh5 nh5Var10 = new nh5();
            nh5Var10.d(strA.getBytes(StandardCharsets.ISO_8859_1));
            z25Var3.f415714e = nh5Var10;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManualReq", "manualauth add public key , length " + strA.length(), null);
        }
        com.tencent.mm.network.i iVar = new com.tencent.mm.network.i();
        iVar.f67906b = jVar.a();
        jVar.b();
        iVar.f67905a = jVar.f67912b;
        setCGiVerifyKey(iVar);
        com.tencent.mm.sdk.platformtools.x8.j(bArr);
        com.tencent.mm.sdk.platformtools.x8.j(bArr2);
        nh5 nh5Var11 = new nh5();
        nh5Var11.d(bArr);
        lc0Var.f403947e = nh5Var11;
        t74Var.f410533e = lc0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManualReq", "summerauth manual IMEI:%s SoftType:%s ClientSeqID:%s Signature:%s DeviceName:%s DeviceType:%s Language:%s TimeZone:%s chan[%d,%d,%d] DeviceBrand:%s DeviceModel:%s OSType:%s RealCountry:%s AndroidPackageName:%s", r74Var.f408811e, r74Var.f408812f, r74Var.f408814h, r74Var.f408815i, r74Var.f408816m, r74Var.f408817n, r74Var.f408818o, r74Var.f408819p, Integer.valueOf(r74Var.f408820q), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181948c), r74Var.f408822s, r74Var.f408823t, r74Var.f408824u, r74Var.f408825v, r74Var.C);
        try {
            return s74Var.toByteArray();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManualReq", "summerauth toProtoBuf :%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }
}
