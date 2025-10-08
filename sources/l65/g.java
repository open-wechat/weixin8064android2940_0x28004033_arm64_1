package l65;

import android.graphics.Bitmap;
import com.tencent.tav.core.AssetImageGenerator;
import com.tencent.tav.coremedia.CMTime;
import kotlin.jvm.internal.g0;
import ph5.h0;

/* loaded from: classes13.dex */
public final class g implements AssetImageGenerator.ImageGeneratorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f296175a;

    public g(h hVar) {
        this.f296175a = hVar;
    }

    @Override // com.tencent.tav.core.AssetImageGenerator.ImageGeneratorListener
    public final void onCompletion(CMTime requestedTime, Bitmap bitmap, CMTime cMTime, AssetImageGenerator.AssetImageGeneratorResult result) {
        kotlin.jvm.internal.o.g(requestedTime, "requestedTime");
        kotlin.jvm.internal.o.g(result, "result");
        if (result != AssetImageGenerator.AssetImageGeneratorResult.AssetImageGeneratorSucceeded) {
            bitmap = null;
        }
        g0 g0Var = new g0();
        g0Var.f292780d = -1L;
        h hVar = this.f296175a;
        synchronized (hVar.f296182e) {
            h0.A(hVar.f296182e, new f(requestedTime, g0Var, bitmap));
        }
        r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "get " + this.f296175a.hashCode() + ": " + g0Var.f292780d + '\uff0c' + (requestedTime.getTimeUs() / 1000), new Object[0]);
        h hVar2 = this.f296175a;
        hVar2.f296183f = false;
        hVar2.e();
        if (g0Var.f292780d < 0 || bitmap == null) {
            return;
        }
        c cVar = h.f296176h;
        h.f296177i.put(this.f296175a.f296179b + '-' + g0Var.f292780d, bitmap);
    }
}
