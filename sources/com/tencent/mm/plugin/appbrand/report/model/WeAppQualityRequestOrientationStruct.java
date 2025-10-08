package com.tencent.mm.plugin.appbrand.report.model;

/* loaded from: classes3.dex */
public final class WeAppQualityRequestOrientationStruct extends ql3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f82831d = -2;

    /* renamed from: e, reason: collision with root package name */
    public int f82832e = -2;

    @Override // ql3.a
    public int g() {
        return 23792;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f82831d);
        stringBuffer.append(",");
        stringBuffer.append(this.f82832e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("requestedOrientation:");
        stringBuffer.append(this.f82831d);
        stringBuffer.append("\r\ncurrentOrientation:");
        stringBuffer.append(this.f82832e);
        return stringBuffer.toString();
    }
}
