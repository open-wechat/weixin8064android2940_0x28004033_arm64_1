package com.tencent.mm.app;

import android.os.Handler;

/* loaded from: classes11.dex */
public interface r2 extends zq.n {
    Handler getHandler();

    void onAppBackground(String str);

    void onAppForeground(String str);
}
