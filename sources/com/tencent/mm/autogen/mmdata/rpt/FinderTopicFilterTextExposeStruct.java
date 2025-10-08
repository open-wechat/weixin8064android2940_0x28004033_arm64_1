package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderTopicFilterTextExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55087d;

    /* renamed from: e, reason: collision with root package name */
    public String f55088e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55089f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55090g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55091h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55092i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f55093j;

    /* renamed from: k, reason: collision with root package name */
    public long f55094k;

    /* renamed from: l, reason: collision with root package name */
    public long f55095l;

    /* renamed from: m, reason: collision with root package name */
    public long f55096m;

    @Override // ql3.a
    public int g() {
        return 19996;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55087d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55088e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55089f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55090g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55091h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55092i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55093j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55094k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55095l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55096m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f55087d);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f55088e);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f55089f);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f55090g);
        stringBuffer.append("\r\nPoiText:");
        stringBuffer.append(this.f55091h);
        stringBuffer.append("\r\nFilterTextItems:");
        stringBuffer.append(this.f55092i);
        stringBuffer.append("\r\nIsUnflodtab:");
        stringBuffer.append(this.f55093j);
        stringBuffer.append("\r\nIsUnflodopen:");
        stringBuffer.append(this.f55094k);
        stringBuffer.append("\r\nFliterPageType:");
        stringBuffer.append(this.f55095l);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f55096m);
        return stringBuffer.toString();
    }
}
