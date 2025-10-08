package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderCreateButtonClickStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53848e;

    /* renamed from: f, reason: collision with root package name */
    public long f53849f;

    /* renamed from: h, reason: collision with root package name */
    public long f53851h;

    /* renamed from: i, reason: collision with root package name */
    public long f53852i;

    /* renamed from: j, reason: collision with root package name */
    public long f53853j;

    /* renamed from: k, reason: collision with root package name */
    public long f53854k;

    /* renamed from: l, reason: collision with root package name */
    public long f53855l;

    /* renamed from: d, reason: collision with root package name */
    public String f53847d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53850g = "";

    @Override // ql3.a
    public int g() {
        return 19815;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53847d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53848e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53849f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53850g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53851h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53852i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53853j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53854k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53855l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f53847d);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f53848e);
        stringBuffer.append("\r\nFailReason:");
        stringBuffer.append(this.f53849f);
        stringBuffer.append("\r\nFailReasonWording:");
        stringBuffer.append(this.f53850g);
        stringBuffer.append("\r\nHasAvatar:");
        stringBuffer.append(this.f53851h);
        stringBuffer.append("\r\nHasNickName:");
        stringBuffer.append(this.f53852i);
        stringBuffer.append("\r\nHasSignature:0\r\nHasSex:");
        stringBuffer.append(this.f53853j);
        stringBuffer.append("\r\nHasLocation:");
        stringBuffer.append(this.f53854k);
        stringBuffer.append("\r\nHasCheckAgreement:0\r\ncreatescene:");
        stringBuffer.append(this.f53855l);
        return stringBuffer.toString();
    }
}
