package com.tencent.mapsdk.internal;

import android.content.Context;

/* loaded from: classes11.dex */
public class rm {

    /* renamed from: a, reason: collision with root package name */
    private static final int f32667a = 0;

    /* renamed from: b, reason: collision with root package name */
    private static int f32668b;

    public static void a(Context context) {
        synchronized (rm.class) {
            f32668b = my.a(context).b(er.f30845z);
        }
    }

    public static void a(Context context, int i16) {
        synchronized (rm.class) {
            f32668b = i16;
            my.a(context).a(er.f30845z, i16);
        }
    }

    public static int a() {
        int i16;
        synchronized (rm.class) {
            i16 = f32668b;
        }
        return i16;
    }
}
