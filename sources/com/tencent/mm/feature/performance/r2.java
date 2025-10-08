package com.tencent.mm.feature.performance;

import android.app.Activity;
import com.tencent.mm.app.i6;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class r2 extends i6 {

    /* renamed from: d, reason: collision with root package name */
    public static WeakReference f63707d;

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "onActivityStarted, activity:%s", activity);
        f63707d = new WeakReference(activity);
    }
}
