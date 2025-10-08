package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes12.dex */
public final class VideoBGMSearchStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58631d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f58632e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f58633f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f58634g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58635h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58636i = 0;

    @Override // ql3.a
    public int g() {
        return 17121;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f58631d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58632e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58633f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58634g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58635h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58636i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SearchID:0\r\nRecommentID:0\r\nQueryContent:");
        stringBuffer.append(this.f58631d);
        stringBuffer.append("\r\nFinishType:");
        stringBuffer.append(this.f58632e);
        stringBuffer.append("\r\nBehavior:");
        stringBuffer.append(this.f58633f);
        stringBuffer.append("\r\nMaxIndex:");
        stringBuffer.append(this.f58634g);
        stringBuffer.append("\r\nNewSearchID:");
        stringBuffer.append(this.f58635h);
        stringBuffer.append("\r\nNewRecommentID:");
        stringBuffer.append(this.f58636i);
        return stringBuffer.toString();
    }
}
