package oz1;

import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f323234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f323235e;

    public p(s sVar, byte[] bArr) {
        this.f323235e = sVar;
        this.f323234d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        ISightJNIService iSightJNIService = (ISightJNIService) n0.c(ISightJNIService.class);
        s sVar = this.f323235e;
        int i16 = sVar.f323255j;
        int i17 = sVar.f323256k;
        byte[] bArr = this.f323234d;
        iSightJNIService.mirrorCameraData(bArr, i16, i17, false);
        if (sVar.f323246a.getFrameDataCallback() != null) {
            sVar.f323246a.getFrameDataCallback().a(bArr);
        }
    }
}
