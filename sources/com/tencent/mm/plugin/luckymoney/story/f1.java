package com.tencent.mm.plugin.luckymoney.story;

import android.os.SystemClock;

/* loaded from: classes10.dex */
public abstract class f1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f137162a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static String f137163b = null;

    /* renamed from: c, reason: collision with root package name */
    public static int f137164c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static String f137165d = null;

    /* renamed from: e, reason: collision with root package name */
    public static int f137166e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static long f137167f;

    /* renamed from: g, reason: collision with root package name */
    public static String f137168g;

    public static void a(int i16) {
        if (f137167f > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20255, Integer.valueOf(f137162a), f137163b, Integer.valueOf(f137164c), 0, f137165d, Integer.valueOf(f137166e), Integer.valueOf(i16), Long.valueOf((SystemClock.elapsedRealtime() - f137167f) / 1000), f137168g);
        }
        f137162a = 0;
        f137167f = -1L;
        f137163b = null;
        f137164c = 0;
        f137165d = null;
        f137166e = 1;
        f137168g = "";
    }
}
