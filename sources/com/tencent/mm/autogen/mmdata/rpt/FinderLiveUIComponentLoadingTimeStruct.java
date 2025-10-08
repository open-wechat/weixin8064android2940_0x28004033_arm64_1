package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveUIComponentLoadingTimeStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f54571h;

    /* renamed from: i, reason: collision with root package name */
    public long f54572i;

    /* renamed from: d, reason: collision with root package name */
    public String f54567d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54568e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54569f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54570g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54573j = "";

    @Override // ql3.a
    public int g() {
        return 30286;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54567d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54568e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54569f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54570g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54571h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54572i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54573j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CommentScene:");
        stringBuffer.append(this.f54567d);
        stringBuffer.append("\r\nContextID:");
        stringBuffer.append(this.f54568e);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f54569f);
        stringBuffer.append("\r\nLiveID:");
        stringBuffer.append(this.f54570g);
        stringBuffer.append("\r\nComponentType:");
        stringBuffer.append(this.f54571h);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f54572i);
        stringBuffer.append("\r\nComponentExtra:");
        stringBuffer.append(this.f54573j);
        return stringBuffer.toString();
    }
}
