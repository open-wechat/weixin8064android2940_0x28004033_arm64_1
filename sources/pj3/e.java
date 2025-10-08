package pj3;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public interface e {
    static /* synthetic */ void c(e eVar, int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSelectMusic");
        }
        if ((i17 & 8) != 0) {
            z17 = false;
        }
        eVar.e(i16, audioCacheInfo, z16, z17);
    }

    default void a() {
    }

    default void b(AudioCacheInfo info) {
        o.g(info, "info");
    }

    void d(int i16, f fVar);

    void e(int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17);

    default void f() {
    }

    void g(AudioCacheInfo audioCacheInfo, int i16, View view, boolean z16, boolean z17, Bundle bundle);
}
