package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class EmoticonDesignerProfileIPExposeNewStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53282d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53283e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f53284f;

    @Override // ql3.a
    public int g() {
        return 27615;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53282d);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f53283e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f53284f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f53282d);
        stringBuffer.append("\r\nifHasFinder:0\r\nipCnt:0\r\ndesUin:");
        stringBuffer.append(this.f53283e);
        stringBuffer.append("\r\nIPTabClick:0\r\nemotionTabClick:0\r\nemojiTabClick:");
        stringBuffer.append(this.f53284f);
        return stringBuffer.toString();
    }
}
