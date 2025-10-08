package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ContactsAuthorityManageOperateLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53023d;

    /* renamed from: e, reason: collision with root package name */
    public long f53024e;

    /* renamed from: f, reason: collision with root package name */
    public long f53025f;

    /* renamed from: g, reason: collision with root package name */
    public long f53026g;

    /* renamed from: h, reason: collision with root package name */
    public long f53027h;

    /* renamed from: i, reason: collision with root package name */
    public long f53028i;

    /* renamed from: j, reason: collision with root package name */
    public long f53029j;

    /* renamed from: k, reason: collision with root package name */
    public long f53030k;

    @Override // ql3.a
    public int g() {
        return 22666;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53023d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53024e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53025f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53026g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53027h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53028i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53029j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53030k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f53023d);
        stringBuffer.append("\r\nbiz_type:");
        stringBuffer.append(this.f53024e);
        stringBuffer.append("\r\nauth_type:");
        stringBuffer.append(this.f53025f);
        stringBuffer.append("\r\nselection_type:");
        stringBuffer.append(this.f53026g);
        stringBuffer.append("\r\nselection_count:");
        stringBuffer.append(this.f53027h);
        stringBuffer.append("\r\nselection_fri_count:");
        stringBuffer.append(this.f53028i);
        stringBuffer.append("\r\norigin_list_fri_count:");
        stringBuffer.append(this.f53029j);
        stringBuffer.append("\r\nsubmit_fri_count:");
        stringBuffer.append(this.f53030k);
        return stringBuffer.toString();
    }
}
