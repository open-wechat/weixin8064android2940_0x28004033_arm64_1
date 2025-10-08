package com.tencent.mm.plugin.appbrand.debugger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final DebuggerShellClientProcessHelper$receiver$1 f73315a = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.appbrand.debugger.DebuggerShellClientProcessHelper$receiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            DebuggerShell.a();
            com.tencent.mm.plugin.appbrand.report.quality.u1.b();
        }
    };
}
