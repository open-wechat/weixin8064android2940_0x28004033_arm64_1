package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MvCommentReportStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f56558i;

    /* renamed from: m, reason: collision with root package name */
    public long f56562m;

    /* renamed from: n, reason: collision with root package name */
    public long f56563n;

    /* renamed from: o, reason: collision with root package name */
    public long f56564o;

    /* renamed from: d, reason: collision with root package name */
    public String f56553d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56554e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56555f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56556g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56557h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56559j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56560k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56561l = "";

    /* renamed from: p, reason: collision with root package name */
    public String f56565p = "";

    /* renamed from: q, reason: collision with root package name */
    public final String f56566q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f56567r = "";

    @Override // ql3.a
    public int g() {
        return 22232;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56553d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56554e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56555f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56556g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56557h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56558i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56559j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56560k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56561l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56562m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56563n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56564o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56565p);
        stringBuffer.append(",");
        stringBuffer.append(this.f56566q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56567r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f56553d);
        stringBuffer.append("\r\nSongName:");
        stringBuffer.append(this.f56554e);
        stringBuffer.append("\r\nSongId:");
        stringBuffer.append(this.f56555f);
        stringBuffer.append("\r\nWebUrl:");
        stringBuffer.append(this.f56556g);
        stringBuffer.append("\r\nDataUrl:");
        stringBuffer.append(this.f56557h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f56558i);
        stringBuffer.append("\r\nMvObjectId:");
        stringBuffer.append(this.f56559j);
        stringBuffer.append("\r\nMvNonceId:");
        stringBuffer.append(this.f56560k);
        stringBuffer.append("\r\nMvUserId:");
        stringBuffer.append(this.f56561l);
        stringBuffer.append("\r\nMusicLength:");
        stringBuffer.append(this.f56562m);
        stringBuffer.append("\r\nPlayMusicTime:");
        stringBuffer.append(this.f56563n);
        stringBuffer.append("\r\nPlayMvTime:");
        stringBuffer.append(this.f56564o);
        stringBuffer.append("\r\nCommentId:");
        stringBuffer.append(this.f56565p);
        stringBuffer.append("\r\nCommentMessage:");
        stringBuffer.append(this.f56566q);
        stringBuffer.append("\r\nSinger:");
        stringBuffer.append(this.f56567r);
        return stringBuffer.toString();
    }
}
