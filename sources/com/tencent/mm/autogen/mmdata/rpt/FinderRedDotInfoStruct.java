package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderRedDotInfoStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f54859e;

    /* renamed from: f, reason: collision with root package name */
    public int f54860f;

    /* renamed from: h, reason: collision with root package name */
    public int f54862h;

    /* renamed from: d, reason: collision with root package name */
    public String f54858d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54861g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54863i = "";

    @Override // ql3.a
    public int g() {
        return 0;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54858d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54859e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54860f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54861g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54862h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54863i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TipsId:");
        stringBuffer.append(this.f54858d);
        stringBuffer.append("\r\nFinderSyncScene:");
        stringBuffer.append(this.f54859e);
        stringBuffer.append("\r\nCtrlType:");
        stringBuffer.append(this.f54860f);
        stringBuffer.append("\r\nPath:");
        stringBuffer.append(this.f54861g);
        stringBuffer.append("\r\nShowType:");
        stringBuffer.append(this.f54862h);
        stringBuffer.append("\r\nUrl:");
        stringBuffer.append(this.f54863i);
        return stringBuffer.toString();
    }
}
