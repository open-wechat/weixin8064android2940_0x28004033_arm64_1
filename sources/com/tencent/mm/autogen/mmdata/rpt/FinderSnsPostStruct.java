package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class FinderSnsPostStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54999e;

    /* renamed from: f, reason: collision with root package name */
    public long f55000f;

    /* renamed from: g, reason: collision with root package name */
    public long f55001g;

    /* renamed from: j, reason: collision with root package name */
    public long f55004j;

    /* renamed from: k, reason: collision with root package name */
    public long f55005k;

    /* renamed from: m, reason: collision with root package name */
    public long f55007m;

    /* renamed from: n, reason: collision with root package name */
    public long f55008n;

    /* renamed from: o, reason: collision with root package name */
    public long f55009o;

    /* renamed from: d, reason: collision with root package name */
    public String f54998d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55002h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55003i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55006l = "";

    @Override // ql3.a
    public int g() {
        return 20747;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54998d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54999e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55000f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55001g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55002h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55003i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55004j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55005k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55006l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55007m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55008n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55009o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessinId:");
        stringBuffer.append(this.f54998d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f54999e);
        stringBuffer.append("\r\nOperationTimestamp:");
        stringBuffer.append(this.f55000f);
        stringBuffer.append("\r\nShootEntranceEndType:");
        stringBuffer.append(this.f55001g);
        stringBuffer.append("\r\nSnsFeedId:");
        stringBuffer.append(this.f55002h);
        stringBuffer.append("\r\nFinderFeedId:");
        stringBuffer.append(this.f55003i);
        stringBuffer.append("\r\nHaveFinderUsername:");
        stringBuffer.append(this.f55004j);
        stringBuffer.append("\r\nHavePostFinderVideo:");
        stringBuffer.append(this.f55005k);
        stringBuffer.append("\r\nWording:");
        stringBuffer.append(this.f55006l);
        stringBuffer.append("\r\nEntraceExposeMaxTimes:");
        stringBuffer.append(this.f55007m);
        stringBuffer.append("\r\nEntractExposeTimes:");
        stringBuffer.append(this.f55008n);
        stringBuffer.append("\r\nExposeType:");
        stringBuffer.append(this.f55009o);
        return stringBuffer.toString();
    }
}
