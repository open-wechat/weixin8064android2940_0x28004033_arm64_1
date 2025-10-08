package ck3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f24600a;

    /* renamed from: b, reason: collision with root package name */
    public AudioCacheInfo f24601b;

    public b(int i16, AudioCacheInfo audioCacheInfo, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? -1 : i16;
        audioCacheInfo = (i17 & 2) != 0 ? null : audioCacheInfo;
        this.f24600a = i16;
        this.f24601b = audioCacheInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24600a == bVar.f24600a && o.b(this.f24601b, bVar.f24601b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f24600a) * 31;
        AudioCacheInfo audioCacheInfo = this.f24601b;
        return iHashCode + (audioCacheInfo == null ? 0 : audioCacheInfo.hashCode());
    }

    public String toString() {
        return "MusicPickerLoadingSelectData(sourceType=" + this.f24600a + ", selectedAudio=" + this.f24601b + ')';
    }
}
