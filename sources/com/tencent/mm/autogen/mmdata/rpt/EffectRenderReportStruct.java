package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class EffectRenderReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53211d;

    /* renamed from: e, reason: collision with root package name */
    public int f53212e;

    /* renamed from: f, reason: collision with root package name */
    public long f53213f;

    /* renamed from: g, reason: collision with root package name */
    public long f53214g;

    /* renamed from: h, reason: collision with root package name */
    public int f53215h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f53216i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f53217j = 0;

    @Override // ql3.a
    public int g() {
        return 23689;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53211d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53212e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53213f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53214g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53215h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53216i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53217j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f53211d);
        stringBuffer.append("\r\nRenderType:");
        stringBuffer.append(this.f53212e);
        stringBuffer.append("\r\nCreateCost:");
        stringBuffer.append(this.f53213f);
        stringBuffer.append("\r\nRenderCost:");
        stringBuffer.append(this.f53214g);
        stringBuffer.append("\r\nSizeError:");
        stringBuffer.append(this.f53215h);
        stringBuffer.append("\r\nInputError:");
        stringBuffer.append(this.f53216i);
        stringBuffer.append("\r\nOutputError:");
        stringBuffer.append(this.f53217j);
        return stringBuffer.toString();
    }
}
