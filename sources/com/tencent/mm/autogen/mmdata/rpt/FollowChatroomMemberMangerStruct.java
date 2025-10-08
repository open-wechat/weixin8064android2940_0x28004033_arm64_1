package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FollowChatroomMemberMangerStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55376e;

    /* renamed from: f, reason: collision with root package name */
    public long f55377f;

    /* renamed from: g, reason: collision with root package name */
    public int f55378g;

    /* renamed from: h, reason: collision with root package name */
    public int f55379h;

    /* renamed from: i, reason: collision with root package name */
    public int f55380i;

    /* renamed from: d, reason: collision with root package name */
    public String f55375d = "";

    /* renamed from: j, reason: collision with root package name */
    public int f55381j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f55382k = 0;

    @Override // ql3.a
    public int g() {
        return 20247;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55375d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55376e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55377f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55378g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55379h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55380i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55381j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55382k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55375d);
        stringBuffer.append("\r\nenterTime:");
        stringBuffer.append(this.f55376e);
        stringBuffer.append("\r\nexitTime:");
        stringBuffer.append(this.f55377f);
        stringBuffer.append("\r\nhasClickedPlus:");
        stringBuffer.append(this.f55378g);
        stringBuffer.append("\r\nhasClickedMinus:");
        stringBuffer.append(this.f55379h);
        stringBuffer.append("\r\nhasConfirmedChanges:");
        stringBuffer.append(this.f55380i);
        stringBuffer.append("\r\nenterFollowCount:");
        stringBuffer.append(this.f55381j);
        stringBuffer.append("\r\nexitFollowCount:");
        stringBuffer.append(this.f55382k);
        return stringBuffer.toString();
    }
}
