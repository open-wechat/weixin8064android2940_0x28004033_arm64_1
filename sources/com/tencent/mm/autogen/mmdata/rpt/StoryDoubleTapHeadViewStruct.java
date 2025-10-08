package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryDoubleTapHeadViewStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57971d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57972e = 0;

    @Override // ql3.a
    public int g() {
        return 16659;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f57971d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57972e);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("NetType:0\r\nPreviewEnterScene:0\r\nSourceUserName:");
        stringBuffer.append(this.f57971d);
        stringBuffer.append("\r\nSourceContactType:");
        stringBuffer.append(this.f57972e);
        stringBuffer.append("\r\nHasUnreadStoryTips:0\r\nHasEnterPreview:0");
        return stringBuffer.toString();
    }
}
