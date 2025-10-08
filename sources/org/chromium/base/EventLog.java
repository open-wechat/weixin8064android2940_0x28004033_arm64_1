package org.chromium.base;

import org.chromium.base.annotations.JNINamespace;

@JNINamespace("base::android")
/* loaded from: classes8.dex */
public class EventLog {
    public static void writeEvent(int i16, int i17) {
        android.util.EventLog.writeEvent(i16, i17);
    }
}
