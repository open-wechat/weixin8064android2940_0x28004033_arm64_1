package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class MultiMediaEditResultStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56418f;

    /* renamed from: g, reason: collision with root package name */
    public long f56419g;

    /* renamed from: h, reason: collision with root package name */
    public long f56420h;

    /* renamed from: i, reason: collision with root package name */
    public long f56421i;

    /* renamed from: j, reason: collision with root package name */
    public long f56422j;

    /* renamed from: k, reason: collision with root package name */
    public long f56423k;

    /* renamed from: m, reason: collision with root package name */
    public long f56425m;

    /* renamed from: n, reason: collision with root package name */
    public long f56426n;

    /* renamed from: s, reason: collision with root package name */
    public long f56431s;

    /* renamed from: u, reason: collision with root package name */
    public long f56433u;

    /* renamed from: d, reason: collision with root package name */
    public String f56416d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56417e = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f56424l = "";

    /* renamed from: o, reason: collision with root package name */
    public String f56427o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f56428p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f56429q = "";

    /* renamed from: r, reason: collision with root package name */
    public int f56430r = -1;

    /* renamed from: t, reason: collision with root package name */
    public String f56432t = "";

    @Override // ql3.a
    public int g() {
        return 20741;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56416d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56417e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56418f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56419g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56420h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56421i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56422j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56423k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56424l);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56425m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56426n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56427o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56428p);
        stringBuffer.append(",");
        stringBuffer.append(this.f56429q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56430r);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56431s);
        stringBuffer.append(",");
        stringBuffer.append(this.f56432t);
        stringBuffer.append(",");
        stringBuffer.append(this.f56433u);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EditId:");
        stringBuffer.append(this.f56416d);
        stringBuffer.append("\r\nJsonInfo:");
        stringBuffer.append(this.f56417e);
        stringBuffer.append("\r\nVideoCount:");
        stringBuffer.append(this.f56418f);
        stringBuffer.append("\r\nImageCount:");
        stringBuffer.append(this.f56419g);
        stringBuffer.append("\r\nEditItemCount:");
        stringBuffer.append(this.f56420h);
        stringBuffer.append("\r\nAudioCount:");
        stringBuffer.append(this.f56421i);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56422j);
        stringBuffer.append("\r\nSourceType:");
        stringBuffer.append(this.f56423k);
        stringBuffer.append("\r\nTemplateId:");
        stringBuffer.append(this.f56424l);
        stringBuffer.append("\r\nTemplateResourceReady:0\r\nDownloadTemplateTimeMs:0\r\nIsEnableImageEnhancement:");
        stringBuffer.append(this.f56425m);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f56426n);
        stringBuffer.append("\r\nSeekTimeStr:");
        stringBuffer.append(this.f56427o);
        stringBuffer.append("\r\nUpdateCompositionTimeStr:");
        stringBuffer.append(this.f56428p);
        stringBuffer.append("\r\nVideoGOPStr:");
        stringBuffer.append(this.f56429q);
        stringBuffer.append("\r\nSendType:");
        stringBuffer.append(this.f56430r);
        stringBuffer.append("\r\nEditType:0\r\nAudioId:");
        stringBuffer.append(this.f56431s);
        stringBuffer.append("\r\nMusicFeedid:");
        stringBuffer.append(this.f56432t);
        stringBuffer.append("\r\nSoundTrackType:");
        stringBuffer.append(this.f56433u);
        return stringBuffer.toString();
    }
}
