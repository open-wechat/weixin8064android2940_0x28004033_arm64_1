package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class NewFriendAssistActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56767d;

    /* renamed from: e, reason: collision with root package name */
    public long f56768e;

    /* renamed from: f, reason: collision with root package name */
    public long f56769f;

    /* renamed from: g, reason: collision with root package name */
    public long f56770g;

    /* renamed from: h, reason: collision with root package name */
    public long f56771h;

    /* renamed from: i, reason: collision with root package name */
    public String f56772i = "";

    @Override // ql3.a
    public int g() {
        return 24723;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56767d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56768e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56769f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56770g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56771h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56772i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("type_:");
        stringBuffer.append(this.f56767d);
        stringBuffer.append("\r\nstatus_:");
        stringBuffer.append(this.f56768e);
        stringBuffer.append("\r\nis_expired_:");
        stringBuffer.append(this.f56769f);
        stringBuffer.append("\r\nsource_:");
        stringBuffer.append(this.f56770g);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f56771h);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f56772i);
        return stringBuffer.toString();
    }
}
