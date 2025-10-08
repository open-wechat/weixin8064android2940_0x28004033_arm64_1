package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveKTVReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f54329f;

    /* renamed from: g, reason: collision with root package name */
    public long f54330g;

    /* renamed from: i, reason: collision with root package name */
    public int f54332i;

    /* renamed from: j, reason: collision with root package name */
    public int f54333j;

    /* renamed from: k, reason: collision with root package name */
    public int f54334k;

    /* renamed from: m, reason: collision with root package name */
    public int f54336m;

    /* renamed from: n, reason: collision with root package name */
    public int f54337n;

    /* renamed from: o, reason: collision with root package name */
    public int f54338o;

    /* renamed from: p, reason: collision with root package name */
    public int f54339p;

    /* renamed from: q, reason: collision with root package name */
    public int f54340q;

    /* renamed from: r, reason: collision with root package name */
    public int f54341r;

    /* renamed from: s, reason: collision with root package name */
    public int f54342s;

    /* renamed from: t, reason: collision with root package name */
    public int f54343t;

    /* renamed from: d, reason: collision with root package name */
    public String f54327d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54328e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54331h = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54335l = "";

    /* renamed from: u, reason: collision with root package name */
    public String f54344u = "";

    /* renamed from: v, reason: collision with root package name */
    public final String f54345v = "";

    @Override // ql3.a
    public int g() {
        return 33921;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54327d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54328e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54329f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54330g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54331h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54332i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54333j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54334k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54335l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54336m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54337n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54338o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54339p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54340q);
        stringBuffer.append(",");
        stringBuffer.append(this.f54341r);
        stringBuffer.append(",");
        stringBuffer.append(this.f54342s);
        stringBuffer.append(",");
        stringBuffer.append(this.f54343t);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54344u);
        stringBuffer.append(",");
        stringBuffer.append(this.f54345v);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SongId:");
        stringBuffer.append(this.f54327d);
        stringBuffer.append("\r\nUniqueId:");
        stringBuffer.append(this.f54328e);
        stringBuffer.append("\r\nLiveId:");
        stringBuffer.append(this.f54329f);
        stringBuffer.append("\r\nObjectId:");
        stringBuffer.append(this.f54330g);
        stringBuffer.append("\r\nAnchorNickName:");
        stringBuffer.append(this.f54331h);
        stringBuffer.append("\r\nNetWorkType:");
        stringBuffer.append(this.f54332i);
        stringBuffer.append("\r\nResultType:");
        stringBuffer.append(this.f54333j);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f54334k);
        stringBuffer.append("\r\nErrorMsg:");
        stringBuffer.append(this.f54335l);
        stringBuffer.append("\r\nSingCost:");
        stringBuffer.append(this.f54336m);
        stringBuffer.append("\r\nNoteEmpty:");
        stringBuffer.append(this.f54337n);
        stringBuffer.append("\r\nQrcEmpty:");
        stringBuffer.append(this.f54338o);
        stringBuffer.append("\r\nSampleRate:");
        stringBuffer.append(this.f54339p);
        stringBuffer.append("\r\nChannel:");
        stringBuffer.append(this.f54340q);
        stringBuffer.append("\r\nScoreEngineFlag:");
        stringBuffer.append(this.f54341r);
        stringBuffer.append("\r\nReverbEngineFlag:");
        stringBuffer.append(this.f54342s);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f54343t);
        stringBuffer.append("\r\nViewScene:0\r\nExtraMsg:");
        stringBuffer.append(this.f54344u);
        stringBuffer.append("\r\nExtraMsg_2:");
        stringBuffer.append(this.f54345v);
        return stringBuffer.toString();
    }

    public FinderLiveKTVReportStruct p(String str) {
        this.f54335l = b("ErrorMsg", str, true);
        return this;
    }

    public FinderLiveKTVReportStruct q(String str) {
        this.f54344u = b("ExtraMsg", str, true);
        return this;
    }
}
