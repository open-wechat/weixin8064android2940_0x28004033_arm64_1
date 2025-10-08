package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MultiTaskItemPageBrowseStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56479f;

    /* renamed from: h, reason: collision with root package name */
    public long f56481h;

    /* renamed from: d, reason: collision with root package name */
    public String f56477d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56478e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56480g = "";

    @Override // ql3.a
    public int g() {
        return 21947;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56477d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56478e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56479f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56480g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56481h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f56477d);
        stringBuffer.append("\r\nItemId:");
        stringBuffer.append(this.f56478e);
        stringBuffer.append("\r\nItemType:");
        stringBuffer.append(this.f56479f);
        stringBuffer.append("\r\nItemSubId:");
        stringBuffer.append(this.f56480g);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f56481h);
        return stringBuffer.toString();
    }
}
