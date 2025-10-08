package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderProfileAtPersonStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54799d;

    /* renamed from: e, reason: collision with root package name */
    public final String f54800e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54801f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54802g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54803h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54804i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54805j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54806k = "";

    @Override // ql3.a
    public int g() {
        return 21172;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f54799d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54800e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54801f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54802g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54803h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54804i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54805j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54806k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ProfileUin:0\r\nActionType:");
        stringBuffer.append(this.f54799d);
        stringBuffer.append("\r\nAtText:");
        stringBuffer.append(this.f54800e);
        stringBuffer.append("\r\nIfClickSucess:0\r\nProfileUsername:");
        stringBuffer.append(this.f54801f);
        stringBuffer.append("\r\nProfileBizUin:");
        stringBuffer.append(this.f54802g);
        stringBuffer.append("\r\nExtInfo:");
        stringBuffer.append(this.f54803h);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f54804i);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f54805j);
        stringBuffer.append("\r\nEnterSourceInfo:");
        stringBuffer.append(this.f54806k);
        return stringBuffer.toString();
    }
}
