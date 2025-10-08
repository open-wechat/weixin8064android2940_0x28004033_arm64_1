package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes12.dex */
public abstract class v4 {
    /* JADX WARN: Multi-variable type inference failed */
    public static w4 a(Context context) {
        Context baseContext;
        if (context == 0) {
            return null;
        }
        if (context instanceof w4) {
            return (w4) context;
        }
        if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
            return null;
        }
        return a(baseContext);
    }
}
