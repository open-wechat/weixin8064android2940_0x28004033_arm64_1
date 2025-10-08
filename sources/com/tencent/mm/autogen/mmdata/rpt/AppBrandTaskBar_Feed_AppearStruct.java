package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class AppBrandTaskBar_Feed_AppearStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52555e;

    /* renamed from: f, reason: collision with root package name */
    public long f52556f;

    /* renamed from: h, reason: collision with root package name */
    public long f52558h;

    /* renamed from: k, reason: collision with root package name */
    public long f52561k;

    /* renamed from: m, reason: collision with root package name */
    public long f52563m;

    /* renamed from: n, reason: collision with root package name */
    public long f52564n;

    /* renamed from: d, reason: collision with root package name */
    public String f52554d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52557g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52559i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f52560j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52562l = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52565o = "";

    @Override // ql3.a
    public int g() {
        return 21930;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52554d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52555e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52556f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52557g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52558h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52559i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52560j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52561k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52562l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52563m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52564n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52565o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session_id:");
        stringBuffer.append(this.f52554d);
        stringBuffer.append("\r\nexp_type:");
        stringBuffer.append(this.f52555e);
        stringBuffer.append("\r\npage_type:");
        stringBuffer.append(this.f52556f);
        stringBuffer.append("\r\nconent_list:");
        stringBuffer.append(this.f52557g);
        stringBuffer.append("\r\ncontent_status:");
        stringBuffer.append(this.f52558h);
        stringBuffer.append("\r\npage:0\r\nicon_appid:");
        stringBuffer.append(this.f52559i);
        stringBuffer.append("\r\nif_dym:0\r\ndym_msg:");
        stringBuffer.append(this.f52560j);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f52561k);
        stringBuffer.append("\r\nAppType:0\r\nextra_data:");
        stringBuffer.append(this.f52562l);
        stringBuffer.append("\r\nappear_start_timestamp:");
        stringBuffer.append(this.f52563m);
        stringBuffer.append("\r\nis_refresh:");
        stringBuffer.append(this.f52564n);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f52565o);
        return stringBuffer.toString();
    }
}
