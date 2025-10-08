package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class RingTonePlaySoundReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57105d;

    /* renamed from: f, reason: collision with root package name */
    public long f57107f;

    /* renamed from: g, reason: collision with root package name */
    public long f57108g;

    /* renamed from: i, reason: collision with root package name */
    public long f57110i;

    /* renamed from: j, reason: collision with root package name */
    public long f57111j;

    /* renamed from: k, reason: collision with root package name */
    public long f57112k;

    /* renamed from: l, reason: collision with root package name */
    public int f57113l;

    /* renamed from: m, reason: collision with root package name */
    public long f57114m;

    /* renamed from: e, reason: collision with root package name */
    public String f57106e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57109h = "";

    @Override // ql3.a
    public int g() {
        return 23613;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57105d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57106e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57107f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57108g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57109h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57110i);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f57111j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57112k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57113l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57114m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f57105d);
        stringBuffer.append("\r\nroomkey:0\r\nfeedid:");
        stringBuffer.append(this.f57106e);
        stringBuffer.append("\r\nfeedtype:");
        stringBuffer.append(this.f57107f);
        stringBuffer.append("\r\nis_individual:");
        stringBuffer.append(this.f57108g);
        stringBuffer.append("\r\ntousername:");
        stringBuffer.append(this.f57109h);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f57110i);
        stringBuffer.append("\r\nplayScene:0\r\nis_callkit:0\r\nplayDuration:");
        stringBuffer.append(this.f57111j);
        stringBuffer.append("\r\nroom_key:");
        stringBuffer.append(this.f57112k);
        stringBuffer.append("\r\nis_mute:");
        stringBuffer.append(this.f57113l);
        stringBuffer.append("\r\nis_vibrate:");
        stringBuffer.append(this.f57114m);
        return stringBuffer.toString();
    }
}
