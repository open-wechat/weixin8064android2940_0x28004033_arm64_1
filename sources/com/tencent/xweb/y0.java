package com.tencent.xweb;

import java.io.InputStream;
import java.util.Map;

/* loaded from: classes6.dex */
public class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f204623a;

    /* renamed from: b, reason: collision with root package name */
    public final String f204624b;

    /* renamed from: c, reason: collision with root package name */
    public int f204625c;

    /* renamed from: d, reason: collision with root package name */
    public String f204626d;

    /* renamed from: e, reason: collision with root package name */
    public Map f204627e;

    /* renamed from: f, reason: collision with root package name */
    public InputStream f204628f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f204629g;

    public y0(String str, String str2, InputStream inputStream) {
        this.f204625c = 200;
        this.f204629g = false;
        this.f204623a = str;
        this.f204624b = str2;
        this.f204628f = inputStream;
        this.f204629g = false;
    }

    public y0(String str, String str2, int i16, String str3, Map map, InputStream inputStream) {
        this(str, str2, inputStream);
        this.f204625c = i16;
        this.f204626d = str3;
        this.f204627e = map;
        this.f204629g = true;
    }
}
