package n73;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import nt0.i8;
import nt0.n8;
import rg0.j1;

/* loaded from: classes14.dex */
public class i implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f309285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f309286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f309287f;

    public i(k kVar, f fVar, i8 i8Var) {
        this.f309287f = kVar;
        this.f309285d = fVar;
        this.f309286e = i8Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (i16 == -21005) {
            return 0;
        }
        f fVar2 = this.f309285d;
        k kVar = this.f309287f;
        if (i16 != 0) {
            m2.e("MicroMsg.MsgSynchronizeServer", "msgSynchronize cdn callback startRet failed. clientid:%s, startRet:%d", str, Integer.valueOf(i16));
            kVar.a();
            kVar.b(fVar2.f309262a);
            b.b(0L, 0L, 0L, 0L, 1, kVar.f309292b, fVar2.f309262a);
            return 0;
        }
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                m2.e("MicroMsg.MsgSynchronizeServer", "msgSynchronize cdn callback failed. sceneResult.retCode[%d], arg[%s], info[%s], clientid[%s], filemd5[%s]", Integer.valueOf(i17), gVar.field_arg, gVar.field_transInfo, str, gVar.field_filemd5);
                kVar.b(fVar2.f309262a);
                kVar.a();
                b.b(0L, 0L, 0L, 0L, 1, kVar.f309292b, fVar2.f309262a);
            } else {
                m2.j("MicroMsg.MsgSynchronizeServer", "msgSynchronize cdn callback success. clientid[%s], filemd5[%s], isHitCacheUpload[%d]", str, gVar.field_filemd5, Integer.valueOf(gVar.field_UploadHitCacheType));
                PByteArray pByteArray = new PByteArray();
                if (!MMProtocalJni.rsaPublicEncryptPemkey(gVar.field_aesKey.getBytes(), pByteArray, fVar2.f309263b)) {
                    m2.e("MicroMsg.MsgSynchronizeServer", "msgSynchronize MMProtocalJni rsaPublicEncryptPemkey failed!", null);
                    return -1;
                }
                String strL = x8.l(pByteArray.value);
                String str2 = gVar.field_fileId;
                int i18 = (int) gVar.field_fileLength;
                fVar2.getClass();
                fVar2.f309269h = new String(str2);
                fVar2.f309270i = new String(strL);
                fVar2.f309271j = i18;
                if (j1.b().u()) {
                    m2.j("MicroMsg.MsgSynchronizeServer", "sendAppMsg immediately.", null);
                    kVar.c(fVar2, false);
                } else {
                    m2.j("MicroMsg.MsgSynchronizeServer", "wait getOnlineInfoExtDeviceOnlineListener to sendAppMsg.", null);
                    n8.b().a(this.f309286e);
                    kVar.f309294d = true;
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
