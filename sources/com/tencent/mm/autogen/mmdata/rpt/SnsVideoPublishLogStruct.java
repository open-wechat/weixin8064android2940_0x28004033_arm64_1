package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsVideoPublishLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57873d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f57874e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f57875f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f57876g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57877h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57878i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57879j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f57880k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f57881l = 0;

    @Override // ql3.a
    public int g() {
        return 26179;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57873d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57874e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57875f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57876g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57877h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57878i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57879j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57880k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57881l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f57873d);
        stringBuffer.append("\r\nresult:");
        stringBuffer.append(this.f57874e);
        stringBuffer.append("\r\nusertype:");
        stringBuffer.append(this.f57875f);
        stringBuffer.append("\r\nmediaEditPageCnt:");
        stringBuffer.append(this.f57876g);
        stringBuffer.append("\r\nmediaEditPlayTime:");
        stringBuffer.append(this.f57877h);
        stringBuffer.append("\r\neditPagePlayCnt:");
        stringBuffer.append(this.f57878i);
        stringBuffer.append("\r\neditPagePlayTime:");
        stringBuffer.append(this.f57879j);
        stringBuffer.append("\r\nmuxTime:");
        stringBuffer.append(this.f57880k);
        stringBuffer.append("\r\nfakePublishTime:");
        stringBuffer.append(this.f57881l);
        return stringBuffer.toString();
    }
}
