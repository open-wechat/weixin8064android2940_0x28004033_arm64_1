package androidx.core.widget;

import android.widget.TextView;

/* loaded from: classes12.dex */
public abstract class x {
    public static int a(TextView textView) {
        return textView.getAutoSizeMaxTextSize();
    }

    public static int b(TextView textView) {
        return textView.getAutoSizeMinTextSize();
    }

    public static int c(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static int[] d(TextView textView) {
        return textView.getAutoSizeTextAvailableSizes();
    }

    public static int e(TextView textView) {
        return textView.getAutoSizeTextType();
    }

    public static void f(TextView textView, int i16, int i17, int i18, int i19) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i16, i17, i18, i19);
    }

    public static void g(TextView textView, int[] iArr, int i16) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i16);
    }

    public static void h(TextView textView, int i16) {
        textView.setAutoSizeTextTypeWithDefaults(i16);
    }
}
