package com.tencent.mm.autogen.mmdata.rpt;

import fl.g;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppFileSystemTempFileSingleAllocStatStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public g f59364f;

    /* renamed from: d, reason: collision with root package name */
    public String f59362d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f59363e = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59365g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59366h = 0;

    @Override // ql3.a
    public int g() {
        return 17688;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59362d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59363e);
        stringBuffer.append(",");
        g gVar = this.f59364f;
        stringBuffer.append(gVar != null ? gVar.f230818d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59365g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59366h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59362d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59363e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59364f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59365g);
        stringBuffer.append("\r\nFileAllocSize:");
        stringBuffer.append(this.f59366h);
        return stringBuffer.toString();
    }
}
