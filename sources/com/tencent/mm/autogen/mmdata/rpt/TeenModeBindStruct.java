package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class TeenModeBindStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58156d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58157e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58158f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f58159g = "";

    @Override // ql3.a
    public int g() {
        return 24415;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58156d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58157e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58158f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58159g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f58156d);
        stringBuffer.append("\r\nstepname:");
        stringBuffer.append(this.f58157e);
        stringBuffer.append("\r\nuserrole:");
        stringBuffer.append(this.f58158f);
        stringBuffer.append("\r\ntargetUsername:");
        stringBuffer.append(this.f58159g);
        return stringBuffer.toString();
    }
}
