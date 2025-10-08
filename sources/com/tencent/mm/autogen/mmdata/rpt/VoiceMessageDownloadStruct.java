package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class VoiceMessageDownloadStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58768d;

    /* renamed from: f, reason: collision with root package name */
    public int f58770f;

    /* renamed from: g, reason: collision with root package name */
    public int f58771g;

    /* renamed from: h, reason: collision with root package name */
    public int f58772h;

    /* renamed from: i, reason: collision with root package name */
    public int f58773i;

    /* renamed from: e, reason: collision with root package name */
    public String f58769e = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58774j = "";

    @Override // ql3.a
    public int g() {
        return 26956;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58768d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58769e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58770f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58771g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58772h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58773i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58774j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("eventType:");
        stringBuffer.append(this.f58768d);
        stringBuffer.append("\r\nfileName:");
        stringBuffer.append(this.f58769e);
        stringBuffer.append("\r\nopType:");
        stringBuffer.append(this.f58770f);
        stringBuffer.append("\r\nerrorCode:");
        stringBuffer.append(this.f58771g);
        stringBuffer.append("\r\nspendTime:");
        stringBuffer.append(this.f58772h);
        stringBuffer.append("\r\nchatType:");
        stringBuffer.append(this.f58773i);
        stringBuffer.append("\r\nerrMsg:");
        stringBuffer.append(this.f58774j);
        return stringBuffer.toString();
    }
}
