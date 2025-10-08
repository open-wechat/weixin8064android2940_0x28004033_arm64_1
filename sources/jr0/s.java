package jr0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class s extends u {

    /* renamed from: a, reason: collision with root package name */
    public final MJMusicInfo f282888a;

    /* renamed from: b, reason: collision with root package name */
    public final o f282889b;

    /* renamed from: c, reason: collision with root package name */
    public final AudioCacheInfo f282890c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MJMusicInfo music, o source, AudioCacheInfo audioCacheInfo) {
        super(null);
        kotlin.jvm.internal.o.g(music, "music");
        kotlin.jvm.internal.o.g(source, "source");
        this.f282888a = music;
        this.f282889b = source;
        this.f282890c = audioCacheInfo;
    }
}
