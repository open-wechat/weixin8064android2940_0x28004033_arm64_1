package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WACommLibCheckOrUpdatedUsedStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f59001f;

    /* renamed from: g, reason: collision with root package name */
    public long f59002g;

    /* renamed from: h, reason: collision with root package name */
    public long f59003h;

    /* renamed from: i, reason: collision with root package name */
    public long f59004i;

    /* renamed from: j, reason: collision with root package name */
    public long f59005j;

    /* renamed from: k, reason: collision with root package name */
    public long f59006k;

    /* renamed from: m, reason: collision with root package name */
    public long f59008m;

    /* renamed from: n, reason: collision with root package name */
    public long f59009n;

    /* renamed from: o, reason: collision with root package name */
    public long f59010o;

    /* renamed from: d, reason: collision with root package name */
    public String f58999d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59000e = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59007l = "";

    @Override // ql3.a
    public int g() {
        return 36272;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58999d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59000e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59001f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59002g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59003h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59004i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59005j);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f59006k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59007l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59008m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59009n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59010o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f58999d);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f59000e);
        stringBuffer.append("\r\nLaunchReqLibVersion:");
        stringBuffer.append(this.f59001f);
        stringBuffer.append("\r\nLaunchUpdatedLibVersion:");
        stringBuffer.append(this.f59002g);
        stringBuffer.append("\r\nLoadLibReaderTime:");
        stringBuffer.append(this.f59003h);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f59004i);
        stringBuffer.append("\r\nCommLibUpdateTime:");
        stringBuffer.append(this.f59005j);
        stringBuffer.append("\r\nCost:0\r\nSyncLaunch:0\r\nisPreload:0\r\nisPreRender:");
        stringBuffer.append(this.f59006k);
        stringBuffer.append("\r\ninstanceId:");
        stringBuffer.append(this.f59007l);
        stringBuffer.append("\r\nisLoadLibReader:");
        stringBuffer.append(this.f59008m);
        stringBuffer.append("\r\nisUpdateLibReader:");
        stringBuffer.append(this.f59009n);
        stringBuffer.append("\r\nenterScene:");
        stringBuffer.append(this.f59010o);
        return stringBuffer.toString();
    }
}
