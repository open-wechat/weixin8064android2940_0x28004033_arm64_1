package com.tencent.xweb;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f204288a;

    /* renamed from: b, reason: collision with root package name */
    public final int f204289b;

    /* renamed from: c, reason: collision with root package name */
    public final String f204290c;

    /* renamed from: d, reason: collision with root package name */
    public final long f204291d;

    /* renamed from: e, reason: collision with root package name */
    public String f204292e;

    /* renamed from: f, reason: collision with root package name */
    public int f204293f;

    /* renamed from: g, reason: collision with root package name */
    public final String f204294g;

    /* renamed from: h, reason: collision with root package name */
    public long f204295h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f204296i = -1;

    /* renamed from: j, reason: collision with root package name */
    public long f204297j = -1;

    /* renamed from: k, reason: collision with root package name */
    public long f204298k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f204299l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f204300m = Platform.UNKNOWN;

    /* renamed from: n, reason: collision with root package name */
    public String f204301n = LiteAppCenter.FRAMEWORK_TYPE_NONE;

    /* renamed from: o, reason: collision with root package name */
    public long f204302o = -1;

    public j(int i16, String str, long j16, String str2, int i17, String str3) {
        this.f204288a = "";
        this.f204289b = -1;
        this.f204290c = "";
        this.f204291d = -1L;
        this.f204292e = "";
        this.f204293f = -1;
        this.f204294g = "";
        this.f204288a = XWalkEnvironment.m(Platform.UNKNOWN);
        this.f204289b = i16;
        this.f204290c = str;
        this.f204291d = j16;
        this.f204292e = str2;
        this.f204293f = i17;
        this.f204294g = str3;
    }

    public void a(long j16, long j17, int i16, String str) {
        this.f204296i = j16;
        this.f204297j = j16 - this.f204295h;
        this.f204298k = j17 - this.f204302o;
        this.f204299l = i16;
        this.f204300m = str;
    }
}
