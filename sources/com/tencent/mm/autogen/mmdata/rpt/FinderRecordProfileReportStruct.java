package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderRecordProfileReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54837d;

    /* renamed from: e, reason: collision with root package name */
    public long f54838e;

    /* renamed from: f, reason: collision with root package name */
    public int f54839f;

    /* renamed from: g, reason: collision with root package name */
    public long f54840g;

    /* renamed from: h, reason: collision with root package name */
    public long f54841h;

    /* renamed from: i, reason: collision with root package name */
    public long f54842i;

    /* renamed from: j, reason: collision with root package name */
    public long f54843j;

    /* renamed from: k, reason: collision with root package name */
    public long f54844k;

    /* renamed from: l, reason: collision with root package name */
    public long f54845l;

    /* renamed from: m, reason: collision with root package name */
    public long f54846m;

    /* renamed from: n, reason: collision with root package name */
    public int f54847n;

    @Override // ql3.a
    public int g() {
        return 23312;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54837d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54838e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54839f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54840g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54841h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54842i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54843j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54844k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54845l);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54846m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54847n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpenCameraCost:");
        stringBuffer.append(this.f54837d);
        stringBuffer.append("\r\nFirstFrameCost:");
        stringBuffer.append(this.f54838e);
        stringBuffer.append("\r\nIsCamera2:");
        stringBuffer.append(this.f54839f);
        stringBuffer.append("\r\nCreateRecorderCost:");
        stringBuffer.append(this.f54840g);
        stringBuffer.append("\r\nStopRecorderCost:");
        stringBuffer.append(this.f54841h);
        stringBuffer.append("\r\nRenderFps:");
        stringBuffer.append(this.f54842i);
        stringBuffer.append("\r\nRenderFrameCost:");
        stringBuffer.append(this.f54843j);
        stringBuffer.append("\r\nEffectInitCost:");
        stringBuffer.append(this.f54844k);
        stringBuffer.append("\r\nEffectTrackCost:");
        stringBuffer.append(this.f54845l);
        stringBuffer.append("\r\nEffectRenderCost:0\r\nEffectErrCode:");
        stringBuffer.append(this.f54846m);
        stringBuffer.append("\r\nNextStep:");
        stringBuffer.append(this.f54847n);
        return stringBuffer.toString();
    }
}
