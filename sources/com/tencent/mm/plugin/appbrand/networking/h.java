package com.tencent.mm.plugin.appbrand.networking;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: a */
    public static volatile boolean f81110a = false;

    /* renamed from: b */
    public static volatile int f81111b = 4;

    public static final int a() {
        int i16 = f81110a ? 6 : 4;
        return !ph5.z.E(new Integer[]{4, 6}, Integer.valueOf(f81111b)) ? i16 | 1 : i16;
    }
}
