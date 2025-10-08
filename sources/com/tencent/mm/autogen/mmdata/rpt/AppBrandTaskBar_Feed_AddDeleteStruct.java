package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class AppBrandTaskBar_Feed_AddDeleteStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f52545f;

    /* renamed from: g, reason: collision with root package name */
    public long f52546g;

    /* renamed from: i, reason: collision with root package name */
    public long f52548i;

    /* renamed from: j, reason: collision with root package name */
    public long f52549j;

    /* renamed from: k, reason: collision with root package name */
    public long f52550k;

    /* renamed from: l, reason: collision with root package name */
    public long f52551l;

    /* renamed from: d, reason: collision with root package name */
    public String f52543d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52544e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52547h = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f52552m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52553n = "";

    @Override // ql3.a
    public int g() {
        return 21926;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52543d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52544e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52545f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52546g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52547h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52548i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52549j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52550k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52551l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52552m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52553n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session_id:");
        stringBuffer.append(this.f52543d);
        stringBuffer.append("\r\naction_type:");
        stringBuffer.append(this.f52544e);
        stringBuffer.append("\r\naction_channel:");
        stringBuffer.append(this.f52545f);
        stringBuffer.append("\r\ncontent_type:");
        stringBuffer.append(this.f52546g);
        stringBuffer.append("\r\ncontent_id:");
        stringBuffer.append(this.f52547h);
        stringBuffer.append("\r\nlive_duration:");
        stringBuffer.append(this.f52548i);
        stringBuffer.append("\r\npage:");
        stringBuffer.append(this.f52549j);
        stringBuffer.append("\r\nindex_from:");
        stringBuffer.append(this.f52550k);
        stringBuffer.append("\r\nindex_to:");
        stringBuffer.append(this.f52551l);
        stringBuffer.append("\r\ndym_msg:");
        stringBuffer.append(this.f52552m);
        stringBuffer.append("\r\napp_username:");
        stringBuffer.append(this.f52553n);
        return stringBuffer.toString();
    }
}
