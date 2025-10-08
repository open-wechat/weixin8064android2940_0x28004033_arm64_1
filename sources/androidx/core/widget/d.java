package androidx.core.widget;

import android.os.Build;

/* loaded from: classes12.dex */
public interface d {

    /* renamed from: d0, reason: collision with root package name */
    public static final boolean f6776d0;

    static {
        f6776d0 = Build.VERSION.SDK_INT >= 27;
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int i16, int i17, int i18, int i19);

    void setAutoSizeTextTypeWithDefaults(int i16);
}
