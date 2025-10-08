package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderClickMentionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53789d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53790e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53791f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53792g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53793h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f53794i;

    /* renamed from: j, reason: collision with root package name */
    public long f53795j;

    /* renamed from: k, reason: collision with root package name */
    public long f53796k;

    /* renamed from: l, reason: collision with root package name */
    public long f53797l;

    @Override // ql3.a
    public int g() {
        return 19793;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53789d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53790e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53791f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53792g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53793h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53794i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53795j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53796k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53797l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FeedId:");
        stringBuffer.append(this.f53789d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53790e);
        stringBuffer.append("\r\nPosterUsername:");
        stringBuffer.append(this.f53791f);
        stringBuffer.append("\r\nViewerUsername:");
        stringBuffer.append(this.f53792g);
        stringBuffer.append("\r\nMentionedUsername:");
        stringBuffer.append(this.f53793h);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f53794i);
        stringBuffer.append("\r\nrecommendtype:");
        stringBuffer.append(this.f53795j);
        stringBuffer.append("\r\nlikecnt:");
        stringBuffer.append(this.f53796k);
        stringBuffer.append("\r\ncommcnt:");
        stringBuffer.append(this.f53797l);
        return stringBuffer.toString();
    }
}
