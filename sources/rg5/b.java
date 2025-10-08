package rg5;

import android.content.Context;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static Context f345916a;

    public static Context a() {
        Context context = f345916a;
        if (context != null) {
            return context;
        }
        throw new RuntimeException("TinkerClientContext, context is null, please init first");
    }
}
