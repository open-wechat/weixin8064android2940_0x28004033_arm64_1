package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveAnchorFinishLiveStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55727d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55728e = "";

    @Override // ql3.a
    public int g() {
        return 19891;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55727d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55728e);
        stringBuffer.append(",0,0,0,0,0,0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:0\r\nroomid:");
        stringBuffer.append(this.f55727d);
        stringBuffer.append("\r\nliveid:0\r\ntopic:");
        stringBuffer.append(this.f55728e);
        stringBuffer.append("\r\nroomRole:0\r\nlastTime:0\r\naudienceCount:0\r\naudienceCountMax:0\r\ncommentCount:0\r\nheartCount:0\r\nconnectCount:0\r\nallowReplay:0\r\nroomCount:0\r\ncostTime:0");
        return stringBuffer.toString();
    }
}
