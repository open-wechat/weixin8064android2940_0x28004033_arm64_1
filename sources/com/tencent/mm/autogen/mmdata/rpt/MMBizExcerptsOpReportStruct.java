package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes12.dex */
public final class MMBizExcerptsOpReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55936d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55937e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55938f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55939g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55940h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f55941i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f55942j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f55943k = 0;

    @Override // ql3.a
    public int g() {
        return 28138;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55936d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55937e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55938f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55939g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55940h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55941i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55942j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55943k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizUin:");
        stringBuffer.append(this.f55936d);
        stringBuffer.append("\r\nAppMsgID:");
        stringBuffer.append(this.f55937e);
        stringBuffer.append("\r\nItemIdx:");
        stringBuffer.append(this.f55938f);
        stringBuffer.append("\r\nbeginOffset:");
        stringBuffer.append(this.f55939g);
        stringBuffer.append("\r\nendOffet:");
        stringBuffer.append(this.f55940h);
        stringBuffer.append("\r\ncontent_md5:");
        stringBuffer.append(this.f55941i);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f55942j);
        stringBuffer.append("\r\nopType:");
        stringBuffer.append(this.f55943k);
        return stringBuffer.toString();
    }
}
