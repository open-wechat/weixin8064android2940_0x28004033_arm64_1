package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Context;
import android.support.v4.os.ResultReceiver;
import androidx.core.app.ComponentActivity;

/* loaded from: classes8.dex */
public abstract class u0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static ResultReceiver a(ResultReceiver resultReceiver, Context context) {
        return (resultReceiver == null || !(context instanceof ComponentActivity)) ? resultReceiver : new ResultReceiverFixLeak$ResultReceiverLifecycleWrapper(resultReceiver, (androidx.lifecycle.y) context);
    }
}
