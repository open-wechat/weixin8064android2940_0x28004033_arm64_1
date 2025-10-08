package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsCoverReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57599d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f57600e = -1;

    /* renamed from: f, reason: collision with root package name */
    public String f57601f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f57602g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f57603h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f57604i = -1;

    /* renamed from: j, reason: collision with root package name */
    public String f57605j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57606k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57607l = "";

    /* renamed from: m, reason: collision with root package name */
    public int f57608m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f57609n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f57610o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f57611p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f57612q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f57613r = -1;

    /* renamed from: s, reason: collision with root package name */
    public long f57614s = -1;

    /* renamed from: t, reason: collision with root package name */
    public long f57615t = -1;

    /* renamed from: u, reason: collision with root package name */
    public long f57616u = -1;

    /* renamed from: v, reason: collision with root package name */
    public final long f57617v = -1;

    /* renamed from: w, reason: collision with root package name */
    public long f57618w = -1;

    /* renamed from: x, reason: collision with root package name */
    public String f57619x = "";

    @Override // ql3.a
    public int g() {
        return 23697;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57599d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57600e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57601f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57602g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57603h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57604i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57605j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57606k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57607l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57608m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57609n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57610o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57611p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57612q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57613r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57614s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57615t);
        stringBuffer.append(",");
        stringBuffer.append(this.f57616u);
        stringBuffer.append(",");
        stringBuffer.append(this.f57617v);
        stringBuffer.append(",");
        stringBuffer.append(this.f57618w);
        stringBuffer.append(",");
        stringBuffer.append(this.f57619x);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OperateType:");
        stringBuffer.append(this.f57599d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f57600e);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f57601f);
        stringBuffer.append("\r\nIsSelf:");
        stringBuffer.append(this.f57602g);
        stringBuffer.append("\r\nCoverType:");
        stringBuffer.append(this.f57603h);
        stringBuffer.append("\r\nSnsObjId:");
        stringBuffer.append(this.f57604i);
        stringBuffer.append("\r\nImageInfo:");
        stringBuffer.append(this.f57605j);
        stringBuffer.append("\r\nVideoInfo:");
        stringBuffer.append(this.f57606k);
        stringBuffer.append("\r\nFinderInfo:");
        stringBuffer.append(this.f57607l);
        stringBuffer.append("\r\nIsLocal:");
        stringBuffer.append(this.f57608m);
        stringBuffer.append("\r\nNetSceneCode:");
        stringBuffer.append(this.f57609n);
        stringBuffer.append("\r\nNetSceneCost:");
        stringBuffer.append(this.f57610o);
        stringBuffer.append("\r\nFoldClickCount:");
        stringBuffer.append(this.f57611p);
        stringBuffer.append("\r\nIsLike:");
        stringBuffer.append(this.f57612q);
        stringBuffer.append("\r\nLikeStateChange:");
        stringBuffer.append(this.f57613r);
        stringBuffer.append("\r\nEnterTimeStamp:");
        stringBuffer.append(this.f57614s);
        stringBuffer.append("\r\nExitTimeStamp:");
        stringBuffer.append(this.f57615t);
        stringBuffer.append("\r\nFirstFrameTimeStamp:");
        stringBuffer.append(this.f57616u);
        stringBuffer.append("\r\nClickLikeTimeStamp:");
        stringBuffer.append(this.f57617v);
        stringBuffer.append("\r\nFirstPlayTimeStamp:");
        stringBuffer.append(this.f57618w);
        stringBuffer.append("\r\nSnsCoverInfo:");
        stringBuffer.append(this.f57619x);
        return stringBuffer.toString();
    }

    public SnsCoverReportStruct p(String str) {
        this.f57619x = b("SnsCoverInfo", str, true);
        return this;
    }
}
