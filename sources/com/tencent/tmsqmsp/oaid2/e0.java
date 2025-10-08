package com.tencent.tmsqmsp.oaid2;

/* loaded from: classes14.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public int f202189a;

    /* renamed from: b, reason: collision with root package name */
    public long f202190b;

    /* renamed from: c, reason: collision with root package name */
    public String f202191c;

    /* renamed from: d, reason: collision with root package name */
    public String f202192d;

    public e0(String str) {
        this.f202191c = str;
    }

    public void a(long j16) {
        this.f202190b = j16;
    }

    public void b() {
        this.f202190b = 0L;
    }

    public void a(String str) {
        this.f202192d = str;
    }

    public boolean a() {
        return this.f202190b > System.currentTimeMillis();
    }

    public void a(int i16) {
        this.f202189a = i16;
    }
}
