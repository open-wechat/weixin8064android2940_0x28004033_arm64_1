package hg1;

import android.util.Base64;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.Charset;
import tq4.bi;
import tq4.lg;
import tq4.og;

/* loaded from: classes11.dex */
public final class m implements lg {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ og f261392a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f261393b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f261394c;

    public m(og ogVar, byte[] bArr, boolean z16) {
        this.f261392a = ogVar;
        this.f261393b = bArr;
        this.f261394c = z16;
    }

    @Override // tq4.lg
    public boolean a(PByteArray pByteArray, int i16, byte[] bArr, byte[] bArr2, byte[] bArr3, int i17, boolean z16, int i18, int i19) {
        byte[] bArr4;
        int i26 = 0;
        if (i16 != 1000) {
            return false;
        }
        og ogVar = this.f261392a;
        bi rsaInfo = ogVar.getRsaInfo();
        byte[] bArr5 = this.f261393b;
        StringBuilder sb6 = new StringBuilder("isSingleSession=");
        boolean z17 = this.f261394c;
        sb6.append(z17);
        sb6.append(", authKey=");
        sb6.append(Base64.encodeToString(bArr5, 2));
        m2.j("MM.Backup.BackupCgiHelper", sb6.toString(), null);
        if (x8.M0(bArr5)) {
            m2.e("MM.Backup.BackupCgiHelper", "dksession jType %d session should not null", Integer.valueOf(i16));
            return false;
        }
        kotlin.jvm.internal.o.e(ogVar, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp.Req");
        byte[] protoBuf = ((com.tencent.mm.modelbase.m) ogVar).toProtoBuf();
        kotlin.jvm.internal.o.f(protoBuf, "toProtoBuf(...)");
        int iGenSignature = (x8.M0(bArr3) || x8.M0(protoBuf)) ? 0 : MMProtocalJni.genSignature(((com.tencent.mm.modelbase.m) ogVar).getUin(), bArr3, protoBuf);
        if (z17) {
            bArr4 = protoBuf;
        } else {
            byte[] bArrAesGcmEncryptWithCompress = UtilsJni.AesGcmEncryptWithCompress(bArr5, protoBuf);
            kotlin.jvm.internal.o.f(bArrAesGcmEncryptWithCompress, "AesGcmEncryptWithCompress(...)");
            bArr4 = bArrAesGcmEncryptWithCompress;
            i26 = 13;
        }
        m2.j("MM.Backup.BackupCgiHelper", "start to encode, aesType=" + i26 + ", signature=" + iGenSignature, null);
        String deviceID = ((com.tencent.mm.modelbase.m) ogVar).getDeviceID();
        int uin = ((com.tencent.mm.modelbase.m) ogVar).getUin();
        int i27 = ((com.tencent.mm.modelbase.m) ogVar).f66595b;
        int i28 = rsaInfo.f366586c;
        String str = rsaInfo.f366584a;
        kotlin.jvm.internal.o.f(str, "getKeye(...)");
        Charset charset = wk5.c.f393260a;
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String str2 = rsaInfo.f366585b;
        kotlin.jvm.internal.o.f(str2, "getKeyn(...)");
        byte[] bytes2 = str2.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        return MMProtocalJni.pack(bArr4, pByteArray, bArr5, i26, bArr2, deviceID, uin, i27, i28, bytes, bytes2, iGenSignature, i18, ((com.tencent.mm.modelbase.m) ogVar).getRouteInfo(), 0, 0, 0, 0);
    }
}
