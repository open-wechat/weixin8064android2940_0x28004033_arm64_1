package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveNearbyStartLiveLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54353d;

    /* renamed from: e, reason: collision with root package name */
    public long f54354e;

    /* renamed from: f, reason: collision with root package name */
    public long f54355f;

    /* renamed from: g, reason: collision with root package name */
    public String f54356g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54357h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54358i = "";

    @Override // ql3.a
    public int g() {
        return 21631;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54353d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54354e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54355f);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f54356g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54357h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54358i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PageType:");
        stringBuffer.append(this.f54353d);
        stringBuffer.append("\r\nActionTS:");
        stringBuffer.append(this.f54354e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f54355f);
        stringBuffer.append("\r\nClickid:0\r\nSessionId:0\r\nContextID:");
        stringBuffer.append(this.f54356g);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54357h);
        stringBuffer.append("\r\nSession_Id:");
        stringBuffer.append(this.f54358i);
        return stringBuffer.toString();
    }
}
