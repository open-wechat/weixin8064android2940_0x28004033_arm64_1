package com.tencent.shadow.core.common;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public interface IWVACoverViewDelegate {
    void onCreate(Context context, FrameLayout frameLayout);

    default void onDestroy() {
    }

    default void onPause() {
    }

    default void onResume() {
    }

    default void onStart() {
    }

    default void onStop() {
    }
}
