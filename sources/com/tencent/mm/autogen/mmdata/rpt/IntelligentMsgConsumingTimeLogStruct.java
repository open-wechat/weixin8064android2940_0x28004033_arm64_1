package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class IntelligentMsgConsumingTimeLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55696d;

    /* renamed from: e, reason: collision with root package name */
    public long f55697e;

    /* renamed from: f, reason: collision with root package name */
    public long f55698f;

    @Override // ql3.a
    public int g() {
        return 24737;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55696d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55697e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55698f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("imagecount:");
        stringBuffer.append(this.f55696d);
        stringBuffer.append("\r\nconsumingtime:");
        stringBuffer.append(this.f55697e);
        stringBuffer.append("\r\nmodel:");
        stringBuffer.append(this.f55698f);
        return stringBuffer.toString();
    }
}
