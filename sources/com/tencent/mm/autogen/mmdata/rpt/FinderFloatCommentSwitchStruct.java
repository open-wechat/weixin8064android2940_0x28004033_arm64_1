package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderFloatCommentSwitchStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54015d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54016e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f54017f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f54018g = "";

    @Override // ql3.a
    public int g() {
        return 20353;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54015d);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f54016e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54017f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54018g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feedid:");
        stringBuffer.append(this.f54015d);
        stringBuffer.append("\r\nmediaType:0\r\ncommentscene:0\r\naction:0\r\nSessionid:");
        stringBuffer.append(this.f54016e);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f54017f);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f54018g);
        return stringBuffer.toString();
    }
}
