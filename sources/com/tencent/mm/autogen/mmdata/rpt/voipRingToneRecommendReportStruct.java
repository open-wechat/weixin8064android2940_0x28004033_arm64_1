package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class voipRingToneRecommendReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f60273e;

    /* renamed from: f, reason: collision with root package name */
    public long f60274f;

    /* renamed from: g, reason: collision with root package name */
    public long f60275g;

    /* renamed from: h, reason: collision with root package name */
    public long f60276h;

    /* renamed from: j, reason: collision with root package name */
    public long f60278j;

    /* renamed from: k, reason: collision with root package name */
    public long f60279k;

    /* renamed from: l, reason: collision with root package name */
    public long f60280l;

    /* renamed from: o, reason: collision with root package name */
    public long f60283o;

    /* renamed from: p, reason: collision with root package name */
    public long f60284p;

    /* renamed from: q, reason: collision with root package name */
    public long f60285q;

    /* renamed from: u, reason: collision with root package name */
    public long f60289u;

    /* renamed from: d, reason: collision with root package name */
    public String f60272d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f60277i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f60281m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f60282n = "";

    /* renamed from: r, reason: collision with root package name */
    public String f60286r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f60287s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f60288t = "";

    /* renamed from: v, reason: collision with root package name */
    public String f60290v = "";

    @Override // ql3.a
    public int g() {
        return 23604;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f60272d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60273e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60274f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60275g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60276h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60277i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60278j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60279k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60280l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60281m);
        stringBuffer.append(",");
        stringBuffer.append(this.f60282n);
        stringBuffer.append(",");
        stringBuffer.append(this.f60283o);
        stringBuffer.append(",");
        stringBuffer.append(this.f60284p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60285q);
        stringBuffer.append(",");
        stringBuffer.append(this.f60286r);
        stringBuffer.append(",");
        stringBuffer.append(this.f60287s);
        stringBuffer.append(",");
        stringBuffer.append(this.f60288t);
        stringBuffer.append(",");
        stringBuffer.append(this.f60289u);
        stringBuffer.append(",");
        stringBuffer.append(this.f60290v);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:0\r\nFeedID:");
        stringBuffer.append(this.f60272d);
        stringBuffer.append("\r\nFeedType:");
        stringBuffer.append(this.f60273e);
        stringBuffer.append("\r\nExposure_pos:");
        stringBuffer.append(this.f60274f);
        stringBuffer.append("\r\neventCode:");
        stringBuffer.append(this.f60275g);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f60276h);
        stringBuffer.append("\r\nsearchKeyword:");
        stringBuffer.append(this.f60277i);
        stringBuffer.append("\r\npreviewTimeMs:");
        stringBuffer.append(this.f60278j);
        stringBuffer.append("\r\nchooseTimeMs:");
        stringBuffer.append(this.f60279k);
        stringBuffer.append("\r\nis_individual:");
        stringBuffer.append(this.f60280l);
        stringBuffer.append("\r\ntoUserName:");
        stringBuffer.append(this.f60281m);
        stringBuffer.append("\r\nsession_ID:");
        stringBuffer.append(this.f60282n);
        stringBuffer.append("\r\nsetType:");
        stringBuffer.append(this.f60283o);
        stringBuffer.append("\r\nchannel:");
        stringBuffer.append(this.f60284p);
        stringBuffer.append("\r\nis_vibrate:0\r\nreason:");
        stringBuffer.append(this.f60285q);
        stringBuffer.append("\r\nrecall_cmdid:");
        stringBuffer.append(this.f60286r);
        stringBuffer.append("\r\nsearch_request_id:");
        stringBuffer.append(this.f60287s);
        stringBuffer.append("\r\nrec_request_id:");
        stringBuffer.append(this.f60288t);
        stringBuffer.append("\r\nis_video_stream:");
        stringBuffer.append(this.f60289u);
        stringBuffer.append("\r\nextrainfo:");
        stringBuffer.append(this.f60290v);
        return stringBuffer.toString();
    }
}
