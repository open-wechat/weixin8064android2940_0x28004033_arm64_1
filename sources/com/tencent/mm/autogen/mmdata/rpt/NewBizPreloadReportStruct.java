package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class NewBizPreloadReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56746d;

    /* renamed from: e, reason: collision with root package name */
    public String f56747e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f56748f;

    /* renamed from: g, reason: collision with root package name */
    public long f56749g;

    /* renamed from: h, reason: collision with root package name */
    public long f56750h;

    /* renamed from: i, reason: collision with root package name */
    public long f56751i;

    /* renamed from: j, reason: collision with root package name */
    public long f56752j;

    /* renamed from: k, reason: collision with root package name */
    public long f56753k;

    /* renamed from: l, reason: collision with root package name */
    public long f56754l;

    /* renamed from: m, reason: collision with root package name */
    public long f56755m;

    /* renamed from: n, reason: collision with root package name */
    public long f56756n;

    /* renamed from: o, reason: collision with root package name */
    public long f56757o;

    @Override // ql3.a
    public int g() {
        return 28897;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56746d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56747e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56748f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56749g);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f56750h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56751i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56752j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56753k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56754l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56755m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56756n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56757o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f56746d);
        stringBuffer.append("\r\nNetType:");
        stringBuffer.append(this.f56747e);
        stringBuffer.append("\r\nProduceAction:");
        stringBuffer.append(this.f56748f);
        stringBuffer.append("\r\nConsumeAction:");
        stringBuffer.append(this.f56749g);
        stringBuffer.append("\r\nFirstScreenTime:0\r\nReceivePageDataTime:0\r\nPageFinishTime:0\r\nPreloadPicAction:");
        stringBuffer.append(this.f56750h);
        stringBuffer.append("\r\nPreloadPicDownloadTime:");
        stringBuffer.append(this.f56751i);
        stringBuffer.append("\r\nPreloadPicSize:");
        stringBuffer.append(this.f56752j);
        stringBuffer.append("\r\nProduceAddCount:");
        stringBuffer.append(this.f56753k);
        stringBuffer.append("\r\nProduceGetCount:");
        stringBuffer.append(this.f56754l);
        stringBuffer.append("\r\nProduceHitRate:");
        stringBuffer.append(this.f56755m);
        stringBuffer.append("\r\nProduceStrip:");
        stringBuffer.append(this.f56756n);
        stringBuffer.append("\r\nProduceToStrip:");
        stringBuffer.append(this.f56757o);
        return stringBuffer.toString();
    }
}
