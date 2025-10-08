package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsCoverActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57590d;

    /* renamed from: e, reason: collision with root package name */
    public int f57591e;

    /* renamed from: g, reason: collision with root package name */
    public int f57593g;

    /* renamed from: f, reason: collision with root package name */
    public String f57592f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57594h = "";

    @Override // ql3.a
    public int g() {
        return 23665;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57590d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57591e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57592f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57593g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57594h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f57590d);
        stringBuffer.append("\r\nContentType:");
        stringBuffer.append(this.f57591e);
        stringBuffer.append("\r\nOwnerUsername:");
        stringBuffer.append(this.f57592f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f57593g);
        stringBuffer.append("\r\nFinderFeedID:");
        stringBuffer.append(this.f57594h);
        return stringBuffer.toString();
    }
}
