package e84;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class f extends b {

    /* renamed from: d */
    public final /* synthetic */ h f219771d;

    public f(h hVar) {
        this.f219771d = hVar;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onDataAvailable(String str, long j16, long j17) {
        h hVar = this.f219771d;
        if (o.b(str, hVar.f219775b)) {
            hVar.e();
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) throws Throwable {
        m2.j("MicroMsg.TingTPResourceLoader", "onMoovReady filekey:" + str + " onProgress offset:" + j16 + ", length:" + j17, null);
        h hVar = this.f219771d;
        if (o.b(str, hVar.f219775b)) {
            hVar.f219786m = true;
            hVar.f219789p.execute(new e(hVar));
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onObtainMoovFailed(String str, int i16) {
        m2.j("MicroMsg.TingTPResourceLoader", "onObtainMoovFailed filekey:" + str + " onProgress reason:" + i16, null);
        h hVar = this.f219771d;
        if (o.b(str, hVar.f219775b)) {
            hVar.f219786m = true;
            hVar.b();
            hVar.e();
        }
    }
}
