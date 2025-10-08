package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveCdnUserEnterLiveTimeCostStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54262e;

    /* renamed from: f, reason: collision with root package name */
    public long f54263f;

    /* renamed from: g, reason: collision with root package name */
    public long f54264g;

    /* renamed from: h, reason: collision with root package name */
    public long f54265h;

    /* renamed from: i, reason: collision with root package name */
    public long f54266i;

    /* renamed from: j, reason: collision with root package name */
    public long f54267j;

    /* renamed from: k, reason: collision with root package name */
    public int f54268k;

    /* renamed from: l, reason: collision with root package name */
    public long f54269l;

    /* renamed from: m, reason: collision with root package name */
    public long f54270m;

    /* renamed from: n, reason: collision with root package name */
    public long f54271n;

    /* renamed from: o, reason: collision with root package name */
    public long f54272o;

    /* renamed from: d, reason: collision with root package name */
    public String f54261d = "";

    /* renamed from: p, reason: collision with root package name */
    public String f54273p = "";

    @Override // ql3.a
    public int g() {
        return 22976;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54261d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54262e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54263f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54264g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54265h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54266i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54267j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54268k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54269l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54270m);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54271n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54272o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54273p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("tid:");
        stringBuffer.append(this.f54261d);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f54262e);
        stringBuffer.append("\r\ncommentScene:0\r\nbeginEnterLiveTimestamp:");
        stringBuffer.append(this.f54263f);
        stringBuffer.append("\r\nstartCdnPlayTimestamp:");
        stringBuffer.append(this.f54264g);
        stringBuffer.append("\r\ncdnPlayerConnectTimestamp:");
        stringBuffer.append(this.f54265h);
        stringBuffer.append("\r\nrealCdnPlayOkTimestamp:");
        stringBuffer.append(this.f54266i);
        stringBuffer.append("\r\nfirstJoinLiveResponseTimestamp:");
        stringBuffer.append(this.f54267j);
        stringBuffer.append("\r\nisPreviewingWhenEnterLive:0\r\nhasJoinLiveMicInfo:");
        stringBuffer.append(this.f54268k);
        stringBuffer.append("\r\nloadJoinLiveMicInfoFinishedTimestamp:");
        stringBuffer.append(this.f54269l);
        stringBuffer.append("\r\ncloseLiveOrLiveEndTimestamp:");
        stringBuffer.append(this.f54270m);
        stringBuffer.append("\r\ncanReuseCdnPlayerItemWhenEnterLive:0\r\nuserTapOpenLiveTimestamp:");
        stringBuffer.append(this.f54271n);
        stringBuffer.append("\r\nfirstShowCdnPlayerViewTimestamp:");
        stringBuffer.append(this.f54272o);
        stringBuffer.append("\r\ncommentSceneStr:");
        stringBuffer.append(this.f54273p);
        return stringBuffer.toString();
    }
}
