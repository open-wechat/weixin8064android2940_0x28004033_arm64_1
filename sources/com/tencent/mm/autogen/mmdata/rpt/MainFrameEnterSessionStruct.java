package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MainFrameEnterSessionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56226d;

    /* renamed from: e, reason: collision with root package name */
    public String f56227e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f56228f;

    /* renamed from: g, reason: collision with root package name */
    public long f56229g;

    /* renamed from: h, reason: collision with root package name */
    public long f56230h;

    /* renamed from: i, reason: collision with root package name */
    public long f56231i;

    /* renamed from: j, reason: collision with root package name */
    public long f56232j;

    /* renamed from: k, reason: collision with root package name */
    public long f56233k;

    /* renamed from: l, reason: collision with root package name */
    public long f56234l;

    /* renamed from: m, reason: collision with root package name */
    public long f56235m;

    @Override // ql3.a
    public int g() {
        return 23513;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56226d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56227e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56228f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56229g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56230h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56231i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56232j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56233k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56234l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56235m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatType:");
        stringBuffer.append(this.f56226d);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f56227e);
        stringBuffer.append("\r\ntopStatus:");
        stringBuffer.append(this.f56228f);
        stringBuffer.append("\r\ntopCount:");
        stringBuffer.append(this.f56229g);
        stringBuffer.append("\r\nclipStatus:");
        stringBuffer.append(this.f56230h);
        stringBuffer.append("\r\nrownumAbsolute:");
        stringBuffer.append(this.f56231i);
        stringBuffer.append("\r\nunreadCount:");
        stringBuffer.append(this.f56232j);
        stringBuffer.append("\r\nIsMute:");
        stringBuffer.append(this.f56233k);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f56234l);
        stringBuffer.append("\r\nCurrMainTabTs:");
        stringBuffer.append(this.f56235m);
        return stringBuffer.toString();
    }
}
