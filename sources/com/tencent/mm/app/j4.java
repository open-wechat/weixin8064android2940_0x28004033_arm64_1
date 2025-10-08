package com.tencent.mm.app;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import java.lang.Thread;

/* loaded from: classes11.dex */
public abstract class j4 {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f50877a = {false};

    /* renamed from: b, reason: collision with root package name */
    public static final Thread.UncaughtExceptionHandler[] f50878b = {null};

    /* renamed from: c, reason: collision with root package name */
    public static final ParcelFileDescriptor[] f50879c = {null};

    /* renamed from: d, reason: collision with root package name */
    public static final ParcelFileDescriptor[] f50880d = {null};

    /* renamed from: e, reason: collision with root package name */
    public static final Thread.UncaughtExceptionHandler f50881e = new i4();

    public static void a() {
        eo.d0.o("wechatcrash");
        ParcelFileDescriptor[] parcelFileDescriptorArr = f50880d;
        synchronized (parcelFileDescriptorArr) {
            ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArr[0];
            ParcelFileDescriptor parcelFileDescriptor2 = po.c.f329103a;
            if (parcelFileDescriptor2 != null && parcelFileDescriptor2 != parcelFileDescriptor) {
                throw new IllegalArgumentException("Try to change dumpTo fd after first calling instance().");
            }
            po.c.f329103a = parcelFileDescriptor;
            int i16 = po.b.f329102a;
        }
    }

    public static void b(Context context, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        boolean[] zArr = f50877a;
        boolean z16 = true;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!zArr[0]) {
                    zArr[0] = true;
                    z16 = false;
                }
            }
        }
        if (z16) {
            return;
        }
        ParcelFileDescriptor[] parcelFileDescriptorArr = f50879c;
        synchronized (parcelFileDescriptorArr) {
            parcelFileDescriptorArr[0] = parcelFileDescriptor;
        }
        ParcelFileDescriptor[] parcelFileDescriptorArr2 = f50880d;
        synchronized (parcelFileDescriptorArr2) {
            parcelFileDescriptorArr2[0] = parcelFileDescriptor2;
        }
        Thread.UncaughtExceptionHandler[] uncaughtExceptionHandlerArr = f50878b;
        if (uncaughtExceptionHandlerArr[0] == null) {
            synchronized (uncaughtExceptionHandlerArr) {
                if (uncaughtExceptionHandlerArr[0] == null) {
                    uncaughtExceptionHandlerArr[0] = Thread.getDefaultUncaughtExceptionHandler();
                    Thread.setDefaultUncaughtExceptionHandler(f50881e);
                }
            }
        }
        a();
        k4.f(context, parcelFileDescriptor);
    }
}
