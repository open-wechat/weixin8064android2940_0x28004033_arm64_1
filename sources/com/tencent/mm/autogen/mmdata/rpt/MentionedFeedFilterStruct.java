package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MentionedFeedFilterStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f56279f;

    /* renamed from: d, reason: collision with root package name */
    public String f56277d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56278e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56280g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56281h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56282i = "";

    @Override // ql3.a
    public int g() {
        return 22657;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56277d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56278e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56279f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56280g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56281h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56282i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f56277d);
        stringBuffer.append("\r\nfindercontextid:");
        stringBuffer.append(this.f56278e);
        stringBuffer.append("\r\nevent_code:");
        stringBuffer.append(this.f56279f);
        stringBuffer.append("\r\nevent_time:");
        stringBuffer.append(this.f56280g);
        stringBuffer.append("\r\neid:");
        stringBuffer.append(this.f56281h);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f56282i);
        return stringBuffer.toString();
    }
}
