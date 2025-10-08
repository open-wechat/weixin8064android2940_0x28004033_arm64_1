package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppVideoCastStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59970d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f59971e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59972f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f59973g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59974h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f59975i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59976j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59977k = 2;

    /* renamed from: l, reason: collision with root package name */
    public final long f59978l = 3;

    /* renamed from: m, reason: collision with root package name */
    public String f59979m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f59980n = "";

    /* renamed from: o, reason: collision with root package name */
    public long f59981o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59982p = 0;

    @Override // ql3.a
    public int g() {
        return 18144;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59970d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59971e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59972f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59973g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59974h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59975i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59976j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59977k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59978l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59979m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59980n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59981o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59982p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59970d);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59971e);
        stringBuffer.append("\r\nEventTimeMs:");
        stringBuffer.append(this.f59972f);
        stringBuffer.append("\r\nPagePath:");
        stringBuffer.append(this.f59973g);
        stringBuffer.append("\r\nVideoUrl:");
        stringBuffer.append(this.f59974h);
        stringBuffer.append("\r\nEventId:");
        stringBuffer.append(this.f59975i);
        stringBuffer.append("\r\nDeviceCount:");
        stringBuffer.append(this.f59976j);
        stringBuffer.append("\r\nCastResult:");
        stringBuffer.append(this.f59977k);
        stringBuffer.append("\r\nProtocolType:");
        stringBuffer.append(this.f59978l);
        stringBuffer.append("\r\nModelName:");
        stringBuffer.append(this.f59979m);
        stringBuffer.append("\r\nManuFacturer:");
        stringBuffer.append(this.f59980n);
        stringBuffer.append("\r\nVideoState:");
        stringBuffer.append(this.f59981o);
        stringBuffer.append("\r\nComponent:");
        stringBuffer.append(this.f59982p);
        return stringBuffer.toString();
    }
}
