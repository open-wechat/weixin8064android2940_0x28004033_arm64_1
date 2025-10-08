package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FavCacheStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53450d;

    /* renamed from: e, reason: collision with root package name */
    public long f53451e;

    /* renamed from: f, reason: collision with root package name */
    public long f53452f;

    /* renamed from: g, reason: collision with root package name */
    public long f53453g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f53454h = 0;

    @Override // ql3.a
    public int g() {
        return 18053;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53450d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53451e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53452f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53453g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53454h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("favid:");
        stringBuffer.append(this.f53450d);
        stringBuffer.append("\r\nfavsize:");
        stringBuffer.append(this.f53451e);
        stringBuffer.append("\r\ncachecnt:");
        stringBuffer.append(this.f53452f);
        stringBuffer.append("\r\ncachelsize:");
        stringBuffer.append(this.f53453g);
        stringBuffer.append("\r\ncachesuccess:");
        stringBuffer.append(this.f53454h);
        return stringBuffer.toString();
    }
}
