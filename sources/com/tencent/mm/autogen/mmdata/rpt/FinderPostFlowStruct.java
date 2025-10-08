package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderPostFlowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f54682d;

    /* renamed from: f, reason: collision with root package name */
    public int f54684f;

    /* renamed from: h, reason: collision with root package name */
    public int f54686h;

    /* renamed from: i, reason: collision with root package name */
    public int f54687i;

    /* renamed from: l, reason: collision with root package name */
    public int f54690l;

    /* renamed from: m, reason: collision with root package name */
    public int f54691m;

    /* renamed from: n, reason: collision with root package name */
    public int f54692n;

    /* renamed from: e, reason: collision with root package name */
    public String f54683e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54685g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54688j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54689k = "";

    @Override // ql3.a
    public int g() {
        return 23825;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54682d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54683e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54684f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54685g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54686h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54687i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54688j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54689k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54690l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54691m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54692n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InnerVersion:");
        stringBuffer.append(this.f54682d);
        stringBuffer.append("\r\nFlowId:");
        stringBuffer.append(this.f54683e);
        stringBuffer.append("\r\nStageId:");
        stringBuffer.append(this.f54684f);
        stringBuffer.append("\r\nStageName:");
        stringBuffer.append(this.f54685g);
        stringBuffer.append("\r\nSucc:");
        stringBuffer.append(this.f54686h);
        stringBuffer.append("\r\nKeyStage:");
        stringBuffer.append(this.f54687i);
        stringBuffer.append("\r\nMediaInfoJson:");
        stringBuffer.append(this.f54688j);
        stringBuffer.append("\r\nCustomInfoJson:");
        stringBuffer.append(this.f54689k);
        stringBuffer.append("\r\nMediaType:");
        stringBuffer.append(this.f54690l);
        stringBuffer.append("\r\nErrorType:");
        stringBuffer.append(this.f54691m);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f54692n);
        return stringBuffer.toString();
    }
}
