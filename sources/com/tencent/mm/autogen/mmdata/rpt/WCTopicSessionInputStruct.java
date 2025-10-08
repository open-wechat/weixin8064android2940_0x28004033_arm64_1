package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class WCTopicSessionInputStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59260d;

    /* renamed from: g, reason: collision with root package name */
    public long f59263g;

    /* renamed from: j, reason: collision with root package name */
    public long f59266j;

    /* renamed from: k, reason: collision with root package name */
    public long f59267k;

    /* renamed from: e, reason: collision with root package name */
    public String f59261e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59262f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59264h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59265i = "";

    @Override // ql3.a
    public int g() {
        return 21174;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59260d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59261e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59262f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59263g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59264h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59265i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59266j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59267k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterScene:");
        stringBuffer.append(this.f59260d);
        stringBuffer.append("\r\nEnterSceneId:");
        stringBuffer.append(this.f59261e);
        stringBuffer.append("\r\nRequestId:");
        stringBuffer.append(this.f59262f);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f59263g);
        stringBuffer.append("\r\nQueryKey:");
        stringBuffer.append(this.f59264h);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f59265i);
        stringBuffer.append("\r\nContentType:");
        stringBuffer.append(this.f59266j);
        stringBuffer.append("\r\nEventTimeStamp:");
        stringBuffer.append(this.f59267k);
        return stringBuffer.toString();
    }
}
