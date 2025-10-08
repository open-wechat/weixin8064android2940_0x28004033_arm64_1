package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class RingtoneCallingReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57128d;

    /* renamed from: e, reason: collision with root package name */
    public int f57129e;

    /* renamed from: f, reason: collision with root package name */
    public long f57130f;

    /* renamed from: h, reason: collision with root package name */
    public long f57132h;

    /* renamed from: i, reason: collision with root package name */
    public long f57133i;

    /* renamed from: k, reason: collision with root package name */
    public long f57135k;

    /* renamed from: l, reason: collision with root package name */
    public long f57136l;

    /* renamed from: g, reason: collision with root package name */
    public String f57131g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57134j = "";

    @Override // ql3.a
    public int g() {
        return 23653;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57128d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57129e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57130f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57131g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57132h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57133i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57134j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57135k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57136l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("type:");
        stringBuffer.append(this.f57128d);
        stringBuffer.append("\r\nroomId:");
        stringBuffer.append(this.f57129e);
        stringBuffer.append("\r\nroomKey:");
        stringBuffer.append(this.f57130f);
        stringBuffer.append("\r\nfeedId:");
        stringBuffer.append(this.f57131g);
        stringBuffer.append("\r\nfeedType:");
        stringBuffer.append(this.f57132h);
        stringBuffer.append("\r\nisIndividual:");
        stringBuffer.append(this.f57133i);
        stringBuffer.append("\r\ntoUserName:");
        stringBuffer.append(this.f57134j);
        stringBuffer.append("\r\nlogoClick:");
        stringBuffer.append(this.f57135k);
        stringBuffer.append("\r\nplayDuration:");
        stringBuffer.append(this.f57136l);
        return stringBuffer.toString();
    }
}
