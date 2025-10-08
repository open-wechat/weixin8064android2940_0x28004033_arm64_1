package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class RepeatDownloadStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f57064g;

    /* renamed from: j, reason: collision with root package name */
    public int f57067j;

    /* renamed from: l, reason: collision with root package name */
    public int f57069l;

    /* renamed from: m, reason: collision with root package name */
    public int f57070m;

    /* renamed from: d, reason: collision with root package name */
    public long f57061d = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f57062e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57063f = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f57065h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57066i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57068k = "";

    /* renamed from: n, reason: collision with root package name */
    public String f57071n = "";

    @Override // ql3.a
    public int g() {
        return 29596;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57061d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57062e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57063f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57064g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57065h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57066i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57067j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57068k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57069l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57070m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57071n);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("timing:");
        stringBuffer.append(this.f57061d);
        stringBuffer.append("\r\ntaskID:");
        stringBuffer.append(this.f57062e);
        stringBuffer.append("\r\nmediaID:");
        stringBuffer.append(this.f57063f);
        stringBuffer.append("\r\nrepeatByte:");
        stringBuffer.append(this.f57064g);
        stringBuffer.append("\r\nrepeatSection:");
        stringBuffer.append(this.f57065h);
        stringBuffer.append("\r\nsnsID:");
        stringBuffer.append(this.f57066i);
        stringBuffer.append("\r\ndownloadSize:");
        stringBuffer.append(this.f57067j);
        stringBuffer.append("\r\ndownloadFlag:");
        stringBuffer.append(this.f57068k);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f57069l);
        stringBuffer.append("\r\nfileType:");
        stringBuffer.append(this.f57070m);
        stringBuffer.append("\r\nurl:");
        stringBuffer.append(this.f57071n);
        stringBuffer.append("\r\nfileSize:0");
        return stringBuffer.toString();
    }
}
