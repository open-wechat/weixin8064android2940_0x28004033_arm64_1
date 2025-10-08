package pp2;

import android.graphics.SurfaceTexture;
import android.view.View;

/* loaded from: classes2.dex */
public interface k4 {
    static /* synthetic */ boolean o(k4 k4Var, Integer num, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startOrPlay");
        }
        if ((i16 & 1) != 0) {
            num = null;
        }
        return k4Var.H(num);
    }

    boolean H(Integer num);

    boolean a(double d16, boolean z16);

    void b();

    void c();

    long getCurrentPlayMs();

    int getCurrentPlaySecond();

    long getCurrentStartPlayMs();

    int getVideoDuration();

    long getVideoDurationMs();

    View getVideoView();

    boolean getVideoViewFocused();

    boolean isPlaying();

    boolean pause();

    boolean play();

    void setCustomSurfaceTexture(SurfaceTexture surfaceTexture);

    void setIMMVideoViewCallback(ma maVar);

    void setLoop(boolean z16);

    void setMute(boolean z16);

    void setVideoViewFocused(boolean z16);

    void stop();

    boolean w(double d16, boolean z16, int i16);

    boolean x();
}
