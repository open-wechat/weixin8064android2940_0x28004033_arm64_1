package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderBacktoTopStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53672d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53673e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53674f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f53675g;

    /* renamed from: h, reason: collision with root package name */
    public long f53676h;

    /* renamed from: i, reason: collision with root package name */
    public long f53677i;

    @Override // ql3.a
    public int g() {
        return 19995;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53672d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53673e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53674f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53675g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53676h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53677i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Sessionid:");
        stringBuffer.append(this.f53672d);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f53673e);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f53674f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53675g);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f53676h);
        stringBuffer.append("\r\nHasWording:");
        stringBuffer.append(this.f53677i);
        return stringBuffer.toString();
    }
}
