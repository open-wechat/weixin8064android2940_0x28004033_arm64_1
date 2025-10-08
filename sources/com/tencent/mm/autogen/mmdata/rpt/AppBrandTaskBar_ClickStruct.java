package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class AppBrandTaskBar_ClickStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52527e;

    /* renamed from: f, reason: collision with root package name */
    public long f52528f;

    /* renamed from: h, reason: collision with root package name */
    public long f52530h;

    /* renamed from: l, reason: collision with root package name */
    public long f52534l;

    /* renamed from: m, reason: collision with root package name */
    public long f52535m;

    /* renamed from: d, reason: collision with root package name */
    public String f52526d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52529g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52531i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f52532j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52533k = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52536n = "";

    @Override // ql3.a
    public int g() {
        return 21931;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52526d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52527e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52528f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52529g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52530h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52531i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52532j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52533k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52534l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52535m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52536n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session_id:");
        stringBuffer.append(this.f52526d);
        stringBuffer.append("\r\npage_type:");
        stringBuffer.append(this.f52527e);
        stringBuffer.append("\r\npage_feed_index:");
        stringBuffer.append(this.f52528f);
        stringBuffer.append("\r\ncontent_id:");
        stringBuffer.append(this.f52529g);
        stringBuffer.append("\r\npage:");
        stringBuffer.append(this.f52530h);
        stringBuffer.append("\r\nicon_appid:");
        stringBuffer.append(this.f52531i);
        stringBuffer.append("\r\nif_dym:0\r\ndym_msg:");
        stringBuffer.append(this.f52532j);
        stringBuffer.append("\r\nAppType:0\r\nextra_data:");
        stringBuffer.append(this.f52533k);
        stringBuffer.append("\r\nclick_timestamp:");
        stringBuffer.append(this.f52534l);
        stringBuffer.append("\r\nis_refresh:");
        stringBuffer.append(this.f52535m);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f52536n);
        return stringBuffer.toString();
    }
}
