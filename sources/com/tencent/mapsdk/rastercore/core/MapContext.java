package com.tencent.mapsdk.rastercore.core;

import android.content.Context;

/* loaded from: classes11.dex */
public class MapContext {
    private static volatile Context context;

    public static Context getContext() {
        return context;
    }

    public static void setContext(Context context2) {
        context = context2;
    }
}
