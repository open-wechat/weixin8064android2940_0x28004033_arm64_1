package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class CustomEmotionRecognitionSwitchStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53035d;

    /* renamed from: e, reason: collision with root package name */
    public long f53036e;

    /* renamed from: f, reason: collision with root package name */
    public long f53037f;

    @Override // ql3.a
    public int g() {
        return 25429;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53035d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53036e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53037f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f53035d);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f53036e);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f53037f);
        return stringBuffer.toString();
    }
}
