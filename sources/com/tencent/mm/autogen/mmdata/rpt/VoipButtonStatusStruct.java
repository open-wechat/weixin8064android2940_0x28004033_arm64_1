package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipButtonStatusStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58780d;

    /* renamed from: e, reason: collision with root package name */
    public long f58781e;

    /* renamed from: f, reason: collision with root package name */
    public long f58782f;

    /* renamed from: g, reason: collision with root package name */
    public long f58783g;

    /* renamed from: i, reason: collision with root package name */
    public long f58785i;

    /* renamed from: j, reason: collision with root package name */
    public long f58786j;

    /* renamed from: h, reason: collision with root package name */
    public String f58784h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f58787k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f58788l = "";

    @Override // ql3.a
    public int g() {
        return 26491;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58780d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58781e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58782f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58783g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58784h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58785i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58786j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58787k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58788l);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f58780d);
        stringBuffer.append("\r\nroomkey:");
        stringBuffer.append(this.f58781e);
        stringBuffer.append("\r\nroomtype:");
        stringBuffer.append(this.f58782f);
        stringBuffer.append("\r\nmemberidx:");
        stringBuffer.append(this.f58783g);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f58784h);
        stringBuffer.append("\r\noperatetime:");
        stringBuffer.append(this.f58785i);
        stringBuffer.append("\r\nstage:");
        stringBuffer.append(this.f58786j);
        stringBuffer.append("\r\naudio_session_port:");
        stringBuffer.append(this.f58787k);
        stringBuffer.append("\r\naction_res:");
        stringBuffer.append(this.f58788l);
        stringBuffer.append("\r\nvoip_entrance:0");
        return stringBuffer.toString();
    }

    public VoipButtonStatusStruct p(String str) {
        this.f58784h = b("action", str, true);
        return this;
    }

    public VoipButtonStatusStruct q(String str) {
        this.f58787k = b("audio_session_port", str, true);
        return this;
    }
}
