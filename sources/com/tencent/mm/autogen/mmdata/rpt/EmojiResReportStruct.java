package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmojiResReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53253d;

    /* renamed from: e, reason: collision with root package name */
    public long f53254e;

    /* renamed from: f, reason: collision with root package name */
    public int f53255f;

    /* renamed from: g, reason: collision with root package name */
    public int f53256g;

    /* renamed from: h, reason: collision with root package name */
    public int f53257h;

    /* renamed from: i, reason: collision with root package name */
    public int f53258i;

    /* renamed from: j, reason: collision with root package name */
    public int f53259j;

    @Override // ql3.a
    public int g() {
        return 21843;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53253d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53254e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53255f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53256g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53257h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53258i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53259j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("result:");
        stringBuffer.append(this.f53253d);
        stringBuffer.append("\r\nerrType:");
        stringBuffer.append(this.f53254e);
        stringBuffer.append("\r\nemojiCount:");
        stringBuffer.append(this.f53255f);
        stringBuffer.append("\r\noldVersion:");
        stringBuffer.append(this.f53256g);
        stringBuffer.append("\r\nnewVersion:");
        stringBuffer.append(this.f53257h);
        stringBuffer.append("\r\nsubType:");
        stringBuffer.append(this.f53258i);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f53259j);
        return stringBuffer.toString();
    }
}
