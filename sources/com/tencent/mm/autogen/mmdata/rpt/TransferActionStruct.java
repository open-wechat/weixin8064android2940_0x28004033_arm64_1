package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TransferActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58413d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58414e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58415f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f58416g = "";

    @Override // ql3.a
    public int g() {
        return 16440;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58413d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58414e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58415f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58416g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f58413d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58414e);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f58415f);
        stringBuffer.append("\r\nTransferId:");
        stringBuffer.append(this.f58416g);
        return stringBuffer.toString();
    }
}
