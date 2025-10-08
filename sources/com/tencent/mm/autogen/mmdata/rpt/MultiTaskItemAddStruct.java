package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MultiTaskItemAddStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f56472e;

    /* renamed from: f, reason: collision with root package name */
    public long f56473f;

    /* renamed from: g, reason: collision with root package name */
    public long f56474g;

    /* renamed from: d, reason: collision with root package name */
    public String f56471d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56475h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56476i = "";

    @Override // ql3.a
    public int g() {
        return 21935;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56471d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56472e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56473f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56474g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56475h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56476i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ItemId:");
        stringBuffer.append(this.f56471d);
        stringBuffer.append("\r\nItemType:");
        stringBuffer.append(this.f56472e);
        stringBuffer.append("\r\nAddType:");
        stringBuffer.append(this.f56473f);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f56474g);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f56475h);
        stringBuffer.append("\r\nItemSubId:");
        stringBuffer.append(this.f56476i);
        return stringBuffer.toString();
    }
}
