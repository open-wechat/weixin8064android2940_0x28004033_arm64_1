package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLivePreWarmEndReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f54468f;

    /* renamed from: l, reason: collision with root package name */
    public long f54474l;

    /* renamed from: m, reason: collision with root package name */
    public int f54475m;

    /* renamed from: n, reason: collision with root package name */
    public int f54476n;

    /* renamed from: o, reason: collision with root package name */
    public long f54477o;

    /* renamed from: p, reason: collision with root package name */
    public long f54478p;

    /* renamed from: d, reason: collision with root package name */
    public String f54466d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54467e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54469g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54470h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54471i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54472j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54473k = "";

    @Override // ql3.a
    public int g() {
        return 21249;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54466d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54467e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54468f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54469g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54470h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54471i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54472j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54473k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54474l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54475m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54476n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54477o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54478p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appuin:");
        stringBuffer.append(this.f54466d);
        stringBuffer.append("\r\nappversion:");
        stringBuffer.append(this.f54467e);
        stringBuffer.append("\r\napptype:");
        stringBuffer.append(this.f54468f);
        stringBuffer.append("\r\nnetworktype:");
        stringBuffer.append(this.f54469g);
        stringBuffer.append("\r\nliveid:");
        stringBuffer.append(this.f54470h);
        stringBuffer.append("\r\nfinderid:");
        stringBuffer.append(this.f54471i);
        stringBuffer.append("\r\nshopwindowid:");
        stringBuffer.append(this.f54472j);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f54473k);
        stringBuffer.append("\r\nclickid:");
        stringBuffer.append(this.f54474l);
        stringBuffer.append("\r\nispresend:");
        stringBuffer.append(this.f54475m);
        stringBuffer.append("\r\nispreload:");
        stringBuffer.append(this.f54476n);
        stringBuffer.append("\r\nprewarmstartime:");
        stringBuffer.append(this.f54477o);
        stringBuffer.append("\r\nprewarmendtime:");
        stringBuffer.append(this.f54478p);
        return stringBuffer.toString();
    }
}
