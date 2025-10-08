package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderLivePlayErrorStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f54446e;

    /* renamed from: i, reason: collision with root package name */
    public long f54450i;

    /* renamed from: d, reason: collision with root package name */
    public String f54445d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54447f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54448g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54449h = "";

    @Override // ql3.a
    public int g() {
        return 26088;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54445d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54446e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54447f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54448g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54449h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54450i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:");
        stringBuffer.append(this.f54445d);
        stringBuffer.append("\r\neventCode:");
        stringBuffer.append(this.f54446e);
        stringBuffer.append("\r\nerrMsg:");
        stringBuffer.append(this.f54447f);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f54448g);
        stringBuffer.append("\r\nnickname:");
        stringBuffer.append(this.f54449h);
        stringBuffer.append("\r\ninnerVersion:");
        stringBuffer.append(this.f54450i);
        return stringBuffer.toString();
    }
}
