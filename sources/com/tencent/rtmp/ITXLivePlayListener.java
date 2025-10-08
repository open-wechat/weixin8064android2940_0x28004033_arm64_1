package com.tencent.rtmp;

import android.os.Bundle;

/* loaded from: classes13.dex */
public interface ITXLivePlayListener {
    void onNetStatus(Bundle bundle);

    void onPlayEvent(int i16, Bundle bundle);
}
