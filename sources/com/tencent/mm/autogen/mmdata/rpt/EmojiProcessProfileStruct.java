package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmojiProcessProfileStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53245d;

    /* renamed from: e, reason: collision with root package name */
    public int f53246e;

    /* renamed from: f, reason: collision with root package name */
    public long f53247f;

    /* renamed from: g, reason: collision with root package name */
    public int f53248g;

    /* renamed from: h, reason: collision with root package name */
    public int f53249h;

    /* renamed from: i, reason: collision with root package name */
    public long f53250i;

    /* renamed from: j, reason: collision with root package name */
    public int f53251j;

    /* renamed from: k, reason: collision with root package name */
    public int f53252k;

    @Override // ql3.a
    public int g() {
        return 23817;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53245d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53246e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53247f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53248g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53249h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53250i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53251j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53252k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("HitCacheCount:");
        stringBuffer.append(this.f53245d);
        stringBuffer.append("\r\nProcessCount:");
        stringBuffer.append(this.f53246e);
        stringBuffer.append("\r\nProcessCost:");
        stringBuffer.append(this.f53247f);
        stringBuffer.append("\r\nProcessDecodeCount:");
        stringBuffer.append(this.f53248g);
        stringBuffer.append("\r\nCacheHitPercent:");
        stringBuffer.append(this.f53249h);
        stringBuffer.append("\r\nEmojiVersion:");
        stringBuffer.append(this.f53250i);
        stringBuffer.append("\r\nCurEmojiCacheCount:");
        stringBuffer.append(this.f53251j);
        stringBuffer.append("\r\nEmojiTextCount:");
        stringBuffer.append(this.f53252k);
        return stringBuffer.toString();
    }
}
