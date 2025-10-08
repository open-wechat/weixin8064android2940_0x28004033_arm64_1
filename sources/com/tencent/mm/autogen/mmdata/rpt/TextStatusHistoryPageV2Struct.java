package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TextStatusHistoryPageV2Struct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58281d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58282e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58283f;

    /* renamed from: g, reason: collision with root package name */
    public long f58284g;

    @Override // ql3.a
    public int g() {
        return 25117;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58281d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58282e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58283f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58284g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f58281d);
        stringBuffer.append("\r\nSceneSessionID:");
        stringBuffer.append(this.f58282e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58283f);
        stringBuffer.append("\r\nSceneStaytime:");
        stringBuffer.append(this.f58284g);
        return stringBuffer.toString();
    }
}
