package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GroupLiveTipsBarUserActionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55548e;

    /* renamed from: g, reason: collision with root package name */
    public long f55550g;

    /* renamed from: h, reason: collision with root package name */
    public long f55551h;

    /* renamed from: i, reason: collision with root package name */
    public int f55552i;

    /* renamed from: d, reason: collision with root package name */
    public String f55547d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55549f = "";

    @Override // ql3.a
    public int g() {
        return 21876;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55547d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55548e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55549f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55550g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55551h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55552i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f55547d);
        stringBuffer.append("\r\nLivesCnt:");
        stringBuffer.append(this.f55548e);
        stringBuffer.append("\r\nActionToLiveId:");
        stringBuffer.append(this.f55549f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55550g);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f55551h);
        stringBuffer.append("\r\nIsReddotShining:");
        stringBuffer.append(this.f55552i);
        return stringBuffer.toString();
    }
}
