package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class AppBrandFileCleanReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52471d;

    /* renamed from: e, reason: collision with root package name */
    public String f52472e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f52473f;

    /* renamed from: g, reason: collision with root package name */
    public long f52474g;

    /* renamed from: h, reason: collision with root package name */
    public long f52475h;

    /* renamed from: i, reason: collision with root package name */
    public long f52476i;

    /* renamed from: j, reason: collision with root package name */
    public long f52477j;

    /* renamed from: k, reason: collision with root package name */
    public long f52478k;

    /* renamed from: l, reason: collision with root package name */
    public long f52479l;

    /* renamed from: m, reason: collision with root package name */
    public long f52480m;

    /* renamed from: n, reason: collision with root package name */
    public long f52481n;

    /* renamed from: o, reason: collision with root package name */
    public long f52482o;

    /* renamed from: p, reason: collision with root package name */
    public long f52483p;

    @Override // ql3.a
    public int g() {
        return 30759;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52471d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52472e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52473f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52474g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52475h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52476i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52477j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52478k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52479l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52480m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52481n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52482o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52483p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Event:");
        stringBuffer.append(this.f52471d);
        stringBuffer.append("\r\nResidueAppIds:");
        stringBuffer.append(this.f52472e);
        stringBuffer.append("\r\nCommLibSpaceSize:");
        stringBuffer.append(this.f52473f);
        stringBuffer.append("\r\nOccupiedSpaceSize:");
        stringBuffer.append(this.f52474g);
        stringBuffer.append("\r\nTotalSpaceSize:");
        stringBuffer.append(this.f52475h);
        stringBuffer.append("\r\nUnder5DaysSpace:");
        stringBuffer.append(this.f52476i);
        stringBuffer.append("\r\nUnder10DaysSpace:");
        stringBuffer.append(this.f52477j);
        stringBuffer.append("\r\nUnder15DaysSpace:");
        stringBuffer.append(this.f52478k);
        stringBuffer.append("\r\nUnder20DaysSpace:");
        stringBuffer.append(this.f52479l);
        stringBuffer.append("\r\nUnder25DaysSpace:");
        stringBuffer.append(this.f52480m);
        stringBuffer.append("\r\nUnder30DaysSpace:");
        stringBuffer.append(this.f52481n);
        stringBuffer.append("\r\nAbove30DaysSpace:");
        stringBuffer.append(this.f52482o);
        stringBuffer.append("\r\nUnknownDaySpace:");
        stringBuffer.append(this.f52483p);
        return stringBuffer.toString();
    }
}
