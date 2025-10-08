package xq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f426546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(AudioCacheInfo audioCacheInfo) {
        super(0);
        this.f426546d = audioCacheInfo;
    }

    @Override // di5.a
    public Object invoke() {
        AudioCacheInfo audioCacheInfo = this.f426546d;
        if (audioCacheInfo != null) {
            zj3.n.f445315a.a(com.tencent.mm.plugin.vlog.model.i0.f165542e, audioCacheInfo);
        }
        return oh5.f0.f319900a;
    }
}
