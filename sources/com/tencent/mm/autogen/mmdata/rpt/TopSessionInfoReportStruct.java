package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class TopSessionInfoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58394d;

    /* renamed from: e, reason: collision with root package name */
    public long f58395e;

    /* renamed from: f, reason: collision with root package name */
    public long f58396f;

    /* renamed from: g, reason: collision with root package name */
    public long f58397g;

    /* renamed from: h, reason: collision with root package name */
    public long f58398h;

    /* renamed from: i, reason: collision with root package name */
    public long f58399i;

    /* renamed from: j, reason: collision with root package name */
    public long f58400j;

    /* renamed from: k, reason: collision with root package name */
    public long f58401k;

    /* renamed from: l, reason: collision with root package name */
    public long f58402l;

    @Override // ql3.a
    public int g() {
        return 23512;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58394d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58395e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58396f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58397g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58398h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58399i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58400j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58401k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58402l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SingleCount:");
        stringBuffer.append(this.f58394d);
        stringBuffer.append("\r\nGroupCount:");
        stringBuffer.append(this.f58395e);
        stringBuffer.append("\r\nServiceCount:");
        stringBuffer.append(this.f58396f);
        stringBuffer.append("\r\nRedChatTopCount:");
        stringBuffer.append(this.f58397g);
        stringBuffer.append("\r\nRedChatNoTopCount:");
        stringBuffer.append(this.f58398h);
        stringBuffer.append("\r\nOneScreenCount:");
        stringBuffer.append(this.f58399i);
        stringBuffer.append("\r\nLimitRate:");
        stringBuffer.append(this.f58400j);
        stringBuffer.append("\r\nSelfCount:");
        stringBuffer.append(this.f58401k);
        stringBuffer.append("\r\nFileHelperCount:");
        stringBuffer.append(this.f58402l);
        return stringBuffer.toString();
    }
}
