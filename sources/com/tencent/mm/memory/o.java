package com.tencent.mm.memory;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a */
    public static final m f64958a = new m();

    /* renamed from: b */
    public static final p f64959b = new p();

    /* renamed from: c */
    public static int f64960c = -1;

    public static boolean a() {
        boolean zC = eo.h.c(19);
        boolean z16 = x8.f182599a;
        String property = System.getProperty("java.vm.version");
        m2.j("MicroMsg.PlatformBitmapFactory", "canUseInBitmapFactory, isVersionMatch: %b, isART: %b, result: %s", Boolean.valueOf(zC), Boolean.valueOf(!x8.K0(property) && property.startsWith("2")), Boolean.valueOf(zC));
        return zC;
    }

    public static o c() {
        if (f64960c == -1) {
            if (a()) {
                f64960c = 1;
            } else {
                f64960c = 2;
            }
        }
        return f64960c != 1 ? f64959b : f64958a;
    }

    public abstract Bitmap b(String str, BitmapFactory.Options options);

    public abstract void d(Bitmap bitmap);

    public abstract Bitmap e(String str, Rect rect, BitmapFactory.Options options);

    public void f(InputStream inputStream) throws IOException {
        try {
            inputStream.reset();
        } catch (Exception e16) {
            m2.n("MicroMsg.PlatformBitmapFactory", e16, "reset stream error: %s", e16.getMessage());
        }
    }
}
