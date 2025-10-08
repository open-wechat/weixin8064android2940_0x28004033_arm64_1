package tq4;

import android.text.TextUtils;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import wq4.lc0;
import wq4.nh5;
import wq4.ws6;
import wq4.z25;

/* loaded from: classes11.dex */
public class dg extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final wq4.rb f366591a = new wq4.rb();

    /* renamed from: b, reason: collision with root package name */
    public String f366592b;

    @Override // tq4.mg
    public int getFuncId() {
        return 3941;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        int iC;
        rg0.m.f345540w = "";
        if (getSceneStatus() == 12) {
            iC = 1;
        } else {
            rg0.j1.i();
            iC = rg0.j1.u().f345454a.c(46, 0);
        }
        setRsaInfo(bi.d());
        if (10002 == yy0.o1.f440467q && yy0.o1.f440468r > 0) {
            yy0.o1.f440468r = 0;
            bi.f("", "", 0);
        }
        wq4.rb rbVar = this.f366591a;
        wq4.pb pbVar = rbVar.f408931e;
        pbVar.setBaseRequest(qg.a(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAuth", "summerauth autoauth toProtoBuf uin[%d]", Integer.valueOf(getUin()));
        pbVar.f407240f = vn.w0.g(true);
        pbVar.f407241g = xc3.r.INSTANCE.d3(iC);
        pbVar.f407242h = 0;
        pbVar.f407243i = rg0.m.e();
        pbVar.f407244m = com.tencent.mm.sdk.platformtools.x8.i0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        pbVar.f407245n = lf.f366623d;
        pbVar.f407246o = com.tencent.mm.storage.i9.e0();
        pbVar.f407247p = com.tencent.mm.sdk.platformtools.k2.d();
        pbVar.f407248q = "" + com.tencent.mm.sdk.platformtools.x8.j0();
        pbVar.f407249r = com.tencent.mm.sdk.platformtools.a0.f181947b;
        pbVar.f407253v = com.tencent.mm.sdk.platformtools.a3.f181961b;
        rg0.j1.i();
        String str = (String) rg0.j1.u().f345454a.a(18);
        int i16 = pbVar.f407238d.f395459i;
        ws6 ws6Var = pbVar.f407238d.f395455e;
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.h(str));
        ws6Var.f413703g = nh5Var;
        pbVar.f407254w = new z25();
        com.tencent.mm.network.j jVar = com.tencent.mm.network.j.f67910e;
        String strA = jVar.a();
        if (TextUtils.isEmpty(strA)) {
            z25 z25Var = pbVar.f407254w;
            z25Var.f415713d = 0;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(new byte[0]);
            z25Var.f415714e = nh5Var2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAuth", "get sign key failed", null);
        } else {
            z25 z25Var2 = pbVar.f407254w;
            jVar.b();
            z25Var2.f415713d = jVar.f67911a.f415713d;
            z25 z25Var3 = pbVar.f407254w;
            nh5 nh5Var3 = new nh5();
            nh5Var3.d(strA.getBytes(StandardCharsets.ISO_8859_1));
            z25Var3.f415714e = nh5Var3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAuth", "disaster auth add public key , length " + strA.length(), null);
        }
        com.tencent.mm.network.i iVar = new com.tencent.mm.network.i();
        iVar.f67906b = jVar.a();
        jVar.b();
        iVar.f67905a = jVar.f67912b;
        setCGiVerifyKey(iVar);
        wq4.sb sbVar = rbVar.f408930d;
        lc0 lc0Var = new lc0();
        lc0Var.f403946d = 713;
        PByteArray pByteArray = new PByteArray();
        PByteArray pByteArray2 = new PByteArray();
        MMProtocalJni.generateECKey(lc0Var.f403946d, pByteArray, pByteArray2);
        byte[] bArr = pByteArray.value;
        byte[] bArr2 = pByteArray2.value;
        com.tencent.mm.sdk.platformtools.x8.j(bArr);
        com.tencent.mm.sdk.platformtools.x8.j(bArr2);
        nh5 nh5Var4 = new nh5();
        nh5Var4.d(bArr);
        lc0Var.f403947e = nh5Var4;
        sbVar.f409763e = lc0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAuth", "summerauth auto IMEI:%s SoftType:%s ClientSeqID:%s Signature:%s DeviceName:%s DeviceType:%s Language:%s TimeZone:%s AndroidPackageName:%s chan[%d,%d,%d]", pbVar.f407240f, pbVar.f407241g, pbVar.f407243i, pbVar.f407244m, pbVar.f407245n, pbVar.f407246o, pbVar.f407247p, pbVar.f407248q, pbVar.f407253v, Integer.valueOf(pbVar.f407249r), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181948c));
        try {
            return rbVar.toByteArray();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAuth", "summerauth toProtoBuf :%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }
}
