package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderBroadcastEidExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53693d;

    /* renamed from: e, reason: collision with root package name */
    public String f53694e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53695f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53696g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53697h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53698i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53699j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53700k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53701l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53702m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53703n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53704o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f53705p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f53706q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f53707r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f53708s = "";

    public FinderBroadcastEidExposeStruct A(String str) {
        this.f53696g = b("tab_id", str, true);
        return this;
    }

    @Override // ql3.a
    public int g() {
        return 23057;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53693d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53694e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53695f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53696g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53697h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53698i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53699j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53700k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53701l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53702m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53703n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53704o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53705p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53706q);
        stringBuffer.append(",");
        stringBuffer.append(this.f53707r);
        stringBuffer.append(",");
        stringBuffer.append(this.f53708s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("client_time:");
        stringBuffer.append(this.f53693d);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f53694e);
        stringBuffer.append("\r\nchnl_extra:");
        stringBuffer.append(this.f53695f);
        stringBuffer.append("\r\ntab_id:");
        stringBuffer.append(this.f53696g);
        stringBuffer.append("\r\nsub_tab_id:");
        stringBuffer.append(this.f53697h);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53698i);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f53699j);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f53700k);
        stringBuffer.append("\r\nTabContextID:");
        stringBuffer.append(this.f53701l);
        stringBuffer.append("\r\nSubTabContextID:");
        stringBuffer.append(this.f53702m);
        stringBuffer.append("\r\npg_udf_kv:");
        stringBuffer.append(this.f53703n);
        stringBuffer.append("\r\nref_commentscene:");
        stringBuffer.append(this.f53704o);
        stringBuffer.append("\r\neid:");
        stringBuffer.append(this.f53705p);
        stringBuffer.append("\r\neld_udf_kv:");
        stringBuffer.append(this.f53706q);
        stringBuffer.append("\r\nswitch_extra:");
        stringBuffer.append(this.f53707r);
        stringBuffer.append("\r\nsession_buffer:");
        stringBuffer.append(this.f53708s);
        return stringBuffer.toString();
    }

    public FinderBroadcastEidExposeStruct p(String str) {
        this.f53695f = b("chnl_extra", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct q(String str) {
        this.f53700k = b("commentscene", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct r(String str) {
        this.f53699j = b("contextid", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct s(String str) {
        this.f53705p = b("eid", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct t(String str) {
        this.f53706q = b("eld_udf_kv", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct u(String str) {
        this.f53694e = b("finderusername", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct v(String str) {
        this.f53703n = b("pg_udf_kv", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct w(String str) {
        this.f53698i = b("sessionid", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct x(String str) {
        this.f53702m = b("SubTabContextID", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct y(String str) {
        this.f53697h = b("sub_tab_id", str, true);
        return this;
    }

    public FinderBroadcastEidExposeStruct z(String str) {
        this.f53707r = b("switch_extra", str, true);
        return this;
    }
}
