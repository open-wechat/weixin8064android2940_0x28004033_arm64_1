package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonClientLocalOcrResultStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53269d;

    /* renamed from: e, reason: collision with root package name */
    public long f53270e;

    /* renamed from: f, reason: collision with root package name */
    public long f53271f;

    @Override // ql3.a
    public int g() {
        return 27969;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53269d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53270e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53271f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("total_md5_cnt:");
        stringBuffer.append(this.f53269d);
        stringBuffer.append("\r\nrec_md5_cnt:");
        stringBuffer.append(this.f53270e);
        stringBuffer.append("\r\nresult_md5_cnt:");
        stringBuffer.append(this.f53271f);
        return stringBuffer.toString();
    }
}
