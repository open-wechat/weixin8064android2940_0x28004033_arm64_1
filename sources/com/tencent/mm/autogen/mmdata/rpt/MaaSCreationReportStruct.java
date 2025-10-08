package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class MaaSCreationReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f56067e;

    /* renamed from: g, reason: collision with root package name */
    public int f56069g;

    /* renamed from: h, reason: collision with root package name */
    public int f56070h;

    /* renamed from: j, reason: collision with root package name */
    public int f56072j;

    /* renamed from: k, reason: collision with root package name */
    public int f56073k;

    /* renamed from: m, reason: collision with root package name */
    public int f56075m;

    /* renamed from: q, reason: collision with root package name */
    public int f56079q;

    /* renamed from: r, reason: collision with root package name */
    public long f56080r;

    /* renamed from: d, reason: collision with root package name */
    public String f56066d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56068f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56071i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56074l = "";

    /* renamed from: n, reason: collision with root package name */
    public String f56076n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f56077o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f56078p = "";

    @Override // ql3.a
    public int g() {
        return 24946;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56066d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56067e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56068f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56069g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56070h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56071i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56072j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56073k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56074l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56075m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56076n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56077o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56078p);
        stringBuffer.append(",");
        stringBuffer.append(this.f56079q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56080r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionKey:");
        stringBuffer.append(this.f56066d);
        stringBuffer.append("\r\nreportScene:");
        stringBuffer.append(this.f56067e);
        stringBuffer.append("\r\nimportMediaInfo:");
        stringBuffer.append(this.f56068f);
        stringBuffer.append("\r\nimportVideoNum:");
        stringBuffer.append(this.f56069g);
        stringBuffer.append("\r\nimportImageNum:");
        stringBuffer.append(this.f56070h);
        stringBuffer.append("\r\nexportMediaInfo:");
        stringBuffer.append(this.f56071i);
        stringBuffer.append("\r\nmovieOption:");
        stringBuffer.append(this.f56072j);
        stringBuffer.append("\r\nexportResultCode:");
        stringBuffer.append(this.f56073k);
        stringBuffer.append("\r\nexportResultErrorMessage:");
        stringBuffer.append(this.f56074l);
        stringBuffer.append("\r\ncreationResult:");
        stringBuffer.append(this.f56075m);
        stringBuffer.append("\r\nexportTemplateId:");
        stringBuffer.append(this.f56076n);
        stringBuffer.append("\r\nexportMusicId:");
        stringBuffer.append(this.f56077o);
        stringBuffer.append("\r\nexportParams:");
        stringBuffer.append(this.f56078p);
        stringBuffer.append("\r\nentrance:");
        stringBuffer.append(this.f56079q);
        stringBuffer.append("\r\nexportCallSpend:");
        stringBuffer.append(this.f56080r);
        return stringBuffer.toString();
    }
}
