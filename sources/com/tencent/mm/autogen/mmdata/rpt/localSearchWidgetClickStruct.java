package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class localSearchWidgetClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60218d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f60219e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f60220f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f60221g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f60222h = "";

    @Override // ql3.a
    public int g() {
        return 16033;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f60218d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60219e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60220f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60221g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60222h);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:0\r\nsearchid:");
        stringBuffer.append(this.f60218d);
        stringBuffer.append("\r\nbusinesstype:0\r\ndocid:");
        stringBuffer.append(this.f60219e);
        stringBuffer.append("\r\ntimestampInMs:0\r\nexpand2:");
        stringBuffer.append(this.f60220f);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f60221g);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f60222h);
        stringBuffer.append("\r\nresultsubtype:0");
        return stringBuffer.toString();
    }
}
