package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderFeedDataStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f53937e;

    /* renamed from: g, reason: collision with root package name */
    public int f53939g;

    /* renamed from: h, reason: collision with root package name */
    public long f53940h;

    /* renamed from: j, reason: collision with root package name */
    public int f53942j;

    /* renamed from: l, reason: collision with root package name */
    public long f53944l;

    /* renamed from: m, reason: collision with root package name */
    public long f53945m;

    /* renamed from: u, reason: collision with root package name */
    public long f53953u;

    /* renamed from: d, reason: collision with root package name */
    public String f53936d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53938f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53941i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53943k = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53946n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53947o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f53948p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f53949q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f53950r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f53951s = "";

    /* renamed from: t, reason: collision with root package name */
    public final String f53952t = "";

    /* renamed from: v, reason: collision with root package name */
    public String f53954v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f53955w = "";

    /* renamed from: x, reason: collision with root package name */
    public int f53956x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int f53957y = 0;

    @Override // ql3.a
    public int g() {
        return 18054;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53936d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53937e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53938f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53939g);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53940h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53941i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53942j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53943k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53944l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53945m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53946n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53947o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53948p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53949q);
        stringBuffer.append(",");
        stringBuffer.append(this.f53950r);
        stringBuffer.append(",");
        stringBuffer.append(this.f53951s);
        stringBuffer.append(",");
        stringBuffer.append(this.f53952t);
        stringBuffer.append(",");
        stringBuffer.append(this.f53953u);
        stringBuffer.append(",");
        stringBuffer.append(this.f53954v);
        stringBuffer.append(",");
        stringBuffer.append(this.f53955w);
        stringBuffer.append(",");
        stringBuffer.append(this.f53956x);
        stringBuffer.append(",");
        stringBuffer.append(this.f53957y);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FeedID:");
        stringBuffer.append(this.f53936d);
        stringBuffer.append("\r\nScene:0\r\nActionType:");
        stringBuffer.append(this.f53937e);
        stringBuffer.append("\r\nActionValue:");
        stringBuffer.append(this.f53938f);
        stringBuffer.append("\r\nActionCurrentVersion:");
        stringBuffer.append(this.f53939g);
        stringBuffer.append("\r\nActionTimeStamp:0\r\nActionTimeStampMs:");
        stringBuffer.append(this.f53940h);
        stringBuffer.append("\r\nsessionID:");
        stringBuffer.append(this.f53941i);
        stringBuffer.append("\r\nmediaType:");
        stringBuffer.append(this.f53942j);
        stringBuffer.append("\r\nsessionBuffer:");
        stringBuffer.append(this.f53943k);
        stringBuffer.append("\r\nvideoDurationTime:");
        stringBuffer.append(this.f53944l);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f53945m);
        stringBuffer.append("\r\nClickFeedId:");
        stringBuffer.append(this.f53946n);
        stringBuffer.append("\r\nClickFeedContextId:");
        stringBuffer.append(this.f53947o);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f53948p);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f53949q);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f53950r);
        stringBuffer.append("\r\nenterSourceInfo:");
        stringBuffer.append(this.f53951s);
        stringBuffer.append("\r\nLongVideoId:");
        stringBuffer.append(this.f53952t);
        stringBuffer.append("\r\nFeedDisplayType:");
        stringBuffer.append(this.f53953u);
        stringBuffer.append("\r\njump_id:");
        stringBuffer.append(this.f53954v);
        stringBuffer.append("\r\nclient_udf_kv:");
        stringBuffer.append(this.f53955w);
        stringBuffer.append("\r\nis_invalid:");
        stringBuffer.append(this.f53956x);
        stringBuffer.append("\r\nmodeFlag:");
        stringBuffer.append(this.f53957y);
        return stringBuffer.toString();
    }

    public FinderFeedDataStruct p(String str) {
        this.f53943k = b("sessionBuffer", str, true);
        return this;
    }
}
