package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderLiveStayTimeLogStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f54540f;

    /* renamed from: h, reason: collision with root package name */
    public long f54542h;

    /* renamed from: i, reason: collision with root package name */
    public long f54543i;

    /* renamed from: d, reason: collision with root package name */
    public String f54538d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54539e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54541g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54544j = "";

    @Override // ql3.a
    public int g() {
        return 32116;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54538d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54539e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54540f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54541g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54542h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54543i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54544j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Contextid:");
        stringBuffer.append(this.f54538d);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f54539e);
        stringBuffer.append("\r\nStayTimeMs:");
        stringBuffer.append(this.f54540f);
        stringBuffer.append("\r\nRedDotTipsID:");
        stringBuffer.append(this.f54541g);
        stringBuffer.append("\r\nEnterTimeMs:");
        stringBuffer.append(this.f54542h);
        stringBuffer.append("\r\nExitTimeMs:");
        stringBuffer.append(this.f54543i);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f54544j);
        return stringBuffer.toString();
    }
}
