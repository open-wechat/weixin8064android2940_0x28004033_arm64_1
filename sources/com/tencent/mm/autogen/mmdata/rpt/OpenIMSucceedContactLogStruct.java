package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class OpenIMSucceedContactLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56876d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56877e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f56878f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f56879g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f56880h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f56881i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f56882j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f56883k = 0;

    @Override // ql3.a
    public int g() {
        return 15855;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56876d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56877e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56878f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56879g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56880h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56881i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56882j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56883k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f56876d);
        stringBuffer.append("\r\nuserName:");
        stringBuffer.append(this.f56877e);
        stringBuffer.append("\r\nsucceedStatus:");
        stringBuffer.append(this.f56878f);
        stringBuffer.append("\r\nuserStatus:");
        stringBuffer.append(this.f56879g);
        stringBuffer.append("\r\nshowSucceedMethod:");
        stringBuffer.append(this.f56880h);
        stringBuffer.append("\r\nclickSucceedAction:");
        stringBuffer.append(this.f56881i);
        stringBuffer.append("\r\nwatchMessageRecord:");
        stringBuffer.append(this.f56882j);
        stringBuffer.append("\r\nsendMessageStatus:");
        stringBuffer.append(this.f56883k);
        return stringBuffer.toString();
    }

    public OpenIMSucceedContactLogStruct p(String str) {
        this.f56876d = b("sessionid", str, true);
        return this;
    }

    public OpenIMSucceedContactLogStruct q(String str) {
        this.f56877e = b("userName", str, true);
        return this;
    }
}
