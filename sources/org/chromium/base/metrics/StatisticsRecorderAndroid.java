package org.chromium.base.metrics;

import org.chromium.base.annotations.JNINamespace;

@JNINamespace("base::android")
/* loaded from: classes15.dex */
public final class StatisticsRecorderAndroid {

    public interface Natives {
        String toJson(int i16);
    }

    private StatisticsRecorderAndroid() {
    }

    public static String toJson(int i16) {
        return StatisticsRecorderAndroidJni.get().toJson(i16);
    }
}
