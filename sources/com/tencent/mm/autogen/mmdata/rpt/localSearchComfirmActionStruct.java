package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class localSearchComfirmActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60215d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f60216e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f60217f = "";

    @Override // ql3.a
    public int g() {
        return 15776;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60215d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60216e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60217f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionScene:");
        stringBuffer.append(this.f60215d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f60216e);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f60217f);
        return stringBuffer.toString();
    }
}
