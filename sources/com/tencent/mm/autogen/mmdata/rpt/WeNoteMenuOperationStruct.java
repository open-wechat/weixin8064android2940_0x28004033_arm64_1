package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class WeNoteMenuOperationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60007d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60008e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f60009f;

    /* renamed from: g, reason: collision with root package name */
    public int f60010g;

    @Override // ql3.a
    public int g() {
        return 26791;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60007d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60008e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60009f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60010g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionID:");
        stringBuffer.append(this.f60007d);
        stringBuffer.append("\r\nnoteid:");
        stringBuffer.append(this.f60008e);
        stringBuffer.append("\r\npicStatus:");
        stringBuffer.append(this.f60009f);
        stringBuffer.append("\r\nOperationType:");
        stringBuffer.append(this.f60010g);
        return stringBuffer.toString();
    }
}
