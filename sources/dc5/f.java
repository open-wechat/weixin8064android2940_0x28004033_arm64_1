package dc5;

import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import di5.l;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public interface f {
    static /* synthetic */ void K(f fVar, di5.a aVar, di5.a aVar2, p pVar, l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i16 & 1) != 0) {
            aVar = null;
        }
        if ((i16 & 2) != 0) {
            aVar2 = null;
        }
        if ((i16 & 4) != 0) {
            pVar = null;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        fVar.l(aVar, aVar2, pVar, lVar);
    }

    Object d();

    View e();

    default boolean f() {
        return false;
    }

    default void g(Rect currentRect) {
        o.g(currentRect, "currentRect");
    }

    long getBindFeedId();

    View getCoverView();

    Object getLivePlayer();

    int getPlayStatus();

    String getStreamId();

    TextureView getTextureView();

    int getVideoHeight();

    float getVideoRatioWH();

    int getVideoWidth();

    boolean i();

    boolean isMute();

    boolean isPlaying();

    boolean j();

    Object k();

    void l(di5.a aVar, di5.a aVar2, p pVar, l lVar);

    View p();

    boolean pause();

    void release();

    void resume();

    void setMute(boolean z16);

    void stop();
}
