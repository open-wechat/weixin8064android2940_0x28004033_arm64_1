package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MultiTaskEduStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56457d;

    /* renamed from: e, reason: collision with root package name */
    public long f56458e;

    /* renamed from: f, reason: collision with root package name */
    public long f56459f;

    /* renamed from: g, reason: collision with root package name */
    public long f56460g;

    @Override // ql3.a
    public int g() {
        return 22591;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56457d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56458e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56459f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56460g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EduType:");
        stringBuffer.append(this.f56457d);
        stringBuffer.append("\r\nExitType:");
        stringBuffer.append(this.f56458e);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f56459f);
        stringBuffer.append("\r\nListEduType:");
        stringBuffer.append(this.f56460g);
        return stringBuffer.toString();
    }
}
