package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsFakeVideoLogStruct extends a {

    /* renamed from: d */
    public int f57633d = 0;

    /* renamed from: e */
    public String f57634e = "";

    /* renamed from: f */
    public int f57635f = -1;

    /* renamed from: g */
    public int f57636g = 0;

    /* renamed from: h */
    public int f57637h = 0;

    /* renamed from: i */
    public long f57638i = 0;

    /* renamed from: j */
    public long f57639j = 0;

    /* renamed from: k */
    public long f57640k = 0;

    /* renamed from: l */
    public long f57641l = 0;

    /* renamed from: m */
    public int f57642m = 0;

    /* renamed from: n */
    public String f57643n = "";

    /* renamed from: o */
    public int f57644o = 0;

    /* renamed from: p */
    public String f57645p = "";

    /* renamed from: q */
    public int f57646q = 0;

    /* renamed from: r */
    public int f57647r = 0;

    @Override // ql3.a
    public int g() {
        return 26122;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57633d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57634e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57635f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57636g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57637h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57638i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57639j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57640k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57641l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57642m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57643n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57644o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57645p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57646q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57647r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f57633d);
        stringBuffer.append("\r\nWorkId:");
        stringBuffer.append(this.f57634e);
        stringBuffer.append("\r\nMuxCode:");
        stringBuffer.append(this.f57635f);
        stringBuffer.append("\r\nLastWorkType:");
        stringBuffer.append(this.f57636g);
        stringBuffer.append("\r\nCurrentWorkType:");
        stringBuffer.append(this.f57637h);
        stringBuffer.append("\r\nConfirmEditTimeStamp:");
        stringBuffer.append(this.f57638i);
        stringBuffer.append("\r\nConfirmPublishTimeStamp:");
        stringBuffer.append(this.f57639j);
        stringBuffer.append("\r\nStartMuxTimeStamp:");
        stringBuffer.append(this.f57640k);
        stringBuffer.append("\r\nFinishMuxTimeStamp:");
        stringBuffer.append(this.f57641l);
        stringBuffer.append("\r\nFakeVideoIsPlaySuccess:");
        stringBuffer.append(this.f57642m);
        stringBuffer.append("\r\nEncodeConfig:");
        stringBuffer.append(this.f57643n);
        stringBuffer.append("\r\nIsSnsDoubleCheck:");
        stringBuffer.append(this.f57644o);
        stringBuffer.append("\r\nMixVideoInfo:");
        stringBuffer.append(this.f57645p);
        stringBuffer.append("\r\nIsUseSoftRetry:0\r\nIsKilledProcessReStart:");
        stringBuffer.append(this.f57646q);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f57647r);
        return stringBuffer.toString();
    }
}
