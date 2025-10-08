package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class TimelineMissReadJumpBtnClickActionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58338e;

    /* renamed from: f, reason: collision with root package name */
    public long f58339f;

    /* renamed from: g, reason: collision with root package name */
    public long f58340g;

    /* renamed from: h, reason: collision with root package name */
    public long f58341h;

    /* renamed from: j, reason: collision with root package name */
    public long f58343j;

    /* renamed from: l, reason: collision with root package name */
    public long f58345l;

    /* renamed from: m, reason: collision with root package name */
    public long f58346m;

    /* renamed from: n, reason: collision with root package name */
    public long f58347n;

    /* renamed from: o, reason: collision with root package name */
    public long f58348o;

    /* renamed from: p, reason: collision with root package name */
    public long f58349p;

    /* renamed from: d, reason: collision with root package name */
    public String f58337d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58342i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f58344k = "";

    @Override // ql3.a
    public int g() {
        return 19056;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58337d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58338e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58339f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58340g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58341h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58342i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58343j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58344k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58345l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58346m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58347n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58348o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58349p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f58337d);
        stringBuffer.append("\r\nMissReadJumpBtnId:");
        stringBuffer.append(this.f58338e);
        stringBuffer.append("\r\nMissReadJumpBreakLayerId:");
        stringBuffer.append(this.f58339f);
        stringBuffer.append("\r\nIsJumpToNearestBreakLayer:");
        stringBuffer.append(this.f58340g);
        stringBuffer.append("\r\nJumpSkipFeedsCount:");
        stringBuffer.append(this.f58341h);
        stringBuffer.append("\r\nJumpBreakLayerFeeds:");
        stringBuffer.append(this.f58342i);
        stringBuffer.append("\r\nJumpBreakLayerFeedsCount:");
        stringBuffer.append(this.f58343j);
        stringBuffer.append("\r\nJumpBreakLayerExposureFeeds:");
        stringBuffer.append(this.f58344k);
        stringBuffer.append("\r\nJumpBreakLayerExposureFeedsCount:");
        stringBuffer.append(this.f58345l);
        stringBuffer.append("\r\nBreakLayerFirstFeedFromNow:");
        stringBuffer.append(this.f58346m);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f58347n);
        stringBuffer.append("\r\nSubSeq:");
        stringBuffer.append(this.f58348o);
        stringBuffer.append("\r\nSubSeqSum:");
        stringBuffer.append(this.f58349p);
        return stringBuffer.toString();
    }
}
