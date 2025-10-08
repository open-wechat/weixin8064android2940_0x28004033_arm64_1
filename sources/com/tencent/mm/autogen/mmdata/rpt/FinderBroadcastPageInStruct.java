package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderBroadcastPageInStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53709d;

    /* renamed from: e, reason: collision with root package name */
    public String f53710e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53711f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53712g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53713h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53714i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53715j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53716k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53717l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53718m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53719n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53720o = "";

    @Override // ql3.a
    public int g() {
        return 22946;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53709d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53710e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53711f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53712g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53713h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53714i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53715j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53716k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53717l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53718m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53719n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53720o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("client_time:");
        stringBuffer.append(this.f53709d);
        stringBuffer.append("\r\npag_id:");
        stringBuffer.append(this.f53710e);
        stringBuffer.append("\r\ntab_id:");
        stringBuffer.append(this.f53711f);
        stringBuffer.append("\r\nsub_tab_id:");
        stringBuffer.append(this.f53712g);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53713h);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f53714i);
        stringBuffer.append("\r\nTabContextID:");
        stringBuffer.append(this.f53715j);
        stringBuffer.append("\r\nSubTabContextID:");
        stringBuffer.append(this.f53716k);
        stringBuffer.append("\r\npg_udf_kv:");
        stringBuffer.append(this.f53717l);
        stringBuffer.append("\r\nref_page_id:");
        stringBuffer.append(this.f53718m);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f53719n);
        stringBuffer.append("\r\nswitch_extra:");
        stringBuffer.append(this.f53720o);
        return stringBuffer.toString();
    }

    public FinderBroadcastPageInStruct p(String str) {
        this.f53719n = b("commentscene", str, true);
        return this;
    }

    public FinderBroadcastPageInStruct q(String str) {
        this.f53714i = b("contextid", str, true);
        return this;
    }

    public FinderBroadcastPageInStruct r(String str) {
        this.f53710e = b("pag_id", str, true);
        return this;
    }

    public FinderBroadcastPageInStruct s(String str) {
        this.f53717l = b("pg_udf_kv", str, true);
        return this;
    }
}
