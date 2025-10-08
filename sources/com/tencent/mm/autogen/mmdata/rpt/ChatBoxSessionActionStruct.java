package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ChatBoxSessionActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52882d;

    /* renamed from: e, reason: collision with root package name */
    public long f52883e;

    /* renamed from: f, reason: collision with root package name */
    public long f52884f;

    @Override // ql3.a
    public int g() {
        return 24201;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52882d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52883e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52884f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f52882d);
        stringBuffer.append("\r\nredType:");
        stringBuffer.append(this.f52883e);
        stringBuffer.append("\r\ngrayStatus:");
        stringBuffer.append(this.f52884f);
        return stringBuffer.toString();
    }
}
