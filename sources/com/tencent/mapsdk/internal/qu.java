package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Build;

/* loaded from: classes11.dex */
public final class qu {

    /* renamed from: a */
    public final mv f32501a;

    /* renamed from: b */
    public boolean f32502b;

    /* renamed from: c */
    public final bd f32503c;

    public qu(Context context, bd bdVar, String str) {
        this.f32503c = bdVar;
        if (str == null) {
            this.f32501a = my.a(context);
        } else {
            this.f32501a = mx.a(context, str);
        }
        if (!a()) {
            bdVar.i().c(false);
        } else {
            this.f32502b = this.f32501a.c(er.E);
            bdVar.i().c(this.f32502b);
        }
    }

    public static boolean a() {
        String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
        return (strArr == null || strArr.length == 0) ? false : true;
    }

    private void b() {
        if (!a()) {
            this.f32503c.i().c(false);
        } else {
            this.f32502b = this.f32501a.c(er.E);
            this.f32503c.i().c(this.f32502b);
        }
    }

    private void a(boolean z16) {
        if (a()) {
            this.f32502b = z16;
            this.f32501a.a(er.E, z16);
            this.f32503c.i().c(this.f32502b);
            return;
        }
        this.f32503c.i().c(false);
    }
}
