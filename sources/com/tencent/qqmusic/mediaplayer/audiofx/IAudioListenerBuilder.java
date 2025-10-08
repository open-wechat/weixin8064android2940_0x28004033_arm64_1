package com.tencent.qqmusic.mediaplayer.audiofx;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes8.dex */
public interface IAudioListenerBuilder {
    IAudioListener createAudioEffect(Bundle bundle);

    Bundle getConfiguration(int i16, Bundle bundle);

    String getId();

    void init(Context context);

    boolean isEnabled();

    void release();

    void setConfiguration(int i16, Bundle bundle);

    boolean setEnabled(boolean z16);

    void setListener(OnBuilderStateChangedListener onBuilderStateChangedListener);
}
