package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonRepairInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53299d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f53300e;

    /* renamed from: f, reason: collision with root package name */
    public int f53301f;

    /* renamed from: g, reason: collision with root package name */
    public int f53302g;

    /* renamed from: h, reason: collision with root package name */
    public int f53303h;

    @Override // ql3.a
    public int g() {
        return 30178;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53299d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53300e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53301f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53302g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53303h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ProductId:");
        stringBuffer.append(this.f53299d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f53300e);
        stringBuffer.append("\r\nOriginCount:");
        stringBuffer.append(this.f53301f);
        stringBuffer.append("\r\nBeforeCount:");
        stringBuffer.append(this.f53302g);
        stringBuffer.append("\r\nRepairedCount:");
        stringBuffer.append(this.f53303h);
        return stringBuffer.toString();
    }
}
