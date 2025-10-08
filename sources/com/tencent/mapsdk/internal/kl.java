package com.tencent.mapsdk.internal;

import android.content.Context;
import android.util.TypedValue;

/* loaded from: classes6.dex */
public final class kl {
    public static int a(Context context, int i16) {
        return (int) TypedValue.applyDimension(1, i16, context.getResources().getDisplayMetrics());
    }
}
