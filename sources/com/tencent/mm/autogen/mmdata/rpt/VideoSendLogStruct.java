package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class VideoSendLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58686d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f58687e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f58688f = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f58689g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58690h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58691i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f58692j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f58693k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f58694l = -1;

    @Override // ql3.a
    public int g() {
        return 24620;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58686d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58687e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58688f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58689g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58690h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58691i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58692j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58693k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58694l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f58686d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f58687e);
        stringBuffer.append("\r\nEncodeInfo:");
        stringBuffer.append(this.f58688f);
        stringBuffer.append("\r\nOriginMediaInfo:");
        stringBuffer.append(this.f58689g);
        stringBuffer.append("\r\nRemuxInfo:");
        stringBuffer.append(this.f58690h);
        stringBuffer.append("\r\nOutputMediaInfo:");
        stringBuffer.append(this.f58691i);
        stringBuffer.append("\r\nResultCode:");
        stringBuffer.append(this.f58692j);
        stringBuffer.append("\r\nRemuxDuration:");
        stringBuffer.append(this.f58693k);
        stringBuffer.append("\r\nParallelSize:");
        stringBuffer.append(this.f58694l);
        return stringBuffer.toString();
    }
}
