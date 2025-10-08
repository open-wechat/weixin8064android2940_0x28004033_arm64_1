package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class DiscoverNearbyEntranceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53100d;

    /* renamed from: e, reason: collision with root package name */
    public long f53101e;

    /* renamed from: h, reason: collision with root package name */
    public long f53104h;

    /* renamed from: f, reason: collision with root package name */
    public String f53102f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53103g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53105i = "";

    @Override // ql3.a
    public int g() {
        return 21831;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53100d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53101e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53102f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53103g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53104h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53105i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionTimestamp:");
        stringBuffer.append(this.f53100d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53101e);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f53102f);
        stringBuffer.append("\r\nContextID:");
        stringBuffer.append(this.f53103g);
        stringBuffer.append("\r\nEntrance_Type:");
        stringBuffer.append(this.f53104h);
        stringBuffer.append("\r\nEntrance_Extra:");
        stringBuffer.append(this.f53105i);
        return stringBuffer.toString();
    }
}
