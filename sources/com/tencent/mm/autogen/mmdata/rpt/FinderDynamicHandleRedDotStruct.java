package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderDynamicHandleRedDotStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53856d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53857e = "";

    @Override // ql3.a
    public int g() {
        return 23585;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53856d);
        stringBuffer.append(",0,0,0,0,0,0,0,0,");
        stringBuffer.append(this.f53857e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TipsId:");
        stringBuffer.append(this.f53856d);
        stringBuffer.append("\r\nCtrlType:0\r\nLastExitFinderTimeMs:0\r\nNowMs:0\r\nAction:0\r\nDynamicTime:0\r\nDiffTime:0\r\nDropRedDotCount:0\r\nDeepReadCount:0\r\nConfigJson:");
        stringBuffer.append(this.f53857e);
        return stringBuffer.toString();
    }
}
