package dv0;

import android.content.Context;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i9;
import tq4.lf;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.hs6;
import wq4.jd;
import wq4.nh5;
import wq4.wb;

/* loaded from: classes11.dex */
public class y extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final wb f216456a = new wb();

    /* renamed from: b, reason: collision with root package name */
    public int f216457b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f216458c;

    @Override // tq4.mg
    public int getFuncId() {
        return this.f216457b;
    }

    @Override // tq4.og, tq4.mg
    public boolean isAxAuth() {
        return true;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        jd jdVarA = qg.a(this);
        wb wbVar = this.f216456a;
        wbVar.setBaseRequest(jdVarA);
        Context context = a3.f181960a;
        wbVar.f413260f = vn.w0.g(true);
        xc3.r rVar = xc3.r.INSTANCE;
        wbVar.f413261g = rVar.d3(0);
        wbVar.f413262h = x8.i0(context);
        wbVar.f413263i = lf.f366623d;
        wbVar.f413264m = i9.e0();
        String strF = com.tencent.mm.sdk.platformtools.k2.f(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAxAuth", "axauth lan: %s", strF);
        wbVar.f413265n = strF;
        wbVar.f413266o = "" + x8.j0();
        wbVar.f413267p = com.tencent.mm.sdk.platformtools.a0.f181947b;
        try {
            byte[] bArrL = rVar.l();
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrL);
            hs6Var.f401007f = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(rVar.J8());
            hs6Var.f401011m = nh5Var2;
            nh5 nh5Var3 = new nh5();
            nh5Var3.d(hs6Var.toByteArray());
            wbVar.f413268q = nh5Var3;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMReqRespAxAuth", th6, "cc throws exception.", new Object[0]);
        }
        long jCreateAxEcdhCryptoEngine = UtilsJni.CreateAxEcdhCryptoEngine(wbVar.f413258d, this.f216458c, wbVar.f413259e.f405660f.f181696a);
        setEcdhEngine(jCreateAxEcdhCryptoEngine);
        return UtilsJni.AxEcdhEncrypt(jCreateAxEcdhCryptoEngine, wbVar.toByteArray());
    }
}
