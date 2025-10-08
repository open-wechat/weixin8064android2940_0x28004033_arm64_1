package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class MegaVideoPopupActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56261d;

    /* renamed from: e, reason: collision with root package name */
    public long f56262e;

    /* renamed from: g, reason: collision with root package name */
    public long f56264g;

    /* renamed from: l, reason: collision with root package name */
    public long f56269l;

    /* renamed from: f, reason: collision with root package name */
    public String f56263f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56265h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56266i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56267j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56268k = "";

    @Override // ql3.a
    public int g() {
        return 21155;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56261d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56262e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56263f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56264g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56265h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56266i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56267j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56268k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56269l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpType:");
        stringBuffer.append(this.f56261d);
        stringBuffer.append("\r\nOpScene:");
        stringBuffer.append(this.f56262e);
        stringBuffer.append("\r\nMiniSessionId:");
        stringBuffer.append(this.f56263f);
        stringBuffer.append("\r\nTaskOrder:");
        stringBuffer.append(this.f56264g);
        stringBuffer.append("\r\nLongVideoId:");
        stringBuffer.append(this.f56265h);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56266i);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f56267j);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f56268k);
        stringBuffer.append("\r\nifPictureInPicture:");
        stringBuffer.append(this.f56269l);
        return stringBuffer.toString();
    }
}
