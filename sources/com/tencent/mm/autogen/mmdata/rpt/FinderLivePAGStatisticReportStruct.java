package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderLivePAGStatisticReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f54426d;

    /* renamed from: e, reason: collision with root package name */
    public int f54427e;

    /* renamed from: f, reason: collision with root package name */
    public String f54428f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f54429g;

    /* renamed from: h, reason: collision with root package name */
    public long f54430h;

    /* renamed from: i, reason: collision with root package name */
    public long f54431i;

    /* renamed from: j, reason: collision with root package name */
    public long f54432j;

    @Override // ql3.a
    public int g() {
        return 31499;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f54426d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54427e);
        stringBuffer.append(",0,0,0,0,0,0,");
        stringBuffer.append(this.f54428f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54429g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54430h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54431i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54432j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("NotifyGiftPagCnt:0\r\nNotifyGiftRfxCnt:0\r\nMainGiftPagCnt:");
        stringBuffer.append(this.f54426d);
        stringBuffer.append("\r\nMainGiftRfxCnt:");
        stringBuffer.append(this.f54427e);
        stringBuffer.append("\r\nLibPagCnt:0\r\nRfxPagCnt:0\r\nMainGiftPagAvgFrameTime:0\r\nMainGiftRfxAvgFrameTime:0\r\nMainGiftPagAvgFrameTimeMax:0\r\nMainGiftRfxAvgFrameTimeMax:0\r\nLiveId:");
        stringBuffer.append(this.f54428f);
        stringBuffer.append("\r\nMainGiftPagAvgFrameTimeF:");
        stringBuffer.append(this.f54429g);
        stringBuffer.append("\r\nMainGiftRfxAvgFrameTimeF:");
        stringBuffer.append(this.f54430h);
        stringBuffer.append("\r\nMainGiftPagAvgFrameTimeMaxF:");
        stringBuffer.append(this.f54431i);
        stringBuffer.append("\r\nMainGiftRfxAvgFrameTimeMaxF:");
        stringBuffer.append(this.f54432j);
        return stringBuffer.toString();
    }
}
