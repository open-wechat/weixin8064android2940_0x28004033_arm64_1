package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MegaVideoPopupGenerationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56270d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56271e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f56272f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f56273g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56274h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f56275i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f56276j = "";

    @Override // ql3.a
    public int g() {
        return 21154;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56270d);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56271e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56272f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56273g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56274h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56275i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56276j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickTimeStamp:");
        stringBuffer.append(this.f56270d);
        stringBuffer.append("\r\nGenerateType:0\r\nGenerateScene:0\r\nMiniSessionId:");
        stringBuffer.append(this.f56271e);
        stringBuffer.append("\r\nTaskOrder:0\r\nLongVideoId:");
        stringBuffer.append(this.f56272f);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56273g);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f56274h);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f56275i);
        stringBuffer.append("\r\nFeedid:");
        stringBuffer.append(this.f56276j);
        return stringBuffer.toString();
    }
}
