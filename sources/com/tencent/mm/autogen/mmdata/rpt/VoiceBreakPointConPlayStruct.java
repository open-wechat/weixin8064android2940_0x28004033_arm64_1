package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class VoiceBreakPointConPlayStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58761d;

    /* renamed from: e, reason: collision with root package name */
    public long f58762e;

    /* renamed from: f, reason: collision with root package name */
    public String f58763f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58764g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f58765h;

    /* renamed from: i, reason: collision with root package name */
    public long f58766i;

    /* renamed from: j, reason: collision with root package name */
    public long f58767j;

    @Override // ql3.a
    public int g() {
        return 25041;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58761d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58762e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58763f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58764g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58765h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58766i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58767j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f58761d);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f58762e);
        stringBuffer.append("\r\nActionResult:");
        stringBuffer.append(this.f58763f);
        stringBuffer.append("\r\nVoiceId:");
        stringBuffer.append(this.f58764g);
        stringBuffer.append("\r\nTotalTime:");
        stringBuffer.append(this.f58765h);
        stringBuffer.append("\r\nStopReason:");
        stringBuffer.append(this.f58766i);
        stringBuffer.append("\r\nPlayTime:");
        stringBuffer.append(this.f58767j);
        return stringBuffer.toString();
    }
}
