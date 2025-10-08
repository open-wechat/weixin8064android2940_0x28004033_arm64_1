package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class FinderPostSelectPageActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54711d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54712e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f54713f;

    /* renamed from: g, reason: collision with root package name */
    public long f54714g;

    /* renamed from: h, reason: collision with root package name */
    public long f54715h;

    @Override // ql3.a
    public int g() {
        return 21149;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54711d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54712e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54713f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54714g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54715h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickId:");
        stringBuffer.append(this.f54711d);
        stringBuffer.append("\r\nPostId:");
        stringBuffer.append(this.f54712e);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f54713f);
        stringBuffer.append("\r\nActionTimeStamp:");
        stringBuffer.append(this.f54714g);
        stringBuffer.append("\r\nClickTab:");
        stringBuffer.append(this.f54715h);
        return stringBuffer.toString();
    }
}
