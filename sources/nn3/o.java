package nn3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import rd5.t0;
import wq4.kh;

/* loaded from: classes10.dex */
public final class o implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f312884a;

    public o(z zVar) {
        this.f312884a = zVar;
    }

    @Override // nn3.r
    public void a(t checkImageResult) {
        String str;
        kotlin.jvm.internal.o.g(checkImageResult, "checkImageResult");
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(checkImageResult.f312894c);
        objArr[1] = Integer.valueOf(checkImageResult.f312895d);
        kh khVar = checkImageResult.f312893b;
        if (khVar != null) {
            str = String.format("BizAiScanCdnImg fileId: %s, size: [%s, %s], cdn_src: %s, cdn_status: %s", Arrays.copyOf(new Object[]{khVar.f403116g, Integer.valueOf(khVar.f403114e), Integer.valueOf(khVar.f403115f), Integer.valueOf(khVar.f403113d), Integer.valueOf(khVar.f403118i)}, 5));
            kotlin.jvm.internal.o.f(str, "format(...)");
        } else {
            str = null;
        }
        objArr[2] = str;
        m2.j("MicroMsg.AiScanDefaultImageCDNStrategy", "getCDNImageInfoList-default errType: %s, errCode: %s: reUploadInfo: %s", objArr);
        int i16 = checkImageResult.f312894c;
        z zVar = this.f312884a;
        if (i16 != 0 || checkImageResult.f312895d != 0) {
            if (zVar != null) {
                ((on3.d) zVar).a(i16, checkImageResult.f312895d, checkImageResult.f312896e);
                return;
            }
            return;
        }
        if (checkImageResult.f312893b == null) {
            if (zVar != null) {
                ((on3.d) zVar).a(4, 403, "checkImageCdnStatus re-upload cdn error");
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        kh khVar2 = new kh();
        khVar2.f403118i = 1;
        khVar2.f403113d = 3;
        kh khVar3 = checkImageResult.f312893b;
        khVar2.f403116g = khVar3 != null ? khVar3.f403116g : null;
        khVar2.f403117h = khVar3 != null ? khVar3.f403117h : null;
        arrayList.add(khVar2);
        if (zVar != null) {
            ((on3.d) zVar).b(arrayList);
        }
    }

    @Override // nn3.r
    public void b(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        z zVar = this.f312884a;
        if (zVar != null) {
            ((t0) t0.f344539d).B(new on3.a(((on3.d) zVar).f321115a, mediaId));
        }
    }
}
