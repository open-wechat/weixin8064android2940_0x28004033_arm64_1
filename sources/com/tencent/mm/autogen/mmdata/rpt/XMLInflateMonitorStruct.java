package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class XMLInflateMonitorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60179d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f60180e;

    /* renamed from: f, reason: collision with root package name */
    public long f60181f;

    /* renamed from: g, reason: collision with root package name */
    public long f60182g;

    /* renamed from: h, reason: collision with root package name */
    public long f60183h;

    /* renamed from: i, reason: collision with root package name */
    public long f60184i;

    /* renamed from: j, reason: collision with root package name */
    public long f60185j;

    /* renamed from: k, reason: collision with root package name */
    public long f60186k;

    /* renamed from: l, reason: collision with root package name */
    public long f60187l;

    /* renamed from: m, reason: collision with root package name */
    public long f60188m;

    /* renamed from: n, reason: collision with root package name */
    public long f60189n;

    @Override // ql3.a
    public int g() {
        return 27564;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60179d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60180e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60181f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60182g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60183h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60184i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60185j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60186k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60187l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60188m);
        stringBuffer.append(",");
        stringBuffer.append(this.f60189n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActName:");
        stringBuffer.append(this.f60179d);
        stringBuffer.append("\r\nActStartTime:");
        stringBuffer.append(this.f60180e);
        stringBuffer.append("\r\nDevLevel:");
        stringBuffer.append(this.f60181f);
        stringBuffer.append("\r\nTotalInflateCost:");
        stringBuffer.append(this.f60182g);
        stringBuffer.append("\r\nAsyncInflateCost:");
        stringBuffer.append(this.f60183h);
        stringBuffer.append("\r\nMainThreadInflateCost:");
        stringBuffer.append(this.f60184i);
        stringBuffer.append("\r\nTotalInflateCount:");
        stringBuffer.append(this.f60185j);
        stringBuffer.append("\r\nAsyncInflateCount:");
        stringBuffer.append(this.f60186k);
        stringBuffer.append("\r\nMainThreadInflateCount:");
        stringBuffer.append(this.f60187l);
        stringBuffer.append("\r\nAsyncCostRatio:");
        stringBuffer.append(this.f60188m);
        stringBuffer.append("\r\nAsyncCountRatio:");
        stringBuffer.append(this.f60189n);
        return stringBuffer.toString();
    }
}
