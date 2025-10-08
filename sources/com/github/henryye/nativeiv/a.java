package com.github.henryye.nativeiv;

import android.graphics.Bitmap;
import com.github.henryye.nativeiv.ImageDecodeConfig;

/* loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25699a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f25700b;

    static {
        int[] iArr = new int[ImageDecodeConfig.ReferrerPolicy.values().length];
        f25700b = iArr;
        try {
            iArr[ImageDecodeConfig.ReferrerPolicy.NO_REFERRER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f25700b[ImageDecodeConfig.ReferrerPolicy.ORIGIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[Bitmap.Config.values().length];
        f25699a = iArr2;
        try {
            iArr2[Bitmap.Config.ARGB_8888.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f25699a[Bitmap.Config.RGB_565.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f25699a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f25699a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
