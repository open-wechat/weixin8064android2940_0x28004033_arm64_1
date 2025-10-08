package nn3;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.kh;

/* loaded from: classes10.dex */
public final class u implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f312897a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f312898b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f312899c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f312900d;

    public u(t tVar, w wVar, r rVar, s sVar) {
        this.f312897a = tVar;
        this.f312898b = wVar;
        this.f312899c = rVar;
        this.f312900d = sVar;
    }

    public void a(x checkCDNImageResult) {
        kotlin.jvm.internal.o.g(checkCDNImageResult, "checkCDNImageResult");
        StringBuilder sb6 = new StringBuilder("checkImageCdnStatus result errType: ");
        int i16 = checkCDNImageResult.f312906a;
        sb6.append(i16);
        sb6.append(", errCode: ");
        int i17 = checkCDNImageResult.f312907b;
        sb6.append(i17);
        m2.j("MicroMsg.AiScanImageCDNCheckHelper", sb6.toString(), null);
        t tVar = this.f312897a;
        tVar.f312894c = i16;
        tVar.f312895d = i17;
        tVar.getClass();
        tVar.f312896e = "check cdn image error";
        if (i16 == 0 && i17 == 0) {
            w wVar = this.f312898b;
            if (kotlin.jvm.internal.o.b(wVar.f312901a, checkCDNImageResult.f312908c) && kotlin.jvm.internal.o.b(wVar.f312902b, checkCDNImageResult.f312909d)) {
                m2.j("MicroMsg.AiScanImageCDNCheckHelper", "checkImageCdnStatus no need to re-upload, fileId: %s", wVar.f312901a);
            } else {
                m2.j("MicroMsg.AiScanImageCDNCheckHelper", "checkImageCdnStatus re-upload image fileId: %s", checkCDNImageResult.f312908c);
                kh khVar = new kh();
                s sVar = this.f312900d;
                int i18 = sVar.f312890f;
                if (i18 == 1) {
                    khVar.f403113d = 3;
                } else if (i18 == 0) {
                    khVar.f403113d = 5;
                }
                Point point = sVar.f312887c;
                khVar.f403114e = point != null ? point.x : 0;
                khVar.f403115f = point != null ? point.y : 0;
                khVar.f403118i = 1;
                khVar.f403116g = checkCDNImageResult.f312908c;
                khVar.f403117h = checkCDNImageResult.f312909d;
                tVar.f312893b = khVar;
            }
        }
        r rVar = this.f312899c;
        if (rVar != null) {
            rVar.a(tVar);
        }
    }
}
