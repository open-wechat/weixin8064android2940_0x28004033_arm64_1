package ck3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f24598a;

    /* renamed from: b, reason: collision with root package name */
    public AudioCacheInfo f24599b;

    public a(int i16, AudioCacheInfo audioCacheInfo, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? -1 : i16;
        audioCacheInfo = (i17 & 2) != 0 ? null : audioCacheInfo;
        this.f24598a = i16;
        this.f24599b = audioCacheInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24598a == aVar.f24598a && o.b(this.f24599b, aVar.f24599b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f24598a) * 31;
        AudioCacheInfo audioCacheInfo = this.f24599b;
        return iHashCode + (audioCacheInfo == null ? 0 : audioCacheInfo.hashCode());
    }

    public String toString() {
        return "MusicPickerCurrentSelectData(sourceType=" + this.f24598a + ", selectedAudio=" + this.f24599b + ')';
    }
}
