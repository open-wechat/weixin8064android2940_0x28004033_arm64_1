package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsCommentEmojiExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57575d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57576e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57577f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57578g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57579h = "";

    @Override // ql3.a
    public int g() {
        return 18670;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57575d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57576e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57577f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57578g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57579h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PublishId:");
        stringBuffer.append(this.f57575d);
        stringBuffer.append("\r\nCommentIdList:");
        stringBuffer.append(this.f57576e);
        stringBuffer.append("\r\nEmojiIdList:");
        stringBuffer.append(this.f57577f);
        stringBuffer.append("\r\nClickEmojiIconIdList:");
        stringBuffer.append(this.f57578g);
        stringBuffer.append("\r\nClickEmojiIdList:");
        stringBuffer.append(this.f57579h);
        return stringBuffer.toString();
    }
}
