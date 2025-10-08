package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderMultiTaskGuideShowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54607d;

    /* renamed from: e, reason: collision with root package name */
    public long f54608e;

    /* renamed from: f, reason: collision with root package name */
    public long f54609f;

    @Override // ql3.a
    public int g() {
        return 23863;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54607d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54608e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54609f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ExpoFrom:");
        stringBuffer.append(this.f54607d);
        stringBuffer.append("\r\nExitType:");
        stringBuffer.append(this.f54608e);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f54609f);
        return stringBuffer.toString();
    }
}
