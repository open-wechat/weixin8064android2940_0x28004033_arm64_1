package dj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f211957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AudioCacheInfo audioCacheInfo) {
        super(2);
        this.f211957d = audioCacheInfo;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        this.f211957d.f146501m = ((Boolean) obj).booleanValue();
        return f0.f319900a;
    }
}
