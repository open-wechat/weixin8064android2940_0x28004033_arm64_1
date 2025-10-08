package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderPageExposeStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public int f54628g;

    /* renamed from: m, reason: collision with root package name */
    public long f54634m;

    /* renamed from: d, reason: collision with root package name */
    public String f54625d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54626e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54627f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54629h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54630i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54631j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54632k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54633l = "";

    /* renamed from: n, reason: collision with root package name */
    public String f54635n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54636o = "";

    @Override // ql3.a
    public int g() {
        return 21874;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54625d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54626e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54627f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54628g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54629h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54630i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54631j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54632k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54633l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54634m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54635n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54636o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f54625d);
        stringBuffer.append("\r\nfindercontextid:");
        stringBuffer.append(this.f54626e);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f54627f);
        stringBuffer.append("\r\nevent_code:");
        stringBuffer.append(this.f54628g);
        stringBuffer.append("\r\nevent_time:");
        stringBuffer.append(this.f54629h);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f54630i);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f54631j);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f54632k);
        stringBuffer.append("\r\nref_commentscene:");
        stringBuffer.append(this.f54633l);
        stringBuffer.append("\r\nstayTime:");
        stringBuffer.append(this.f54634m);
        stringBuffer.append("\r\njump_id:");
        stringBuffer.append(this.f54635n);
        stringBuffer.append("\r\nextrainfo:");
        stringBuffer.append(this.f54636o);
        return stringBuffer.toString();
    }

    public FinderPageExposeStruct p(String str) {
        this.f54632k = b("clicktabcontextid", str, true);
        return this;
    }

    public FinderPageExposeStruct q(String str) {
        this.f54627f = b("commentscene", str, true);
        return this;
    }

    public FinderPageExposeStruct r(String str) {
        this.f54629h = b("event_time", str, true);
        return this;
    }

    public FinderPageExposeStruct s(String str) {
        this.f54626e = b("findercontextid", str, true);
        return this;
    }

    public FinderPageExposeStruct t(String str) {
        this.f54630i = b("finderusername", str, true);
        return this;
    }

    public FinderPageExposeStruct u(String str) {
        this.f54635n = b("jump_id", str, true);
        return this;
    }

    public FinderPageExposeStruct v(String str) {
        this.f54633l = b("ref_commentscene", str, true);
        return this;
    }

    public FinderPageExposeStruct w(String str) {
        this.f54625d = b("sessionid", str, true);
        return this;
    }

    public FinderPageExposeStruct x(String str) {
        this.f54631j = b("udf_kv", str, true);
        return this;
    }
}
