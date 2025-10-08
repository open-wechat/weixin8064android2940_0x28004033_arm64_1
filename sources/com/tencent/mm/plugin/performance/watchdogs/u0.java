package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes3.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f144330a;

    /* renamed from: b, reason: collision with root package name */
    public final int f144331b;

    /* renamed from: c, reason: collision with root package name */
    public long f144332c;

    public u0(String str, int i16) {
        this.f144330a = str;
        this.f144331b = i16;
    }

    public String toString() {
        return this.f144330a + "|pid:" + this.f144331b + "|pss:" + this.f144332c;
    }
}
