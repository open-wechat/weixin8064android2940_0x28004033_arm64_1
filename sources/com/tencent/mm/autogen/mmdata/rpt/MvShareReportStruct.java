package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MvShareReportStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f56680i;

    /* renamed from: n, reason: collision with root package name */
    public long f56685n;

    /* renamed from: q, reason: collision with root package name */
    public long f56688q;

    /* renamed from: r, reason: collision with root package name */
    public long f56689r;

    /* renamed from: d, reason: collision with root package name */
    public String f56675d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56676e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56677f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56678g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56679h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56681j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56682k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56683l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56684m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f56686o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f56687p = "";

    @Override // ql3.a
    public int g() {
        return 22233;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56675d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56676e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56677f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56678g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56679h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56680i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56681j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56682k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56683l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56684m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56685n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56686o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56687p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56688q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56689r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f56675d);
        stringBuffer.append("\r\nSongName:");
        stringBuffer.append(this.f56676e);
        stringBuffer.append("\r\nSongId:");
        stringBuffer.append(this.f56677f);
        stringBuffer.append("\r\nWebUrl:");
        stringBuffer.append(this.f56678g);
        stringBuffer.append("\r\nDataUrl:");
        stringBuffer.append(this.f56679h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f56680i);
        stringBuffer.append("\r\nMvObjectId:");
        stringBuffer.append(this.f56681j);
        stringBuffer.append("\r\nMvNonceId:");
        stringBuffer.append(this.f56682k);
        stringBuffer.append("\r\nMvUserId:");
        stringBuffer.append(this.f56683l);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f56684m);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56685n);
        stringBuffer.append("\r\nFromSourceId:");
        stringBuffer.append(this.f56686o);
        stringBuffer.append("\r\nSinger:");
        stringBuffer.append(this.f56687p);
        stringBuffer.append("\r\nNewSDK:0\r\nShareMusicType:");
        stringBuffer.append(this.f56688q);
        stringBuffer.append("\r\nShareButton:");
        stringBuffer.append(this.f56689r);
        return stringBuffer.toString();
    }
}
