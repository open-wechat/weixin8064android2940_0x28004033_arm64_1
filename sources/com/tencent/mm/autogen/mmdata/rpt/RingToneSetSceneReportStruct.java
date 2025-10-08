package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class RingToneSetSceneReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57116e;

    /* renamed from: f, reason: collision with root package name */
    public long f57117f;

    /* renamed from: g, reason: collision with root package name */
    public long f57118g;

    /* renamed from: i, reason: collision with root package name */
    public long f57120i;

    /* renamed from: j, reason: collision with root package name */
    public long f57121j;

    /* renamed from: k, reason: collision with root package name */
    public long f57122k;

    /* renamed from: m, reason: collision with root package name */
    public long f57124m;

    /* renamed from: n, reason: collision with root package name */
    public long f57125n;

    /* renamed from: p, reason: collision with root package name */
    public long f57127p;

    /* renamed from: d, reason: collision with root package name */
    public String f57115d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57119h = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57123l = "";

    /* renamed from: o, reason: collision with root package name */
    public String f57126o = "";

    @Override // ql3.a
    public int g() {
        return 24158;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57115d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57116e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57117f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57118g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57119h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57120i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57121j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57122k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57123l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57124m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57125n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57126o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57127p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feedid:");
        stringBuffer.append(this.f57115d);
        stringBuffer.append("\r\nfeedtype:");
        stringBuffer.append(this.f57116e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f57117f);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f57118g);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f57119h);
        stringBuffer.append("\r\nchannel:");
        stringBuffer.append(this.f57120i);
        stringBuffer.append("\r\nis_individual:");
        stringBuffer.append(this.f57121j);
        stringBuffer.append("\r\nstatus:");
        stringBuffer.append(this.f57122k);
        stringBuffer.append("\r\ntoUserName:");
        stringBuffer.append(this.f57123l);
        stringBuffer.append("\r\nsetType:");
        stringBuffer.append(this.f57124m);
        stringBuffer.append("\r\nis_vibrate:");
        stringBuffer.append(this.f57125n);
        stringBuffer.append("\r\nrec_request_id:");
        stringBuffer.append(this.f57126o);
        stringBuffer.append("\r\nis_video_stream:");
        stringBuffer.append(this.f57127p);
        return stringBuffer.toString();
    }
}
