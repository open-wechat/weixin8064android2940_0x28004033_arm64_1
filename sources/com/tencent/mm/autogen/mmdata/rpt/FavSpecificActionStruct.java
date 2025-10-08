package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class FavSpecificActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53473d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f53474e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f53475f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f53476g;

    @Override // ql3.a
    public int g() {
        return 27536;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53473d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53474e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53475f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53476g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f53473d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f53474e);
        stringBuffer.append("\r\nSubType:");
        stringBuffer.append(this.f53475f);
        stringBuffer.append("\r\nFavId:");
        stringBuffer.append(this.f53476g);
        return stringBuffer.toString();
    }
}
