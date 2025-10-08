package jn0;

import android.content.Context;
import com.tencent.mm.modelcontrol.VideoTransPara;
import hn0.q;

/* loaded from: classes13.dex */
public interface a extends d {
    boolean c();

    default boolean g() {
        return false;
    }

    q getCameraPreviewView();

    Context getContext();

    default VideoTransPara getDaemonVideoTransPara() {
        return getVideoTransPara();
    }

    fn0.a getEncodeConfig();

    default pm0.c getPreviewRenderer() {
        return null;
    }

    default pm0.c getRecordRenderer() {
        return null;
    }

    default kn0.b getRecorder() {
        return null;
    }

    VideoTransPara getVideoTransPara();

    default boolean isMute() {
        return false;
    }

    default boolean n() {
        return false;
    }
}
