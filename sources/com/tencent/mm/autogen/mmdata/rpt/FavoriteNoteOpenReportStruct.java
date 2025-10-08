package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FavoriteNoteOpenReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53509d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f53510e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53511f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f53512g;

    /* renamed from: h, reason: collision with root package name */
    public int f53513h;

    /* renamed from: i, reason: collision with root package name */
    public int f53514i;

    @Override // ql3.a
    public int g() {
        return 14789;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53509d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53510e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53511f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53512g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53513h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53514i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpenNoteFrom:");
        stringBuffer.append(this.f53509d);
        stringBuffer.append("\r\nsessionID:");
        stringBuffer.append(this.f53510e);
        stringBuffer.append("\r\nnoteid:");
        stringBuffer.append(this.f53511f);
        stringBuffer.append("\r\npicStatus:");
        stringBuffer.append(this.f53512g);
        stringBuffer.append("\r\nowner:");
        stringBuffer.append(this.f53513h);
        stringBuffer.append("\r\npicViewCnt:");
        stringBuffer.append(this.f53514i);
        return stringBuffer.toString();
    }
}
