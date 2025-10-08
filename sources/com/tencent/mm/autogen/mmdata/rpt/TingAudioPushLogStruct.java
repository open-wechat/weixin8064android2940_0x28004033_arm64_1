package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class TingAudioPushLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58380d;

    /* renamed from: e, reason: collision with root package name */
    public String f58381e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58382f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58383g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58384h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f58385i = "";

    @Override // ql3.a
    public int g() {
        return 31046;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58380d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58381e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58382f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58383g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58384h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58385i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f58380d);
        stringBuffer.append("\r\nPushType:");
        stringBuffer.append(this.f58381e);
        stringBuffer.append("\r\nUniqueId:");
        stringBuffer.append(this.f58382f);
        stringBuffer.append("\r\nPushTitle:");
        stringBuffer.append(this.f58383g);
        stringBuffer.append("\r\nPushDesc:");
        stringBuffer.append(this.f58384h);
        stringBuffer.append("\r\nVersion:0\r\nPushConfigTime:");
        stringBuffer.append(this.f58385i);
        return stringBuffer.toString();
    }
}
