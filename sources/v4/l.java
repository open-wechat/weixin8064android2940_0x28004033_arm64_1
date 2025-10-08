package v4;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f378164a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f378165b;

    public l(String str, Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
        }
        this.f378164a = str;
        this.f378165b = bundle;
    }
}
