package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class NewGroupRecommendStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56773d;

    /* renamed from: e, reason: collision with root package name */
    public long f56774e;

    /* renamed from: f, reason: collision with root package name */
    public long f56775f;

    /* renamed from: g, reason: collision with root package name */
    public String f56776g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56777h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f56778i;

    /* renamed from: j, reason: collision with root package name */
    public long f56779j;

    @Override // ql3.a
    public int g() {
        return 17535;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56773d);
        stringBuffer.append(",0,0,0,0,");
        stringBuffer.append(this.f56774e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56775f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56776g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56777h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56778i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56779j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f56773d);
        stringBuffer.append("\r\nSelectCount:0\r\nSearchCount:0\r\nRecommendCount:0\r\nRecommendGroupCount:0\r\nExitType:");
        stringBuffer.append(this.f56774e);
        stringBuffer.append("\r\nTokenSearchCount:0\r\nTokenRecommendCount:0\r\nSelectTotalCount:");
        stringBuffer.append(this.f56775f);
        stringBuffer.append("\r\ncreate_group_sessionid:");
        stringBuffer.append(this.f56776g);
        stringBuffer.append("\r\nchat_username:");
        stringBuffer.append(this.f56777h);
        stringBuffer.append("\r\nSelectGroupMemberCount:");
        stringBuffer.append(this.f56778i);
        stringBuffer.append("\r\nLogVersion:");
        stringBuffer.append(this.f56779j);
        return stringBuffer.toString();
    }
}
