package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderBulletPostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53736d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53737e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53738f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f53739g;

    /* renamed from: h, reason: collision with root package name */
    public long f53740h;

    /* renamed from: i, reason: collision with root package name */
    public long f53741i;

    /* renamed from: j, reason: collision with root package name */
    public int f53742j;

    /* renamed from: k, reason: collision with root package name */
    public int f53743k;

    /* renamed from: l, reason: collision with root package name */
    public int f53744l;

    @Override // ql3.a
    public int g() {
        return 26131;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53736d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53737e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53738f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53739g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53740h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53741i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53742j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53743k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53744l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("bs_id:");
        stringBuffer.append(this.f53736d);
        stringBuffer.append("\r\nfeed_id:");
        stringBuffer.append(this.f53737e);
        stringBuffer.append("\r\nbs_content:");
        stringBuffer.append(this.f53738f);
        stringBuffer.append("\r\nbs_status:");
        stringBuffer.append(this.f53739g);
        stringBuffer.append("\r\nbs_createtime:");
        stringBuffer.append(this.f53740h);
        stringBuffer.append("\r\npost_play_sec:");
        stringBuffer.append(this.f53741i);
        stringBuffer.append("\r\nscreen_type:");
        stringBuffer.append(this.f53742j);
        stringBuffer.append("\r\nbs_type:");
        stringBuffer.append(this.f53743k);
        stringBuffer.append("\r\npost_play_times:");
        stringBuffer.append(this.f53744l);
        return stringBuffer.toString();
    }
}
