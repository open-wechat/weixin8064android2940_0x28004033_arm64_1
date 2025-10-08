package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderBroadcastPageOutStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53721d;

    /* renamed from: e, reason: collision with root package name */
    public String f53722e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53723f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53724g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53725h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53726i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53727j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53728k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53729l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53730m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53731n = "";

    @Override // ql3.a
    public int g() {
        return 22947;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53721d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53722e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53723f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53724g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53725h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53726i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53727j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53728k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53729l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53730m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53731n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("client_time:");
        stringBuffer.append(this.f53721d);
        stringBuffer.append("\r\npag_id:");
        stringBuffer.append(this.f53722e);
        stringBuffer.append("\r\ntab_id:");
        stringBuffer.append(this.f53723f);
        stringBuffer.append("\r\nsub_tab_id:");
        stringBuffer.append(this.f53724g);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53725h);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f53726i);
        stringBuffer.append("\r\nTabContextID:");
        stringBuffer.append(this.f53727j);
        stringBuffer.append("\r\nSubTabContextID:");
        stringBuffer.append(this.f53728k);
        stringBuffer.append("\r\npg_udf_kv:");
        stringBuffer.append(this.f53729l);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f53730m);
        stringBuffer.append("\r\nswitch_extra:");
        stringBuffer.append(this.f53731n);
        return stringBuffer.toString();
    }

    public FinderBroadcastPageOutStruct p(String str) {
        this.f53730m = b("commentscene", str, true);
        return this;
    }

    public FinderBroadcastPageOutStruct q(String str) {
        this.f53726i = b("contextid", str, true);
        return this;
    }

    public FinderBroadcastPageOutStruct r(String str) {
        this.f53722e = b("pag_id", str, true);
        return this;
    }

    public FinderBroadcastPageOutStruct s(String str) {
        this.f53729l = b("pg_udf_kv", str, true);
        return this;
    }
}
