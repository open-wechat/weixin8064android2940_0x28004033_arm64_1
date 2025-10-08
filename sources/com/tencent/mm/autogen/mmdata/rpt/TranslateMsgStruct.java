package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class TranslateMsgStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f58429f;

    /* renamed from: i, reason: collision with root package name */
    public int f58432i;

    /* renamed from: j, reason: collision with root package name */
    public int f58433j;

    /* renamed from: k, reason: collision with root package name */
    public int f58434k;

    /* renamed from: d, reason: collision with root package name */
    public final String f58427d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58428e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58430g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58431h = "";

    /* renamed from: l, reason: collision with root package name */
    public String f58435l = "";

    @Override // ql3.a
    public int g() {
        return 23607;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58427d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58428e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58429f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58430g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58431h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58432i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58433j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58434k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58435l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f58427d);
        stringBuffer.append("\r\nTypeSessionId:");
        stringBuffer.append(this.f58428e);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f58429f);
        stringBuffer.append("\r\nButtonType:");
        stringBuffer.append(this.f58430g);
        stringBuffer.append("\r\nChatId:");
        stringBuffer.append(this.f58431h);
        stringBuffer.append("\r\nTypeLength:");
        stringBuffer.append(this.f58432i);
        stringBuffer.append("\r\nTransLength:");
        stringBuffer.append(this.f58433j);
        stringBuffer.append("\r\nSendLength:");
        stringBuffer.append(this.f58434k);
        stringBuffer.append("\r\nTargetLanguage:");
        stringBuffer.append(this.f58435l);
        return stringBuffer.toString();
    }

    public TranslateMsgStruct p(String str) {
        this.f58430g = b("ButtonType", str, true);
        return this;
    }

    public TranslateMsgStruct q(String str) {
        this.f58431h = b("ChatId", str, true);
        return this;
    }

    public TranslateMsgStruct r(String str) {
        this.f58428e = b("TypeSessionId", str, true);
        return this;
    }
}
