package ho0;

import com.tencent.maas.utils.MJAudioPCMExtractor;

/* loaded from: classes6.dex */
public final class l0 implements MJAudioPCMExtractor.OnProgress {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f263557a;

    public l0(di5.l lVar) {
        this.f263557a = lVar;
    }

    @Override // com.tencent.maas.utils.MJAudioPCMExtractor.OnProgress
    public final void onProgress(float f16) {
        this.f263557a.invoke(Float.valueOf(f16));
    }
}
