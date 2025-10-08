package pj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import jk3.g;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public interface f {
    default void a(int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17, int i17, boolean z18) {
    }

    void b(int i16, String str);

    void c(int i16, String str);

    default void d(int i16, String musicKey) {
        o.g(musicKey, "musicKey");
    }

    default void e(int i16, String musicKey, g mode) {
        o.g(musicKey, "musicKey");
        o.g(mode, "mode");
    }

    void f(int i16, String str);
}
