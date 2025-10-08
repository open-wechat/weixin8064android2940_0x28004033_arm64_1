package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class import_old_account_contactsStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f60210d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f60211e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60212f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f60213g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f60214h;

    @Override // ql3.a
    public int g() {
        return 19376;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60210d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60211e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60212f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60213g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60214h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f60210d);
        stringBuffer.append("\r\noldaccountusername:");
        stringBuffer.append(this.f60211e);
        stringBuffer.append("\r\nnewaccountusername:");
        stringBuffer.append(this.f60212f);
        stringBuffer.append("\r\nfriendusername:");
        stringBuffer.append(this.f60213g);
        stringBuffer.append("\r\nerrortype:");
        stringBuffer.append(this.f60214h);
        return stringBuffer.toString();
    }
}
