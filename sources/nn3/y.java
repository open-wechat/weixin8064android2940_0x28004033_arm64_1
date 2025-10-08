package nn3;

import com.tencent.mm.plugin.scanner.model.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import wq4.kh;
import wq4.q84;

/* loaded from: classes10.dex */
public final class y implements a0 {
    @Override // nn3.a0
    public void a(xm3.o request, z zVar) {
        q84 q84Var;
        kotlin.jvm.internal.o.g(request, "request");
        byte[] byteArray = request.f425355p.getByteArray("key_sns_media_data");
        if (byteArray != null) {
            q84Var = new q84();
            try {
                q84Var.parseFrom(byteArray);
            } catch (Exception unused) {
            }
        } else {
            q84Var = null;
        }
        if (q84Var == null) {
            m2.e("MicroMsg.AiScanSnsImageCDNStrategy", "getCDNImageInfoList-sns parse mediaObj failed", null);
            if (zVar != null) {
                ((on3.d) zVar).a(3, 999, "media object parse failed");
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (q84Var != null) {
            kh khVar = new kh();
            khVar.f403118i = 1;
            khVar.f403113d = 4;
            kotlin.jvm.internal.o.d(q84Var);
            khVar.f403119m = q84Var.f408102g;
            kotlin.jvm.internal.o.d(q84Var);
            khVar.f403120n = q84Var.G;
            khVar.f403121o = q84Var.H;
            khVar.f403122p = ah0.v.Y(q84Var.I);
            m2.j("MicroMsg.AiScanSnsImageCDNStrategy", "getCDNImageInfoList-sns url: %s", khVar.f403119m);
            arrayList.add(khVar);
        }
        m2.j("MicroMsg.AiScanSnsImageCDNStrategy", "getCDNImageInfoList-sns request.pHash: %s, needPHash: %s", request.f425350k, Boolean.valueOf(request.f425351l));
        if (request.f425350k == null && request.f425351l && w6.k(request.f425344e)) {
            t1 t1Var = t1.f149705a;
            String imagePath = request.f425344e;
            kotlin.jvm.internal.o.f(imagePath, "imagePath");
            request.f425350k = t1Var.a(imagePath);
        }
        if (zVar != null) {
            ((on3.d) zVar).b(arrayList);
        }
    }

    @Override // nn3.a0
    public String name() {
        return "MicroMsg.AiScanSnsImageCDNStrategy";
    }
}
