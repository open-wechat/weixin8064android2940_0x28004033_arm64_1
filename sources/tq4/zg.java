package tq4;

import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import wq4.ng0;

/* loaded from: classes11.dex */
public class zg implements lg {

    /* renamed from: a */
    public final /* synthetic */ og f366707a;

    public zg(ah ahVar, og ogVar) {
        this.f366707a = ogVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tq4.lg
    public boolean a(PByteArray pByteArray, int i16, byte[] bArr, byte[] bArr2, byte[] bArr3, int i17, boolean z16, int i18, int i19) {
        og ogVar = this.f366707a;
        mg mgVar = (mg) ogVar;
        long uin = ogVar.getUin();
        if (vs4.c.a() && uin == 0) {
            uin = lf.f366625f;
        }
        bi rsaInfo = ogVar.getRsaInfo();
        if (i16 == 722) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMEncryptCheckResUpdate", "MMEncryptCheckResUpdate reqToBuf rsaReqData", null);
            ng0 ng0Var = ((ah) ogVar).f366570a;
            byte[][] bArrE = com.tencent.mm.modelbase.u2.e(uin, ng0Var.f405635d, ng0Var.f405636e);
            if (bArrE == null) {
                return false;
            }
            if (MMProtocalJni.packHybrid(pByteArray, bArr2, ogVar.getDeviceID(), (int) uin, mgVar.getFuncId(), rsaInfo.f366586c, bArrE[0], bArrE[1], rsaInfo.f366584a.getBytes(), rsaInfo.f366585b.getBytes(), ogVar.getPassKey(), i18, ((ah) ogVar).getRouteInfo(), 0)) {
                int length = pByteArray.value.length;
                return true;
            }
        } else if (i16 == 784) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMEncryptCheckResUpdate", "summerauths rsaInfo[%s] EcdhMgr.USE_ECDH[%s] engine[%s]", Integer.valueOf(rsaInfo.f366586c), Boolean.valueOf(pf.f366649a), Long.valueOf(((mg) ogVar).getECDHEngine()));
            ((mg) ogVar).getFuncId();
            PByteArray pByteArray2 = new PByteArray();
            byte[] protoBuf = ((mg) ogVar).toProtoBuf();
            if (protoBuf == null) {
                com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MMEncryptCheckResUpdate", "protobuf is null", null);
                return false;
            }
            long jC = pf.c(null);
            ogVar.setEcdhEngine(jC);
            boolean zPackHybridEcdh = MMProtocalJni.packHybridEcdh(pByteArray2, bArr2, ogVar.getDeviceID(), (int) uin, mgVar.getFuncId(), pf.a(), UtilsJni.HybridEcdhEncrypt(jC, protoBuf), i18, mgVar.getRouteInfo(), 0, 12);
            pf.a();
            int length2 = pByteArray2.value.length;
            return zPackHybridEcdh;
        }
        return false;
    }
}
