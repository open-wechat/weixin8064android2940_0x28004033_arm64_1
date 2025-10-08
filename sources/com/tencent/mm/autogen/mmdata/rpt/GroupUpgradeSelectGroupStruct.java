package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class GroupUpgradeSelectGroupStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55572d;

    /* renamed from: h, reason: collision with root package name */
    public long f55576h;

    /* renamed from: j, reason: collision with root package name */
    public long f55578j;

    /* renamed from: e, reason: collision with root package name */
    public long f55573e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55574f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55575g = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f55577i = "";

    @Override // ql3.a
    public int g() {
        return 19450;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55572d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55573e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55574f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55575g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55576h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55577i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55578j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RecomdCount:");
        stringBuffer.append(this.f55572d);
        stringBuffer.append("\r\nClickMore:");
        stringBuffer.append(this.f55573e);
        stringBuffer.append("\r\nRecomdSelect:");
        stringBuffer.append(this.f55574f);
        stringBuffer.append("\r\nOtherSelect:");
        stringBuffer.append(this.f55575g);
        stringBuffer.append("\r\nExitType:");
        stringBuffer.append(this.f55576h);
        stringBuffer.append("\r\nTicketId:");
        stringBuffer.append(this.f55577i);
        stringBuffer.append("\r\nOtherCount:");
        stringBuffer.append(this.f55578j);
        return stringBuffer.toString();
    }
}
