package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class VoIP_ilink_msg_detailStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58758d;

    /* renamed from: e, reason: collision with root package name */
    public long f58759e;

    /* renamed from: f, reason: collision with root package name */
    public long f58760f;

    @Override // ql3.a
    public int g() {
        return 29346;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58758d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58759e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58760f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f58758d);
        stringBuffer.append("\r\nroomid:");
        stringBuffer.append(this.f58759e);
        stringBuffer.append("\r\nis_friend:");
        stringBuffer.append(this.f58760f);
        return stringBuffer.toString();
    }
}
