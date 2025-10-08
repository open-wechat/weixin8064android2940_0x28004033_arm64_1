package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class ModifyAliasLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56334d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56335e;

    /* renamed from: f, reason: collision with root package name */
    public long f56336f;

    /* renamed from: g, reason: collision with root package name */
    public long f56337g;

    @Override // ql3.a
    public int g() {
        return 19818;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56334d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56335e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56336f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56337g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f56334d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f56335e);
        stringBuffer.append("\r\nerrortype:");
        stringBuffer.append(this.f56336f);
        stringBuffer.append("\r\npageid:");
        stringBuffer.append(this.f56337g);
        return stringBuffer.toString();
    }

    public ModifyAliasLogStruct p(String str) {
        this.f56334d = b("sessionid", str, true);
        return this;
    }
}
