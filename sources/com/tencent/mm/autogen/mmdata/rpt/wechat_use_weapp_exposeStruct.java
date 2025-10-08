package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class wechat_use_weapp_exposeStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f60302e;

    /* renamed from: h, reason: collision with root package name */
    public long f60305h;

    /* renamed from: i, reason: collision with root package name */
    public long f60306i;

    /* renamed from: j, reason: collision with root package name */
    public long f60307j;

    /* renamed from: m, reason: collision with root package name */
    public long f60310m;

    /* renamed from: d, reason: collision with root package name */
    public String f60301d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60303f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f60304g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f60308k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f60309l = "";

    @Override // ql3.a
    public int g() {
        return 21777;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60301d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60302e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60303f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60304g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60305h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60306i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60307j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60308k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60309l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60310m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session:");
        stringBuffer.append(this.f60301d);
        stringBuffer.append("\r\nscene_id:");
        stringBuffer.append(this.f60302e);
        stringBuffer.append("\r\nweapp_id:");
        stringBuffer.append(this.f60303f);
        stringBuffer.append("\r\nweapp_name:");
        stringBuffer.append(this.f60304g);
        stringBuffer.append("\r\nweapp_index:");
        stringBuffer.append(this.f60305h);
        stringBuffer.append("\r\nopen_type:");
        stringBuffer.append(this.f60306i);
        stringBuffer.append("\r\nitem_type:");
        stringBuffer.append(this.f60307j);
        stringBuffer.append("\r\ndevice_ID:");
        stringBuffer.append(this.f60308k);
        stringBuffer.append("\r\ndisplay_name:");
        stringBuffer.append(this.f60309l);
        stringBuffer.append("\r\ndevice_type:");
        stringBuffer.append(this.f60310m);
        return stringBuffer.toString();
    }
}
