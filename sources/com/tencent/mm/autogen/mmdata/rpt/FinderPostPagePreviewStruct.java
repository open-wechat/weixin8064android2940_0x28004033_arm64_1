package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderPostPagePreviewStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54704d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54705e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f54706f;

    /* renamed from: g, reason: collision with root package name */
    public long f54707g;

    /* renamed from: h, reason: collision with root package name */
    public long f54708h;

    /* renamed from: i, reason: collision with root package name */
    public long f54709i;

    /* renamed from: j, reason: collision with root package name */
    public long f54710j;

    @Override // ql3.a
    public int g() {
        return 21640;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54704d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54705e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54706f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54707g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54708h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54709i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54710j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PostId:");
        stringBuffer.append(this.f54704d);
        stringBuffer.append("\r\nEditId:");
        stringBuffer.append(this.f54705e);
        stringBuffer.append("\r\nVideoSource:");
        stringBuffer.append(this.f54706f);
        stringBuffer.append("\r\nMediaType:0\r\nPicCnt:");
        stringBuffer.append(this.f54707g);
        stringBuffer.append("\r\nVideoLen:");
        stringBuffer.append(this.f54708h);
        stringBuffer.append("\r\nmediaViewType:");
        stringBuffer.append(this.f54709i);
        stringBuffer.append("\r\npreviewViewScene:");
        stringBuffer.append(this.f54710j);
        return stringBuffer.toString();
    }
}
