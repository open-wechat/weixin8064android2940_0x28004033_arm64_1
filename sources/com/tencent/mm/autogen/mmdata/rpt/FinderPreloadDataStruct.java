package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderPreloadDataStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f54790f;

    /* renamed from: g, reason: collision with root package name */
    public int f54791g;

    /* renamed from: i, reason: collision with root package name */
    public long f54793i;

    /* renamed from: j, reason: collision with root package name */
    public int f54794j;

    /* renamed from: l, reason: collision with root package name */
    public long f54796l;

    /* renamed from: n, reason: collision with root package name */
    public long f54798n;

    /* renamed from: d, reason: collision with root package name */
    public String f54788d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54789e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54792h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54795k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54797m = "";

    @Override // ql3.a
    public int g() {
        return 24123;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54788d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54789e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54790f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54791g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54792h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54793i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54794j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54795k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54796l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54797m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54798n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("opType:");
        stringBuffer.append(this.f54788d);
        stringBuffer.append("\r\nPreloadSource:");
        stringBuffer.append(this.f54789e);
        stringBuffer.append("\r\ntabType:");
        stringBuffer.append(this.f54790f);
        stringBuffer.append("\r\npullType:");
        stringBuffer.append(this.f54791g);
        stringBuffer.append("\r\nentranceRedDotObjectId:");
        stringBuffer.append(this.f54792h);
        stringBuffer.append("\r\nentranceRedDotScene:");
        stringBuffer.append(this.f54793i);
        stringBuffer.append("\r\nentranceRedDotPreloadFlag:");
        stringBuffer.append(this.f54794j);
        stringBuffer.append("\r\nserverConfig:");
        stringBuffer.append(this.f54795k);
        stringBuffer.append("\r\nrefreshPrefetchStatus:");
        stringBuffer.append(this.f54796l);
        stringBuffer.append("\r\nclearCacheSource:");
        stringBuffer.append(this.f54797m);
        stringBuffer.append("\r\ninnerVersion:");
        stringBuffer.append(this.f54798n);
        return stringBuffer.toString();
    }

    public FinderPreloadDataStruct p(String str) {
        this.f54788d = b("opType", str, true);
        return this;
    }

    public FinderPreloadDataStruct q(String str) {
        this.f54789e = b("PreloadSource", str, true);
        return this;
    }
}
