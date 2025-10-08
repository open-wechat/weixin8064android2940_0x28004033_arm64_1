package com.tencent.rtmp;

import android.os.Bundle;

/* loaded from: classes10.dex */
public interface ITXLivePushListener {
    void onNetStatus(Bundle bundle);

    void onPushEvent(int i16, Bundle bundle);
}
