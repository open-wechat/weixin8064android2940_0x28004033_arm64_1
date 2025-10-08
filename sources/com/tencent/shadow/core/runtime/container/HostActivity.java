package com.tencent.shadow.core.runtime.container;

import android.app.Activity;
import android.content.Context;
import android.view.Window;

/* loaded from: classes14.dex */
public interface HostActivity {
    Activity getImplementActivity();

    Object getImplementEditText(Context context);

    Object getImplementSurfaceView(Context context);

    Window getImplementWindow();
}
