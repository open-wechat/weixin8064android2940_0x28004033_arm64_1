package po0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f329126d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AudioCacheInfo audioCacheInfo) {
        super(0);
        this.f329126d = audioCacheInfo;
    }

    @Override // di5.a
    public Object invoke() {
        AudioCacheInfo audioCacheInfo = this.f329126d;
        if (audioCacheInfo != null) {
            zj3.n.f445315a.a(com.tencent.mm.plugin.vlog.model.i0.f165543f, audioCacheInfo);
        }
        return oh5.f0.f319900a;
    }
}
