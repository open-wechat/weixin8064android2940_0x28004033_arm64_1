package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MMEcRedDotReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55945e;

    /* renamed from: h, reason: collision with root package name */
    public long f55948h;

    /* renamed from: i, reason: collision with root package name */
    public long f55949i;

    /* renamed from: k, reason: collision with root package name */
    public long f55951k;

    /* renamed from: l, reason: collision with root package name */
    public long f55952l;

    /* renamed from: m, reason: collision with root package name */
    public long f55953m;

    /* renamed from: o, reason: collision with root package name */
    public long f55955o;

    /* renamed from: d, reason: collision with root package name */
    public String f55944d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55946f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55947g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55950j = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55954n = "";

    /* renamed from: p, reason: collision with root package name */
    public String f55956p = "";

    @Override // ql3.a
    public int g() {
        return 31473;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55944d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55945e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55946f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55947g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55948h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55949i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55950j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55951k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55952l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55953m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55954n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55955o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55956p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RedDotTipsUuid:");
        stringBuffer.append(this.f55944d);
        stringBuffer.append("\r\nRedDotCtrlType:");
        stringBuffer.append(this.f55945e);
        stringBuffer.append("\r\nRedDotShowInfoPath:");
        stringBuffer.append(this.f55946f);
        stringBuffer.append("\r\nRedDotShowInfoParentPath:");
        stringBuffer.append(this.f55947g);
        stringBuffer.append("\r\nRedDotShowInfoType:");
        stringBuffer.append(this.f55948h);
        stringBuffer.append("\r\nRedDotShowInfoCountNum:");
        stringBuffer.append(this.f55949i);
        stringBuffer.append("\r\nRedDotShowInfoTitle:");
        stringBuffer.append(this.f55950j);
        stringBuffer.append("\r\nRedDotAction:");
        stringBuffer.append(this.f55951k);
        stringBuffer.append("\r\nRedDotActioTimestamp:");
        stringBuffer.append(this.f55952l);
        stringBuffer.append("\r\nRecRedDoTimeStamp:");
        stringBuffer.append(this.f55953m);
        stringBuffer.append("\r\nRedDotShowInfoIconUrl:");
        stringBuffer.append(this.f55954n);
        stringBuffer.append("\r\nInnverVersion:");
        stringBuffer.append(this.f55955o);
        stringBuffer.append("\r\nReportExtInfo:");
        stringBuffer.append(this.f55956p);
        return stringBuffer.toString();
    }
}
