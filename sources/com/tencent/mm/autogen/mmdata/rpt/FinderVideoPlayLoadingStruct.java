package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderVideoPlayLoadingStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55177e;

    /* renamed from: f, reason: collision with root package name */
    public long f55178f;

    /* renamed from: g, reason: collision with root package name */
    public long f55179g;

    /* renamed from: h, reason: collision with root package name */
    public long f55180h;

    /* renamed from: j, reason: collision with root package name */
    public long f55182j;

    /* renamed from: k, reason: collision with root package name */
    public int f55183k;

    /* renamed from: l, reason: collision with root package name */
    public long f55184l;

    /* renamed from: m, reason: collision with root package name */
    public int f55185m;

    /* renamed from: n, reason: collision with root package name */
    public long f55186n;

    /* renamed from: d, reason: collision with root package name */
    public String f55176d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55181i = "";

    /* renamed from: o, reason: collision with root package name */
    public String f55187o = "";

    /* renamed from: p, reason: collision with root package name */
    public final String f55188p = "";

    @Override // ql3.a
    public int g() {
        return 31590;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55176d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55177e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55178f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55179g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55180h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55181i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55182j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55183k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55184l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55185m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55186n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55187o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55188p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("NetType:0\r\nFeedId:");
        stringBuffer.append(this.f55176d);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f55177e);
        stringBuffer.append("\r\nFeedPosition:");
        stringBuffer.append(this.f55178f);
        stringBuffer.append("\r\nPlayPosition:");
        stringBuffer.append(this.f55179g);
        stringBuffer.append("\r\nPreloadSize:");
        stringBuffer.append(this.f55180h);
        stringBuffer.append("\r\nSvrBypass:");
        stringBuffer.append(this.f55181i);
        stringBuffer.append("\r\nFirstWaitTimeMs:");
        stringBuffer.append(this.f55182j);
        stringBuffer.append("\r\nPlayWaitCount:");
        stringBuffer.append(this.f55183k);
        stringBuffer.append("\r\nPlayWaitCostMs:");
        stringBuffer.append(this.f55184l);
        stringBuffer.append("\r\nSeekWaitCount:");
        stringBuffer.append(this.f55185m);
        stringBuffer.append("\r\nSeekWaitCostMs:");
        stringBuffer.append(this.f55186n);
        stringBuffer.append("\r\nwaittingDetail:");
        stringBuffer.append(this.f55187o);
        stringBuffer.append("\r\nclientJSON:");
        stringBuffer.append(this.f55188p);
        return stringBuffer.toString();
    }
}
