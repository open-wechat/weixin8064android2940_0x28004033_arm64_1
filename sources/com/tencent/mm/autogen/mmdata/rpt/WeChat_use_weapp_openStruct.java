package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class WeChat_use_weapp_openStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f59991e;

    /* renamed from: f, reason: collision with root package name */
    public long f59992f;

    /* renamed from: g, reason: collision with root package name */
    public long f59993g;

    /* renamed from: h, reason: collision with root package name */
    public long f59994h;

    /* renamed from: k, reason: collision with root package name */
    public long f59997k;

    /* renamed from: d, reason: collision with root package name */
    public String f59990d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59995i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59996j = "";

    @Override // ql3.a
    public int g() {
        return 21775;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59990d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59991e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59992f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59993g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59994h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59995i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59996j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59997k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session:");
        stringBuffer.append(this.f59990d);
        stringBuffer.append("\r\naction_type:");
        stringBuffer.append(this.f59991e);
        stringBuffer.append("\r\nscene_type:");
        stringBuffer.append(this.f59992f);
        stringBuffer.append("\r\nweapp_sum:");
        stringBuffer.append(this.f59993g);
        stringBuffer.append("\r\nweapp_index:");
        stringBuffer.append(this.f59994h);
        stringBuffer.append("\r\nweapp_id:");
        stringBuffer.append(this.f59995i);
        stringBuffer.append("\r\nweapp_name:");
        stringBuffer.append(this.f59996j);
        stringBuffer.append("\r\nopen_type:");
        stringBuffer.append(this.f59997k);
        return stringBuffer.toString();
    }

    public WeChat_use_weapp_openStruct p(String str) {
        this.f59990d = b("session", str, true);
        return this;
    }
}
