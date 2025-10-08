package qq;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import di5.p;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes4.dex */
public final class a implements CdnLogic.DownloadCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f338845d;

    public a(b bVar) {
        this.f338845d = bVar;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) throws Throwable {
        byte[] bArrA;
        Object[] objArr;
        f0 f0Var;
        byte[] bArr;
        boolean z16 = c2CDownloadResult != null && c2CDownloadResult.errorCode == 0;
        b bVar = this.f338845d;
        if (!z16) {
            StringBuilder sb6 = new StringBuilder("failed to download thumb. id: ");
            sb6.append(bVar.b());
            sb6.append(", error code: ");
            sb6.append(c2CDownloadResult != null ? Integer.valueOf(c2CDownloadResult.errorCode) : null);
            m2.e("EmoticonThumbImageCdnDownloader", sb6.toString(), null);
            bVar.a();
            return;
        }
        m2.j("EmoticonThumbImageCdnDownloader", "succeeded in downloading thumb. id: " + bVar.b(), null);
        String str2 = bVar.f338849d;
        if (!w6.k(str2)) {
            m2.e("EmoticonThumbImageCdnDownloader", "download ok but file not exist for thumb. id: " + bVar.b(), null);
            bVar.a();
            return;
        }
        String key = bVar.f338848c;
        boolean zK0 = x8.K0(key);
        p pVar = bVar.f338850e;
        if (zK0) {
            m2.j("EmoticonThumbImageCdnDownloader", "no need to decrypt since input aeskey is empty", null);
            if (pVar != null) {
                pVar.invoke(bVar.b(), Boolean.TRUE);
                return;
            }
            return;
        }
        byte[] bArrO = w6.O(str2, 0, -1);
        rj.a aVar = rj.a.f346437a;
        o.d(bArrO);
        o.g(key, "key");
        try {
            if (key.length() < 1) {
                bArr = null;
            } else {
                bArr = new byte[key.length() / 2];
                for (int i16 = 0; i16 < key.length() / 2; i16++) {
                    int i17 = i16 * 2;
                    int i18 = i17 + 1;
                    bArr[i16] = (byte) ((Integer.parseInt(key.substring(i17, i18), 16) * 16) + Integer.parseInt(key.substring(i18, i17 + 2), 16));
                }
            }
            o.d(bArr);
            bArrA = aVar.a(bArrO, bArr);
        } catch (Exception e16) {
            m2.n("AESGCMUtils", e16, "failed to decypt aes-gcm-128 data. " + e16.getMessage(), new Object[0]);
            bArrA = null;
        }
        w6.h(str2);
        if (bArrA != null) {
            if (true ^ (bArrA.length == 0)) {
                m2.j("EmoticonThumbImageCdnDownloader", "decypt downloaded thumb ok. id: " + bVar.b(), null);
                w6.T(str2, bArrA, 0, bArrA.length);
                if (pVar != null) {
                    pVar.invoke(bVar.b(), Boolean.TRUE);
                    return;
                }
                return;
            }
            objArr = null;
            m2.e("EmoticonThumbImageCdnDownloader", "decypt downloaded thumb failed. id: " + bVar.b(), null);
            f0Var = f0.f319900a;
        } else {
            objArr = null;
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("EmoticonThumbImageCdnDownloader", "decypt downloaded thumb failed. id: " + bVar.b(), objArr);
        }
        bVar.a();
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
    }
}
