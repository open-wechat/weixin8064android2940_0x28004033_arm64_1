package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public interface l1 {
    boolean a(double d16, boolean z16);

    void c();

    boolean d(float f16);

    void e();

    void g();

    int getCacheTimeSec();

    int getCurrPosMs();

    int getCurrPosSec();

    int getPlayerType();

    int getVideoDurationSec();

    void i(boolean z16, String str, int i16);

    boolean isPlaying();

    boolean j();

    boolean pause();

    boolean play();

    void setCover(Bitmap bitmap);

    void setFullDirection(int i16);

    void setIsShowBasicControls(boolean z16);

    void setLoop(boolean z16);

    void setLoopCompletionCallback(j1 j1Var);

    void setMute(boolean z16);

    void setScaleType(k1 k1Var);

    void setVideoFooterView(f1 f1Var);

    void start();

    void stop();
}
