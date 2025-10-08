package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderModifyStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54581d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54582e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f54583f;

    @Override // ql3.a
    public int g() {
        return 33591;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54581d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54582e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54583f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feed_id:");
        stringBuffer.append(this.f54581d);
        stringBuffer.append("\r\nfeed_modify_info:");
        stringBuffer.append(this.f54582e);
        stringBuffer.append("\r\nmodify_ret:");
        stringBuffer.append(this.f54583f);
        return stringBuffer.toString();
    }
}
