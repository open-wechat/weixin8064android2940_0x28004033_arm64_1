package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityCGISpeedStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f59523g;

    /* renamed from: h, reason: collision with root package name */
    public long f59524h;

    /* renamed from: i, reason: collision with root package name */
    public long f59525i;

    /* renamed from: k, reason: collision with root package name */
    public long f59527k;

    /* renamed from: l, reason: collision with root package name */
    public int f59528l;

    /* renamed from: m, reason: collision with root package name */
    public int f59529m;

    /* renamed from: n, reason: collision with root package name */
    public int f59530n;

    /* renamed from: o, reason: collision with root package name */
    public long f59531o;

    /* renamed from: p, reason: collision with root package name */
    public long f59532p;

    /* renamed from: q, reason: collision with root package name */
    public long f59533q;

    /* renamed from: r, reason: collision with root package name */
    public long f59534r;

    /* renamed from: s, reason: collision with root package name */
    public long f59535s;

    /* renamed from: d, reason: collision with root package name */
    public String f59520d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59521e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59522f = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59526j = "";

    @Override // ql3.a
    public int g() {
        return 19127;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59520d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59521e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59522f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59523g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59524h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59525i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59526j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59527k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59528l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59529m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59530n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59531o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59532p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59533q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59534r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59535s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("instanceId:");
        stringBuffer.append(this.f59520d);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f59521e);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f59522f);
        stringBuffer.append("\r\nstartTimeStamp:");
        stringBuffer.append(this.f59523g);
        stringBuffer.append("\r\nendTimeStamp:");
        stringBuffer.append(this.f59524h);
        stringBuffer.append("\r\ncostTime:");
        stringBuffer.append(this.f59525i);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59526j);
        stringBuffer.append("\r\nresponseSize:");
        stringBuffer.append(this.f59527k);
        stringBuffer.append("\r\nret:");
        stringBuffer.append(this.f59528l);
        stringBuffer.append("\r\nbizRet:");
        stringBuffer.append(this.f59529m);
        stringBuffer.append("\r\ncgiNo:");
        stringBuffer.append(this.f59530n);
        stringBuffer.append("\r\nWeakNetType:");
        stringBuffer.append(this.f59531o);
        stringBuffer.append("\r\nProtocolType:");
        stringBuffer.append(this.f59532p);
        stringBuffer.append("\r\nCommRequestSource_sync_type:");
        stringBuffer.append(this.f59533q);
        stringBuffer.append("\r\nCommRequestSource_launch_flag:");
        stringBuffer.append(this.f59534r);
        stringBuffer.append("\r\nComponentErrorCode:");
        stringBuffer.append(this.f59535s);
        return stringBuffer.toString();
    }
}
