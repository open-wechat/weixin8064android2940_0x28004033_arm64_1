package s74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class n implements qa0.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f353630a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qa0.u f353631b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f353632c;

    public n(m0 m0Var, qa0.u uVar, String str) {
        this.f353630a = m0Var;
        this.f353631b = uVar;
        this.f353632c = str;
    }

    public void a(String str, byte[] bArr, boolean z16) {
        byte[] bArrDa;
        String str2 = this.f353632c;
        if (bArr != null && z16 && (bArrDa = this.f353630a.da(bArr)) != null) {
            int iT = w6.T(str2, bArrDa, 0, bArrDa.length);
            z = iT >= 0;
            m2.j("MicroMsg.TingImageFeatureService", "createThumbAndSave onImageDownloaded saveThumb ret: " + iT + ", data: %s, thumbPath: %s", Integer.valueOf(bArrDa.length), str2);
        }
        m2.j("MicroMsg.TingImageFeatureService", "createThumbAndSave onImageDownloaded get thumb suc: " + z, null);
        qa0.u uVar = this.f353631b;
        if (uVar != null) {
            if (!z) {
                str2 = null;
            }
            uVar.a(z, str2);
        }
    }
}
