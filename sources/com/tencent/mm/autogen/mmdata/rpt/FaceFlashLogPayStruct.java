package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FaceFlashLogPayStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53414d;

    /* renamed from: e, reason: collision with root package name */
    public long f53415e;

    /* renamed from: f, reason: collision with root package name */
    public long f53416f;

    /* renamed from: g, reason: collision with root package name */
    public int f53417g;

    /* renamed from: h, reason: collision with root package name */
    public int f53418h;

    /* renamed from: i, reason: collision with root package name */
    public int f53419i;

    /* renamed from: j, reason: collision with root package name */
    public int f53420j;

    /* renamed from: k, reason: collision with root package name */
    public long f53421k;

    /* renamed from: l, reason: collision with root package name */
    public long f53422l;

    /* renamed from: m, reason: collision with root package name */
    public long f53423m;

    /* renamed from: p, reason: collision with root package name */
    public int f53426p;

    /* renamed from: q, reason: collision with root package name */
    public int f53427q;

    /* renamed from: r, reason: collision with root package name */
    public int f53428r;

    /* renamed from: n, reason: collision with root package name */
    public String f53424n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53425o = "";

    /* renamed from: s, reason: collision with root package name */
    public int f53429s = -1;

    @Override // ql3.a
    public int g() {
        return 21131;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53414d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53415e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53416f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53417g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53418h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53419i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53420j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53421k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53422l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53423m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53424n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53425o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53426p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53427q);
        stringBuffer.append(",");
        stringBuffer.append(this.f53428r);
        stringBuffer.append(",");
        stringBuffer.append(this.f53429s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ResultCode:");
        stringBuffer.append(this.f53414d);
        stringBuffer.append("\r\nAliveType:");
        stringBuffer.append(this.f53415e);
        stringBuffer.append("\r\nFinalState:");
        stringBuffer.append(this.f53416f);
        stringBuffer.append("\r\nPrepareCgiErrorCode:");
        stringBuffer.append(this.f53417g);
        stringBuffer.append("\r\nConfigCgiErrorCode:");
        stringBuffer.append(this.f53418h);
        stringBuffer.append("\r\nCdnErrorCode:");
        stringBuffer.append(this.f53419i);
        stringBuffer.append("\r\nVerifyCgiErrorCode:");
        stringBuffer.append(this.f53420j);
        stringBuffer.append("\r\nCdnCost:");
        stringBuffer.append(this.f53421k);
        stringBuffer.append("\r\nLivenessCost:");
        stringBuffer.append(this.f53422l);
        stringBuffer.append("\r\nResetCount:");
        stringBuffer.append(this.f53423m);
        stringBuffer.append("\r\nStateRecord:");
        stringBuffer.append(this.f53424n);
        stringBuffer.append("\r\nAndroidStateRecord:");
        stringBuffer.append(this.f53425o);
        stringBuffer.append("\r\nFaceReset:");
        stringBuffer.append(this.f53426p);
        stringBuffer.append("\r\nFaceInterrupt:0\r\nVoiceOverState:");
        stringBuffer.append(this.f53427q);
        stringBuffer.append("\r\nFaceRecogTime:");
        stringBuffer.append(this.f53428r);
        stringBuffer.append("\r\nErrorType:");
        stringBuffer.append(this.f53429s);
        return stringBuffer.toString();
    }
}
