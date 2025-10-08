package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderEmptyChatStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53861d = "";

    @Override // ql3.a
    public int g() {
        return 20693;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f53861d);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("myAccountType:0\r\nfromCommentScene:0\r\nchatlistSessionid:");
        stringBuffer.append(this.f53861d);
        stringBuffer.append("\r\ndelSessionCount:0");
        return stringBuffer.toString();
    }
}
