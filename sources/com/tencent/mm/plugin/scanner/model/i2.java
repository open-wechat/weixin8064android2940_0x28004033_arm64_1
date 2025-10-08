package com.tencent.mm.plugin.scanner.model;

import java.util.Arrays;

/* loaded from: classes13.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public String f149598a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f149599b = "";

    /* renamed from: c, reason: collision with root package name */
    public long f149600c;

    /* renamed from: d, reason: collision with root package name */
    public long f149601d;

    /* renamed from: e, reason: collision with root package name */
    public long f149602e;

    /* renamed from: f, reason: collision with root package name */
    public int f149603f;

    /* renamed from: g, reason: collision with root package name */
    public long f149604g;

    /* renamed from: h, reason: collision with root package name */
    public long f149605h;

    /* renamed from: i, reason: collision with root package name */
    public long f149606i;

    /* renamed from: j, reason: collision with root package name */
    public int f149607j;

    public String toString() {
        String str = String.format("ScanReportInfo tabSession: %s, scanSession: %s, show: %d, dismiss: %d, time: %d, exitType: %d", Arrays.copyOf(new Object[]{this.f149598a, this.f149599b, Long.valueOf(this.f149600c), Long.valueOf(this.f149601d), Long.valueOf(this.f149602e), Integer.valueOf(this.f149603f)}, 6));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
