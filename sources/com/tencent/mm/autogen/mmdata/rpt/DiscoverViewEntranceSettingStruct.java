package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class DiscoverViewEntranceSettingStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53106d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f53107e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f53108f;

    @Override // ql3.a
    public int g() {
        return 15185;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53106d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53107e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53108f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EntranceID:");
        stringBuffer.append(this.f53106d);
        stringBuffer.append("\r\nSettingEvent:");
        stringBuffer.append(this.f53107e);
        stringBuffer.append("\r\nsettingMethod:");
        stringBuffer.append(this.f53108f);
        return stringBuffer.toString();
    }
}
