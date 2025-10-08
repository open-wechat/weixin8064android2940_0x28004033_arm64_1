package tq4;

import android.text.TextUtils;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import java.nio.charset.StandardCharsets;
import wq4.hs6;
import wq4.lc0;
import wq4.lk4;
import wq4.nh5;
import wq4.z25;

/* loaded from: classes11.dex */
public class qh extends og implements mg {

    /* renamed from: a */
    public final lk4 f366657a = new lk4();

    /* renamed from: b */
    public byte[] f366658b;

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 126;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        lk4 lk4Var = this.f366657a;
        lk4Var.f404172u = nh5Var;
        lk4Var.setBaseRequest(qg.a(this));
        lk4Var.f404166o = com.tencent.mm.sdk.platformtools.a0.f181948c;
        lc0 lc0Var = new lc0();
        lc0Var.f403946d = 713;
        PByteArray pByteArray = new PByteArray();
        PByteArray pByteArray2 = new PByteArray();
        MMProtocalJni.generateECKey(lc0Var.f403946d, pByteArray, pByteArray2);
        byte[] bArr = pByteArray.value;
        byte[] bArr2 = pByteArray2.value;
        this.f366658b = bArr2 != null ? bArr2 : new byte[0];
        com.tencent.mm.sdk.platformtools.x8.j(bArr);
        com.tencent.mm.sdk.platformtools.x8.j(bArr2);
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(bArr);
        lc0Var.f403947e = nh5Var2;
        lk4Var.G = lc0Var;
        try {
            xc3.r rVar = xc3.r.INSTANCE;
            byte[] bArrL = rVar.l();
            hs6 hs6Var = new hs6();
            nh5 nh5Var3 = new nh5();
            nh5Var3.d(bArrL);
            hs6Var.f401007f = nh5Var3;
            nh5 nh5Var4 = new nh5();
            nh5Var4.d(rVar.J8());
            hs6Var.f401011m = nh5Var4;
            nh5 nh5Var5 = new nh5();
            nh5Var5.d(hs6Var.toByteArray());
            lk4Var.S = nh5Var5;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMReg2.Req", th6, "cc throws exception.", new Object[0]);
        }
        lk4Var.W = new z25();
        com.tencent.mm.network.j jVar = com.tencent.mm.network.j.f67910e;
        String strA = jVar.a();
        if (TextUtils.isEmpty(strA)) {
            z25 z25Var = lk4Var.W;
            z25Var.f415713d = 0;
            nh5 nh5Var6 = new nh5();
            nh5Var6.d(new byte[0]);
            z25Var.f415714e = nh5Var6;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMReg2.Req", "get sign key failed", null);
        } else {
            z25 z25Var2 = lk4Var.W;
            jVar.b();
            z25Var2.f415713d = jVar.f67911a.f415713d;
            z25 z25Var3 = lk4Var.W;
            nh5 nh5Var7 = new nh5();
            nh5Var7.d(strA.getBytes(StandardCharsets.ISO_8859_1));
            z25Var3.f415714e = nh5Var7;
        }
        com.tencent.mm.network.i iVar = new com.tencent.mm.network.i();
        iVar.f67906b = jVar.a();
        jVar.b();
        iVar.f67905a = jVar.f67912b;
        setCGiVerifyKey(iVar);
        return lk4Var.toByteArray();
    }
}
