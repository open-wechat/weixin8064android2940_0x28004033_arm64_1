package com.tencent.mm.minigame;

import android.os.Looper;
import android.os.Process;

/* loaded from: classes11.dex */
public class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f65067a;

    /* renamed from: b, reason: collision with root package name */
    public final String f65068b;

    /* renamed from: c, reason: collision with root package name */
    public final String f65069c;

    /* renamed from: d, reason: collision with root package name */
    public final Throwable f65070d;

    /* renamed from: e, reason: collision with root package name */
    public final int f65071e = Process.myPid();

    /* renamed from: f, reason: collision with root package name */
    public final long f65072f = Thread.currentThread().getId();

    /* renamed from: g, reason: collision with root package name */
    public final long f65073g = Looper.getMainLooper().getThread().getId();

    public q0(int i16, String str, String str2, Throwable th6) {
        this.f65067a = i16;
        this.f65068b = str;
        this.f65069c = str2;
        this.f65070d = th6;
    }
}
