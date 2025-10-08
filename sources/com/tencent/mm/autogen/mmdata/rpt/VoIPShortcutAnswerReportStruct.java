package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoIPShortcutAnswerReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58752d;

    /* renamed from: e, reason: collision with root package name */
    public long f58753e;

    /* renamed from: f, reason: collision with root package name */
    public int f58754f;

    /* renamed from: g, reason: collision with root package name */
    public int f58755g;

    /* renamed from: h, reason: collision with root package name */
    public int f58756h;

    /* renamed from: i, reason: collision with root package name */
    public int f58757i;

    @Override // ql3.a
    public int g() {
        return 28680;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58752d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58753e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58754f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58755g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58756h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58757i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomId:");
        stringBuffer.append(this.f58752d);
        stringBuffer.append("\r\nroomKey:");
        stringBuffer.append(this.f58753e);
        stringBuffer.append("\r\nroomType:");
        stringBuffer.append(this.f58754f);
        stringBuffer.append("\r\nenableShortcut:");
        stringBuffer.append(this.f58755g);
        stringBuffer.append("\r\nuseShortcut:");
        stringBuffer.append(this.f58756h);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f58757i);
        return stringBuffer.toString();
    }
}
