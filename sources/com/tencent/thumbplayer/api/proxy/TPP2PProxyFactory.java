package com.tencent.thumbplayer.api.proxy;

import android.content.Context;
import com.tencent.thumbplayer.datatransport.TPPreloadProxyImpl;

/* loaded from: classes14.dex */
public class TPP2PProxyFactory {
    public static ITPPreloadProxy createPreloadManager(Context context, int i16) {
        return new TPPreloadProxyImpl(context, i16);
    }
}
