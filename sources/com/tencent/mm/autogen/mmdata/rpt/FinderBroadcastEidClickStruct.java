package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderBroadcastEidClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53678d;

    /* renamed from: e, reason: collision with root package name */
    public String f53679e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53680f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53681g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53682h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53683i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53684j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53685k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53686l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53687m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53688n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53689o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f53690p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f53691q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f53692r = "";

    public FinderBroadcastEidClickStruct A(String str) {
        this.f53686l = b("TabContextID", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct B(String str) {
        this.f53681g = b("tab_id", str, true);
        return this;
    }

    @Override // ql3.a
    public int g() {
        return 23059;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53678d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53679e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53680f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53681g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53682h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53683i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53684j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53685k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53686l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53687m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53688n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53689o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53690p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53691q);
        stringBuffer.append(",");
        stringBuffer.append(this.f53692r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("client_time:");
        stringBuffer.append(this.f53678d);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f53679e);
        stringBuffer.append("\r\nchnl_extra:");
        stringBuffer.append(this.f53680f);
        stringBuffer.append("\r\ntab_id:");
        stringBuffer.append(this.f53681g);
        stringBuffer.append("\r\nsub_tab_id:");
        stringBuffer.append(this.f53682h);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53683i);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f53684j);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f53685k);
        stringBuffer.append("\r\nTabContextID:");
        stringBuffer.append(this.f53686l);
        stringBuffer.append("\r\nSubTabContextID:");
        stringBuffer.append(this.f53687m);
        stringBuffer.append("\r\npg_udf_kv:");
        stringBuffer.append(this.f53688n);
        stringBuffer.append("\r\neid:");
        stringBuffer.append(this.f53689o);
        stringBuffer.append("\r\neld_udf_kv:");
        stringBuffer.append(this.f53690p);
        stringBuffer.append("\r\nswitch_extra:");
        stringBuffer.append(this.f53691q);
        stringBuffer.append("\r\nsession_buffer:");
        stringBuffer.append(this.f53692r);
        return stringBuffer.toString();
    }

    public FinderBroadcastEidClickStruct p(String str) {
        this.f53680f = b("chnl_extra", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct q(String str) {
        this.f53685k = b("commentscene", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct r(String str) {
        this.f53684j = b("contextid", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct s(String str) {
        this.f53689o = b("eid", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct t(String str) {
        this.f53690p = b("eld_udf_kv", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct u(String str) {
        this.f53679e = b("finderusername", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct v(String str) {
        this.f53688n = b("pg_udf_kv", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct w(String str) {
        this.f53683i = b("sessionid", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct x(String str) {
        this.f53687m = b("SubTabContextID", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct y(String str) {
        this.f53682h = b("sub_tab_id", str, true);
        return this;
    }

    public FinderBroadcastEidClickStruct z(String str) {
        this.f53691q = b("switch_extra", str, true);
        return this;
    }
}
