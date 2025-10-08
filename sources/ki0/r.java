package ki0;

import com.tencent.trtc.TRTCCloudDef;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final TRTCCloudDef.TRTCPublishTarget f289662a;

    /* renamed from: b, reason: collision with root package name */
    public final TRTCCloudDef.TRTCStreamEncoderParam f289663b;

    /* renamed from: c, reason: collision with root package name */
    public final TRTCCloudDef.TRTCStreamMixingConfig f289664c;

    public r(TRTCCloudDef.TRTCPublishTarget publishTarget, TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam, TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig) {
        kotlin.jvm.internal.o.g(publishTarget, "publishTarget");
        this.f289662a = publishTarget;
        this.f289663b = tRTCStreamEncoderParam;
        this.f289664c = tRTCStreamMixingConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f289662a, rVar.f289662a) && kotlin.jvm.internal.o.b(this.f289663b, rVar.f289663b) && kotlin.jvm.internal.o.b(this.f289664c, rVar.f289664c);
    }

    public int hashCode() {
        int iHashCode = this.f289662a.hashCode() * 31;
        TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam = this.f289663b;
        int iHashCode2 = (iHashCode + (tRTCStreamEncoderParam == null ? 0 : tRTCStreamEncoderParam.hashCode())) * 31;
        TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig = this.f289664c;
        return iHashCode2 + (tRTCStreamMixingConfig != null ? tRTCStreamMixingConfig.hashCode() : 0);
    }

    public String toString() {
        return "FinderLivePublishMediaStreamDataWrap(publishTarget=" + this.f289662a + ", streamEncoderParam=" + this.f289663b + ", streamMixingConfig=" + this.f289664c + ')';
    }
}
