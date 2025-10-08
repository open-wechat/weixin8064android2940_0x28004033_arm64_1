package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class ActivityBrowseClickStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f52360g;

    /* renamed from: h, reason: collision with root package name */
    public long f52361h;

    /* renamed from: j, reason: collision with root package name */
    public long f52363j;

    /* renamed from: d, reason: collision with root package name */
    public String f52357d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52358e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f52359f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52362i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52364k = "";

    @Override // ql3.a
    public int g() {
        return 21851;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52357d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52358e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52359f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52360g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52361h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52362i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52363j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52364k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f52357d);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f52358e);
        stringBuffer.append("\r\nFinderContexId:");
        stringBuffer.append(this.f52359f);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f52360g);
        stringBuffer.append("\r\nEventCode:");
        stringBuffer.append(this.f52361h);
        stringBuffer.append("\r\nEventTime:");
        stringBuffer.append(this.f52362i);
        stringBuffer.append("\r\nEventTarget:");
        stringBuffer.append(this.f52363j);
        stringBuffer.append("\r\nActivityId:");
        stringBuffer.append(this.f52364k);
        return stringBuffer.toString();
    }
}
