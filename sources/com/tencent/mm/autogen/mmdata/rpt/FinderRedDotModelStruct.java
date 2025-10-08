package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class FinderRedDotModelStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54864d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54865e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f54866f;

    @Override // ql3.a
    public int g() {
        return 35362;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54864d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54865e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54866f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("current_list:");
        stringBuffer.append(this.f54864d);
        stringBuffer.append("\r\noutput_list:");
        stringBuffer.append(this.f54865e);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f54866f);
        return stringBuffer.toString();
    }
}
