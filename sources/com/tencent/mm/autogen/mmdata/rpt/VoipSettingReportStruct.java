package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipSettingReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58927d;

    /* renamed from: e, reason: collision with root package name */
    public long f58928e;

    /* renamed from: f, reason: collision with root package name */
    public String f58929f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f58930g;

    @Override // ql3.a
    public int g() {
        return 25083;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58927d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58928e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58929f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58930g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UseFaceBeauty:");
        stringBuffer.append(this.f58927d);
        stringBuffer.append("\r\nDynamicPreview:");
        stringBuffer.append(this.f58928e);
        stringBuffer.append("\r\nCameraSdk:");
        stringBuffer.append(this.f58929f);
        stringBuffer.append("\r\nReuseSurfaceTexture:0\r\nUseImageReader:");
        stringBuffer.append(this.f58930g);
        return stringBuffer.toString();
    }
}
