package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class FeatureActionReportStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f53518g;

    /* renamed from: h, reason: collision with root package name */
    public long f53519h;

    /* renamed from: i, reason: collision with root package name */
    public long f53520i;

    /* renamed from: j, reason: collision with root package name */
    public long f53521j;

    /* renamed from: n, reason: collision with root package name */
    public long f53525n;

    /* renamed from: d, reason: collision with root package name */
    public String f53515d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53516e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53517f = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53522k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f53523l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f53524m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53526o = "";

    @Override // ql3.a
    public int g() {
        return 25147;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53515d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53516e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53517f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53518g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53519h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53520i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53521j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53522k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53523l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53524m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53525n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53526o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f53515d);
        stringBuffer.append("\r\nSearchId:");
        stringBuffer.append(this.f53516e);
        stringBuffer.append("\r\nRequestId:");
        stringBuffer.append(this.f53517f);
        stringBuffer.append("\r\nSceneType:");
        stringBuffer.append(this.f53518g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53519h);
        stringBuffer.append("\r\nActionId:");
        stringBuffer.append(this.f53520i);
        stringBuffer.append("\r\nClientTimestamp:");
        stringBuffer.append(this.f53521j);
        stringBuffer.append("\r\nFeatureInfo:");
        stringBuffer.append(this.f53522k);
        stringBuffer.append("\r\nItemInfo:");
        stringBuffer.append(this.f53523l);
        stringBuffer.append("\r\nDocInfo:");
        stringBuffer.append(this.f53524m);
        stringBuffer.append("\r\nReqBusinessType:");
        stringBuffer.append(this.f53525n);
        stringBuffer.append("\r\nParentSearchId:");
        stringBuffer.append(this.f53526o);
        return stringBuffer.toString();
    }
}
