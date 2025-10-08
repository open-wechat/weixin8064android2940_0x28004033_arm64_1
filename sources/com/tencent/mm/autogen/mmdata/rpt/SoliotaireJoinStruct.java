package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SoliotaireJoinStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57892d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57893e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57894f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57895g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57896h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57897i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f57898j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57899k = "";

    @Override // ql3.a
    public int g() {
        return 18246;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57892d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57893e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57894f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57895g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57896h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57897i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57898j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57899k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57892d);
        stringBuffer.append("\r\nLaunchUserName:");
        stringBuffer.append(this.f57893e);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57894f);
        stringBuffer.append("\r\ndeleteCount:");
        stringBuffer.append(this.f57895g);
        stringBuffer.append("\r\naddCount:");
        stringBuffer.append(this.f57896h);
        stringBuffer.append("\r\nEditScene:");
        stringBuffer.append(this.f57897i);
        stringBuffer.append("\r\nIdentifier:");
        stringBuffer.append(this.f57898j);
        stringBuffer.append("\r\nPunctuation:");
        stringBuffer.append(this.f57899k);
        return stringBuffer.toString();
    }
}
