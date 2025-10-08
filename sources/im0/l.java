package im0;

import com.tencent.mm.sdk.platformtools.m2;
import vn.i1;

/* loaded from: classes13.dex */
public final class l extends f {

    /* renamed from: u */
    public final String f270904u;

    /* renamed from: v */
    public int f270905v;

    /* renamed from: w */
    public final long f270906w;

    /* renamed from: x */
    public boolean f270907x;

    /* renamed from: y */
    public final di5.a f270908y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(km0.a mediaExtractorWrapper, String audioId, long j16, long j17, di5.p pVar, di5.a aVar) {
        super(mediaExtractorWrapper, audioId, j16, j17, pVar, aVar);
        kotlin.jvm.internal.o.g(mediaExtractorWrapper, "mediaExtractorWrapper");
        kotlin.jvm.internal.o.g(audioId, "audioId");
        this.f270904u = "MicroMsg.MediaCodecAACDecoderAsync@".concat(audioId);
        this.f270906w = j17;
        i iVar = new i(this, audioId, j16, mediaExtractorWrapper);
        i1 i1Var = this.f270861h;
        if (i1Var != null) {
            i1Var.f384831a.setCallback(iVar);
        }
        this.f270908y = new k(this);
    }

    @Override // im0.f
    public void d() {
        String str = this.f270904u;
        try {
            i1 i1Var = this.f270861h;
            if (i1Var != null) {
                i1Var.x();
            }
            m2.j(str, "startDecoder " + this.f270855b, null);
        } catch (Exception e16) {
            m2.n(str, e16, "startDecoder error", new Object[0]);
        }
    }
}
