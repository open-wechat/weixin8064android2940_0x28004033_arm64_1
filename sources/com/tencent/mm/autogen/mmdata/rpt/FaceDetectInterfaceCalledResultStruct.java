package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FaceDetectInterfaceCalledResultStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53374d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f53375e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f53376f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f53377g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f53378h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f53379i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f53380j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f53381k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f53382l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f53383m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f53384n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f53385o = 0;

    @Override // ql3.a
    public int g() {
        return 14560;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53374d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53375e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53376f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53377g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53378h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53379i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53380j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53381k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53382l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53383m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53384n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53385o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("calledSessionId:");
        stringBuffer.append(this.f53374d);
        stringBuffer.append("\r\nfunctionName:");
        stringBuffer.append(this.f53375e);
        stringBuffer.append("\r\ninterfaceType:0\r\nbusinessType:");
        stringBuffer.append(this.f53376f);
        stringBuffer.append("\r\nappId:");
        stringBuffer.append(this.f53377g);
        stringBuffer.append("\r\nisFaceDetectVerifySuccess:");
        stringBuffer.append(this.f53378h);
        stringBuffer.append("\r\ntotalTime:");
        stringBuffer.append(this.f53379i);
        stringBuffer.append("\r\nfaceDetectCount:");
        stringBuffer.append(this.f53380j);
        stringBuffer.append("\r\nBeginFaceTime:");
        stringBuffer.append(this.f53381k);
        stringBuffer.append("\r\nBeginLivenessTime:");
        stringBuffer.append(this.f53382l);
        stringBuffer.append("\r\nBeginVerifyTime:");
        stringBuffer.append(this.f53383m);
        stringBuffer.append("\r\nExitFaceTime:");
        stringBuffer.append(this.f53384n);
        stringBuffer.append("\r\nCheckAliveType:");
        stringBuffer.append(this.f53385o);
        return stringBuffer.toString();
    }
}
