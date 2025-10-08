package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FavoriteNoteClickReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53505d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f53506e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53507f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f53508g;

    @Override // ql3.a
    public int g() {
        return 14547;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53505d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53506e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53507f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53508g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OperationType:");
        stringBuffer.append(this.f53505d);
        stringBuffer.append("\r\nsessionID:");
        stringBuffer.append(this.f53506e);
        stringBuffer.append("\r\nnoteid:");
        stringBuffer.append(this.f53507f);
        stringBuffer.append("\r\npicStatus:");
        stringBuffer.append(this.f53508g);
        return stringBuffer.toString();
    }
}
