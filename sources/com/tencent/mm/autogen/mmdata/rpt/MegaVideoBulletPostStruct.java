package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MegaVideoBulletPostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56249d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56250e = "";

    @Override // ql3.a
    public int g() {
        return 21150;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56249d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56250e);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f56249d);
        stringBuffer.append("\r\nLongVideoId:");
        stringBuffer.append(this.f56250e);
        stringBuffer.append("\r\nLongVideoDuration:0\r\nWordingCnt:0\r\nDurationPosition:0\r\nOutcome:0");
        return stringBuffer.toString();
    }
}
