package com.tencent.mm.ui;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.hardcoder.WXHardCoderJNI;

/* loaded from: classes9.dex */
public class a8 implements Runnable {
    public a8(b8 b8Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        WXHardCoderJNI.getInstance().terminateApp(Process.myTid(), SystemClock.elapsedRealtimeNanos());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump terminateApp done", null);
    }
}
