package com.tencent.mm.autogen.mmdata.rpt;

import fl.v;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityFinishLoadingStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public v f59559g;

    /* renamed from: m, reason: collision with root package name */
    public long f59565m;

    /* renamed from: n, reason: collision with root package name */
    public long f59566n;

    /* renamed from: o, reason: collision with root package name */
    public long f59567o;

    /* renamed from: p, reason: collision with root package name */
    public long f59568p;

    /* renamed from: q, reason: collision with root package name */
    public long f59569q;

    /* renamed from: d, reason: collision with root package name */
    public String f59556d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59557e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59558f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59560h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59561i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59562j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59563k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f59564l = "";

    @Override // ql3.a
    public int g() {
        return 19266;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59556d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59557e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59558f);
        stringBuffer.append(",");
        v vVar = this.f59559g;
        stringBuffer.append(vVar != null ? vVar.f230963d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59560h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59561i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59562j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59563k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59564l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59565m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59566n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59567o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59568p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59569q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59556d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59557e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59558f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59559g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59560h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59561i);
        stringBuffer.append("\r\nScene:0\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59562j);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59563k);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59564l);
        stringBuffer.append("\r\nisDownloadCode:");
        stringBuffer.append(this.f59565m);
        stringBuffer.append("\r\nisPatch:");
        stringBuffer.append(this.f59566n);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59567o);
        stringBuffer.append("\r\ninitProcess:");
        stringBuffer.append(this.f59568p);
        stringBuffer.append("\r\nLoadingInEndT:");
        stringBuffer.append(this.f59569q);
        return stringBuffer.toString();
    }
}
