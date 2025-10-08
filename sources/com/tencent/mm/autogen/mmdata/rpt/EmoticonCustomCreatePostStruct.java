package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class EmoticonCustomCreatePostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53272d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53273e = "";

    @Override // ql3.a
    public int g() {
        return 29612;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53272d);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f53273e);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EditStickerSessionID:");
        stringBuffer.append(this.f53272d);
        stringBuffer.append("\r\nstatus:0\r\nshowStickerInChannel:0\r\nStickerName:");
        stringBuffer.append(this.f53273e);
        stringBuffer.append("\r\nhalfScreen:0");
        return stringBuffer.toString();
    }
}
