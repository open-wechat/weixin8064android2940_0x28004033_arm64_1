package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryDownloadReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57973d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57974e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57975f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f57976g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57977h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57978i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57979j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f57980k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f57981l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f57982m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f57983n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f57984o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f57985p = "";

    /* renamed from: q, reason: collision with root package name */
    public long f57986q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f57987r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f57988s = 0;

    @Override // ql3.a
    public int g() {
        return 16665;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57973d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57974e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57975f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57976g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57977h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57978i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57979j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57980k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57981l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57982m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57983n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57984o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57985p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57986q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57987r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57988s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Tid:");
        stringBuffer.append(this.f57973d);
        stringBuffer.append("\r\nVideoUrl:");
        stringBuffer.append(this.f57974e);
        stringBuffer.append("\r\nNewMd5:");
        stringBuffer.append(this.f57975f);
        stringBuffer.append("\r\nDownloadStartTime:");
        stringBuffer.append(this.f57976g);
        stringBuffer.append("\r\nDownloadEndTime:");
        stringBuffer.append(this.f57977h);
        stringBuffer.append("\r\nVideoSize:");
        stringBuffer.append(this.f57978i);
        stringBuffer.append("\r\nVideoDuration:");
        stringBuffer.append(this.f57979j);
        stringBuffer.append("\r\nVideoBitrate:");
        stringBuffer.append(this.f57980k);
        stringBuffer.append("\r\nAudioBitrate:");
        stringBuffer.append(this.f57981l);
        stringBuffer.append("\r\nVideoFps:");
        stringBuffer.append(this.f57982m);
        stringBuffer.append("\r\nVideoWidth:");
        stringBuffer.append(this.f57983n);
        stringBuffer.append("\r\nVideoHeight:");
        stringBuffer.append(this.f57984o);
        stringBuffer.append("\r\nCDNIp:");
        stringBuffer.append(this.f57985p);
        stringBuffer.append("\r\nOriginalAudioChannel:");
        stringBuffer.append(this.f57986q);
        stringBuffer.append("\r\nHadPreloadSize:");
        stringBuffer.append(this.f57987r);
        stringBuffer.append("\r\nHadPreloadCompletion:");
        stringBuffer.append(this.f57988s);
        return stringBuffer.toString();
    }
}
