package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class EmojiInitProfileStruct extends a {

    /* renamed from: d */
    public long f53241d;

    /* renamed from: e */
    public int f53242e;

    /* renamed from: f */
    public long f53243f;

    /* renamed from: g */
    public int f53244g = 0;

    @Override // ql3.a
    public int g() {
        return 23818;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53241d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53242e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53243f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53244g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Version:");
        stringBuffer.append(this.f53241d);
        stringBuffer.append("\r\nEmojiCount:");
        stringBuffer.append(this.f53242e);
        stringBuffer.append("\r\nInitCost:");
        stringBuffer.append(this.f53243f);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f53244g);
        return stringBuffer.toString();
    }
}
