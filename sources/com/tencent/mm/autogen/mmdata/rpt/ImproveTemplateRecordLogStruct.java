package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class ImproveTemplateRecordLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55661d;

    /* renamed from: e, reason: collision with root package name */
    public int f55662e;

    /* renamed from: f, reason: collision with root package name */
    public String f55663f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55664g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55665h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55666i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f55667j;

    @Override // ql3.a
    public int g() {
        return 29070;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55661d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55662e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55663f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55664g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55665h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55666i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55667j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f55661d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55662e);
        stringBuffer.append("\r\nTemplateId:");
        stringBuffer.append(this.f55663f);
        stringBuffer.append("\r\nFollowTemplateId:");
        stringBuffer.append(this.f55664g);
        stringBuffer.append("\r\nMusicId:");
        stringBuffer.append(this.f55665h);
        stringBuffer.append("\r\nFollowMusicId:");
        stringBuffer.append(this.f55666i);
        stringBuffer.append("\r\nTemplatePosition:");
        stringBuffer.append(this.f55667j);
        return stringBuffer.toString();
    }
}
