package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes8.dex */
public interface y {
    void a(Intent intent, Bundle bundle);

    boolean b();

    void onDestroy();

    void onPause();

    void onResume();
}
