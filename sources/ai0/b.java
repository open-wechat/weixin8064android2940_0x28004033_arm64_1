package ai0;

import android.view.Surface;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public interface b {
    Surface getSurface();

    void l(int i16, int i17);

    void release();

    void reset();

    void s(boolean z16);

    void setRenderMode(int i16);

    void setRenderRotation(int i16);

    void startPlay();

    void stopPlay(boolean z16);

    boolean t(TXCloudVideoView tXCloudVideoView);

    void u(TXCloudVideoView tXCloudVideoView);

    void v(int i16, int i17);
}
