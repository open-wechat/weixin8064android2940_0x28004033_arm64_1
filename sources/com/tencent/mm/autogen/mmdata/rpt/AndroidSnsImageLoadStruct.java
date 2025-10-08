package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class AndroidSnsImageLoadStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f52430f;

    /* renamed from: h, reason: collision with root package name */
    public int f52432h;

    /* renamed from: i, reason: collision with root package name */
    public int f52433i;

    /* renamed from: l, reason: collision with root package name */
    public int f52436l;

    /* renamed from: d, reason: collision with root package name */
    public String f52428d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52429e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52431g = "";

    /* renamed from: j, reason: collision with root package name */
    public int f52434j = -1;

    /* renamed from: k, reason: collision with root package name */
    public String f52435k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52437m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52438n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52439o = "";

    /* renamed from: p, reason: collision with root package name */
    public int f52440p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f52441q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f52442r = -1;

    /* renamed from: s, reason: collision with root package name */
    public String f52443s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f52444t = "";

    @Override // ql3.a
    public int g() {
        return 23151;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52428d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52429e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52430f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52431g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52432h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52433i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52434j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52435k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52436l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52437m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52438n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52439o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52440p);
        stringBuffer.append(",");
        stringBuffer.append(this.f52441q);
        stringBuffer.append(",");
        stringBuffer.append(this.f52442r);
        stringBuffer.append(",");
        stringBuffer.append(this.f52443s);
        stringBuffer.append(",");
        stringBuffer.append(this.f52444t);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f52428d);
        stringBuffer.append("\r\nMediaID:");
        stringBuffer.append(this.f52429e);
        stringBuffer.append("\r\nRequestType:");
        stringBuffer.append(this.f52430f);
        stringBuffer.append("\r\nFromScene:");
        stringBuffer.append(this.f52431g);
        stringBuffer.append("\r\nisBatchDownload:");
        stringBuffer.append(this.f52432h);
        stringBuffer.append("\r\nstage:");
        stringBuffer.append(this.f52433i);
        stringBuffer.append("\r\ncdnRetCode:");
        stringBuffer.append(this.f52434j);
        stringBuffer.append("\r\nstageCost:");
        stringBuffer.append(this.f52435k);
        stringBuffer.append("\r\nisAd:");
        stringBuffer.append(this.f52436l);
        stringBuffer.append("\r\nenqueueQueueSize:");
        stringBuffer.append(this.f52437m);
        stringBuffer.append("\r\nstartDownloadQueueSize:");
        stringBuffer.append(this.f52438n);
        stringBuffer.append("\r\ncallbackUIQueueSize:");
        stringBuffer.append(this.f52439o);
        stringBuffer.append("\r\nstartImageLoaderQueueSize:");
        stringBuffer.append(this.f52440p);
        stringBuffer.append("\r\nfinishedImageLoaderQueueSize:");
        stringBuffer.append(this.f52441q);
        stringBuffer.append("\r\nnetType:");
        stringBuffer.append(this.f52442r);
        stringBuffer.append("\r\nfeedInfo:");
        stringBuffer.append(this.f52443s);
        stringBuffer.append("\r\nbizName:");
        stringBuffer.append(this.f52444t);
        return stringBuffer.toString();
    }
}
