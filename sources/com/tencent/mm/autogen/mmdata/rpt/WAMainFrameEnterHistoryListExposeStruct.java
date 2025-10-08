package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAMainFrameEnterHistoryListExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59047d;

    /* renamed from: e, reason: collision with root package name */
    public long f59048e;

    /* renamed from: f, reason: collision with root package name */
    public long f59049f;

    /* renamed from: g, reason: collision with root package name */
    public long f59050g;

    /* renamed from: j, reason: collision with root package name */
    public long f59053j;

    /* renamed from: o, reason: collision with root package name */
    public long f59058o;

    /* renamed from: h, reason: collision with root package name */
    public String f59051h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59052i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59054k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59055l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59056m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f59057n = "";

    @Override // ql3.a
    public int g() {
        return 18094;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59047d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59048e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59049f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59050g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59051h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59052i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59053j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59054k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59055l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59056m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59057n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59058o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterListTimeStamp:");
        stringBuffer.append(this.f59047d);
        stringBuffer.append("\r\nLeaveListTimeStamp:");
        stringBuffer.append(this.f59048e);
        stringBuffer.append("\r\nLeaveListType:");
        stringBuffer.append(this.f59049f);
        stringBuffer.append("\r\nClickAppidIndex:");
        stringBuffer.append(this.f59050g);
        stringBuffer.append("\r\nClickAppid:");
        stringBuffer.append(this.f59051h);
        stringBuffer.append("\r\nClickAppidName:");
        stringBuffer.append(this.f59052i);
        stringBuffer.append("\r\nClickAppidIsStar:");
        stringBuffer.append(this.f59053j);
        stringBuffer.append("\r\nAppidFrom1And5:");
        stringBuffer.append(this.f59054k);
        stringBuffer.append("\r\nAppidFrom6And10:");
        stringBuffer.append(this.f59055l);
        stringBuffer.append("\r\nAppidFrom11And15:");
        stringBuffer.append(this.f59056m);
        stringBuffer.append("\r\nAppidFrom16And20:");
        stringBuffer.append(this.f59057n);
        stringBuffer.append("\r\nopenSession:");
        stringBuffer.append(this.f59058o);
        return stringBuffer.toString();
    }
}
