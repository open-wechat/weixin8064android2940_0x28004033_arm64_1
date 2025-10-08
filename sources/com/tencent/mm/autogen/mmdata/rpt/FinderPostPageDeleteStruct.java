package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderPostPageDeleteStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54697d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54698e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f54699f;

    /* renamed from: g, reason: collision with root package name */
    public long f54700g;

    /* renamed from: h, reason: collision with root package name */
    public long f54701h;

    /* renamed from: i, reason: collision with root package name */
    public long f54702i;

    /* renamed from: j, reason: collision with root package name */
    public long f54703j;

    @Override // ql3.a
    public int g() {
        return 21638;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54697d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54698e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54699f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54700g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54701h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54702i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54703j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PostId:");
        stringBuffer.append(this.f54697d);
        stringBuffer.append("\r\nEditId:");
        stringBuffer.append(this.f54698e);
        stringBuffer.append("\r\nVideoSource:");
        stringBuffer.append(this.f54699f);
        stringBuffer.append("\r\nMediaType:");
        stringBuffer.append(this.f54700g);
        stringBuffer.append("\r\nPicCnt:");
        stringBuffer.append(this.f54701h);
        stringBuffer.append("\r\nVideoLen:");
        stringBuffer.append(this.f54702i);
        stringBuffer.append("\r\nDeleteFlag:");
        stringBuffer.append(this.f54703j);
        return stringBuffer.toString();
    }
}
