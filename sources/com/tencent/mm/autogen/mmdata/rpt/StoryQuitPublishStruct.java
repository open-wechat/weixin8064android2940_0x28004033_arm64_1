package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class StoryQuitPublishStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58023d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f58024e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58025f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58026g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58027h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58028i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f58029j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f58030k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f58031l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f58032m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f58033n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f58034o = "";

    /* renamed from: p, reason: collision with root package name */
    public long f58035p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f58036q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f58037r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f58038s = 2;

    /* renamed from: t, reason: collision with root package name */
    public long f58039t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f58040u = 0;

    @Override // ql3.a
    public int g() {
        return 16639;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58023d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58024e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58025f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58026g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58027h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58028i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58029j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58030k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58031l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58032m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58033n);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58034o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58035p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58036q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58037r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58038s);
        stringBuffer.append(",");
        stringBuffer.append(this.f58039t);
        stringBuffer.append(",");
        stringBuffer.append(this.f58040u);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("NetType:");
        stringBuffer.append(this.f58023d);
        stringBuffer.append("\r\nPublishObjectId:");
        stringBuffer.append(this.f58024e);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f58025f);
        stringBuffer.append("\r\nEnterTime:");
        stringBuffer.append(this.f58026g);
        stringBuffer.append("\r\nQuitTime:");
        stringBuffer.append(this.f58027h);
        stringBuffer.append("\r\nHasRecordVideo:");
        stringBuffer.append(this.f58028i);
        stringBuffer.append("\r\nHasEnterAllbum:");
        stringBuffer.append(this.f58029j);
        stringBuffer.append("\r\nEmojiWidgetCount:");
        stringBuffer.append(this.f58030k);
        stringBuffer.append("\r\nTextWidgetCount:");
        stringBuffer.append(this.f58031l);
        stringBuffer.append("\r\nisAddMusic:");
        stringBuffer.append(this.f58032m);
        stringBuffer.append("\r\nisAddPosition:");
        stringBuffer.append(this.f58033n);
        stringBuffer.append("\r\nActionTrace:0\r\nNewActionTrace:");
        stringBuffer.append(this.f58034o);
        stringBuffer.append("\r\nVideoObjectId:");
        stringBuffer.append(this.f58035p);
        stringBuffer.append("\r\nIsClickSearchMusic:");
        stringBuffer.append(this.f58036q);
        stringBuffer.append("\r\nIsPublicTimeLine:");
        stringBuffer.append(this.f58037r);
        stringBuffer.append("\r\nPublishVideoType:");
        stringBuffer.append(this.f58038s);
        stringBuffer.append("\r\nPhotoCount:");
        stringBuffer.append(this.f58039t);
        stringBuffer.append("\r\nIsAddTextIntro:");
        stringBuffer.append(this.f58040u);
        stringBuffer.append("\r\nAddTextIntroWordCount:0");
        return stringBuffer.toString();
    }
}
