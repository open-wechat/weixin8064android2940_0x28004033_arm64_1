package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WC_MOMENTS_INPUT_ARER_LOGStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f59268d;

    /* renamed from: h, reason: collision with root package name */
    public int f59272h;

    /* renamed from: i, reason: collision with root package name */
    public int f59273i;

    /* renamed from: j, reason: collision with root package name */
    public int f59274j;

    /* renamed from: l, reason: collision with root package name */
    public int f59276l;

    /* renamed from: e, reason: collision with root package name */
    public String f59269e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59270f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59271g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59275k = "";

    @Override // ql3.a
    public int g() {
        return 27790;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59268d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59269e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59270f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59271g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59272h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59273i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59274j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59275k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59276l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("contextType:");
        stringBuffer.append(this.f59268d);
        stringBuffer.append("\r\nsessionID:");
        stringBuffer.append(this.f59269e);
        stringBuffer.append("\r\nfeedID:");
        stringBuffer.append(this.f59270f);
        stringBuffer.append("\r\ncommentID:");
        stringBuffer.append(this.f59271g);
        stringBuffer.append("\r\nopResult:");
        stringBuffer.append(this.f59272h);
        stringBuffer.append("\r\nwordCount:");
        stringBuffer.append(this.f59273i);
        stringBuffer.append("\r\nlineCount:");
        stringBuffer.append(this.f59274j);
        stringBuffer.append("\r\ncontextScreenHeightRatio:");
        stringBuffer.append(this.f59275k);
        stringBuffer.append("\r\nwordLimiedToastCount:");
        stringBuffer.append(this.f59276l);
        return stringBuffer.toString();
    }
}
