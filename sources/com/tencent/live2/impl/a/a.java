package com.tencent.live2.impl.a;

import android.os.Bundle;
import com.tencent.live2.V2TXLivePlayerObserver;

/* loaded from: classes14.dex */
public abstract class a extends V2TXLivePlayerObserver {
    public abstract void onNetworkQuality(int i16);

    public abstract void onPlayEvent(int i16, Bundle bundle);

    public abstract void onPlayNetStatus(Bundle bundle);
}
