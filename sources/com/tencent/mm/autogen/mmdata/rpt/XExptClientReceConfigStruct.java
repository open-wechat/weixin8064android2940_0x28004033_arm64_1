package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class XExptClientReceConfigStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60157d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f60158e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f60159f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f60160g;

    @Override // ql3.a
    public int g() {
        return 16909;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60157d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60158e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60159f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60160g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ExptId:");
        stringBuffer.append(this.f60157d);
        stringBuffer.append("\r\nGroupId:");
        stringBuffer.append(this.f60158e);
        stringBuffer.append("\r\nExptSeq:");
        stringBuffer.append(this.f60159f);
        stringBuffer.append("\r\nBucketSrc:");
        stringBuffer.append(this.f60160g);
        return stringBuffer.toString();
    }
}
