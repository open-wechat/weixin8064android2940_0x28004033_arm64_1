package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderShowInWXProfileStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public int f54990g;

    /* renamed from: d, reason: collision with root package name */
    public String f54987d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54988e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54989f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54991h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54992i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54993j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54994k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54995l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54996m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f54997n = "";

    @Override // ql3.a
    public int g() {
        return 21875;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54987d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54988e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54989f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54990g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54991h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54992i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54993j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54994k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54995l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54996m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54997n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f54987d);
        stringBuffer.append("\r\nfindercontextid:");
        stringBuffer.append(this.f54988e);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f54989f);
        stringBuffer.append("\r\nevent_code:");
        stringBuffer.append(this.f54990g);
        stringBuffer.append("\r\nevent_time:");
        stringBuffer.append(this.f54991h);
        stringBuffer.append("\r\neid:");
        stringBuffer.append(this.f54992i);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f54993j);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f54994k);
        stringBuffer.append("\r\nref_commentscene:");
        stringBuffer.append(this.f54995l);
        stringBuffer.append("\r\njump_id:");
        stringBuffer.append(this.f54996m);
        stringBuffer.append("\r\nsession_buffer:");
        stringBuffer.append(this.f54997n);
        return stringBuffer.toString();
    }

    public FinderShowInWXProfileStruct p(String str) {
        this.f54989f = b("commentscene", str, true);
        return this;
    }

    public FinderShowInWXProfileStruct q(String str) {
        this.f54992i = b("eid", str, true);
        return this;
    }

    public FinderShowInWXProfileStruct r(String str) {
        this.f54991h = b("event_time", str, true);
        return this;
    }

    public FinderShowInWXProfileStruct s(String str) {
        this.f54987d = b("sessionid", str, true);
        return this;
    }

    public FinderShowInWXProfileStruct t(String str) {
        this.f54993j = b("udf_kv", str, true);
        return this;
    }
}
