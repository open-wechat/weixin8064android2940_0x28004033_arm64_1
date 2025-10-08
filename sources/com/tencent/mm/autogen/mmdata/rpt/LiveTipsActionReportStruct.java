package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class LiveTipsActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55834d;

    /* renamed from: e, reason: collision with root package name */
    public long f55835e;

    /* renamed from: g, reason: collision with root package name */
    public long f55837g;

    /* renamed from: h, reason: collision with root package name */
    public long f55838h;

    /* renamed from: l, reason: collision with root package name */
    public long f55842l;

    /* renamed from: o, reason: collision with root package name */
    public long f55845o;

    /* renamed from: p, reason: collision with root package name */
    public long f55846p;

    /* renamed from: q, reason: collision with root package name */
    public long f55847q;

    /* renamed from: f, reason: collision with root package name */
    public String f55836f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55839i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55840j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55841k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55843m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55844n = "";

    /* renamed from: r, reason: collision with root package name */
    public String f55848r = "";

    @Override // ql3.a
    public int g() {
        return 22611;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55834d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55835e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55836f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55837g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55838h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55839i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55840j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55841k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55842l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55843m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55844n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55845o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55846p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55847q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55848r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f55834d);
        stringBuffer.append("\r\nNoticeTime:");
        stringBuffer.append(this.f55835e);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f55836f);
        stringBuffer.append("\r\nIsMuted:");
        stringBuffer.append(this.f55837g);
        stringBuffer.append("\r\nInboxIndex:");
        stringBuffer.append(this.f55838h);
        stringBuffer.append("\r\nfinderUsername:");
        stringBuffer.append(this.f55839i);
        stringBuffer.append("\r\nfeedId:");
        stringBuffer.append(this.f55840j);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f55841k);
        stringBuffer.append("\r\nfirstExpose:");
        stringBuffer.append(this.f55842l);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f55843m);
        stringBuffer.append("\r\nmsgId:");
        stringBuffer.append(this.f55844n);
        stringBuffer.append("\r\nnoticeType:");
        stringBuffer.append(this.f55845o);
        stringBuffer.append("\r\nisRed:");
        stringBuffer.append(this.f55846p);
        stringBuffer.append("\r\nredCount:");
        stringBuffer.append(this.f55847q);
        stringBuffer.append("\r\nsessionBuffer:");
        stringBuffer.append(this.f55848r);
        return stringBuffer.toString();
    }
}
