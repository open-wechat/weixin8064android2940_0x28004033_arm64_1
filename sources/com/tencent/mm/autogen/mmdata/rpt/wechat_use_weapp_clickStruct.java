package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class wechat_use_weapp_clickStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f60292e;

    /* renamed from: f, reason: collision with root package name */
    public long f60293f;

    /* renamed from: i, reason: collision with root package name */
    public long f60296i;

    /* renamed from: j, reason: collision with root package name */
    public long f60297j;

    /* renamed from: m, reason: collision with root package name */
    public long f60300m;

    /* renamed from: d, reason: collision with root package name */
    public String f60291d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f60294g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60295h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f60298k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f60299l = "";

    @Override // ql3.a
    public int g() {
        return 21776;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60291d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60292e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60293f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60294g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60295h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60296i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60297j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60298k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60299l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60300m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session:");
        stringBuffer.append(this.f60291d);
        stringBuffer.append("\r\nweapp_sum:");
        stringBuffer.append(this.f60292e);
        stringBuffer.append("\r\nweapp_index:");
        stringBuffer.append(this.f60293f);
        stringBuffer.append("\r\nweapp_ID:");
        stringBuffer.append(this.f60294g);
        stringBuffer.append("\r\nweapp_name:");
        stringBuffer.append(this.f60295h);
        stringBuffer.append("\r\nopen_type:");
        stringBuffer.append(this.f60296i);
        stringBuffer.append("\r\nitem_type:");
        stringBuffer.append(this.f60297j);
        stringBuffer.append("\r\ndevice_ID:");
        stringBuffer.append(this.f60298k);
        stringBuffer.append("\r\ndisplay_name:");
        stringBuffer.append(this.f60299l);
        stringBuffer.append("\r\ndevice_type:");
        stringBuffer.append(this.f60300m);
        return stringBuffer.toString();
    }
}
