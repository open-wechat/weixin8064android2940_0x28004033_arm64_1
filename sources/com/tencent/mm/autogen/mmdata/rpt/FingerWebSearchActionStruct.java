package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FingerWebSearchActionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55254e;

    /* renamed from: f, reason: collision with root package name */
    public long f55255f;

    /* renamed from: g, reason: collision with root package name */
    public long f55256g;

    /* renamed from: l, reason: collision with root package name */
    public long f55261l;

    /* renamed from: n, reason: collision with root package name */
    public long f55263n;

    /* renamed from: o, reason: collision with root package name */
    public long f55264o;

    /* renamed from: p, reason: collision with root package name */
    public long f55265p;

    /* renamed from: s, reason: collision with root package name */
    public long f55268s;

    /* renamed from: t, reason: collision with root package name */
    public long f55269t;

    /* renamed from: d, reason: collision with root package name */
    public String f55253d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55257h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55258i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55259j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55260k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55262m = "";

    /* renamed from: q, reason: collision with root package name */
    public String f55266q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f55267r = "";

    @Override // ql3.a
    public int g() {
        return 20257;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55253d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55254e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55255f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55256g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55257h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55258i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55259j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55260k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55261l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55262m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55263n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55264o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55265p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55266q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55267r);
        stringBuffer.append(",");
        stringBuffer.append(this.f55268s);
        stringBuffer.append(",");
        stringBuffer.append(this.f55269t);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RequestId:");
        stringBuffer.append(this.f55253d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55254e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55255f);
        stringBuffer.append("\r\nHasReddot:");
        stringBuffer.append(this.f55256g);
        stringBuffer.append("\r\nHitWordList:");
        stringBuffer.append(this.f55257h);
        stringBuffer.append("\r\nHitWordVersion:");
        stringBuffer.append(this.f55258i);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f55259j);
        stringBuffer.append("\r\nMsgFromUsername:");
        stringBuffer.append(this.f55260k);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f55261l);
        stringBuffer.append("\r\nChatRoomID:");
        stringBuffer.append(this.f55262m);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f55263n);
        stringBuffer.append("\r\nMsgContentLength:");
        stringBuffer.append(this.f55264o);
        stringBuffer.append("\r\nSubScene:");
        stringBuffer.append(this.f55265p);
        stringBuffer.append("\r\nShowHitWord:");
        stringBuffer.append(this.f55266q);
        stringBuffer.append("\r\nMatchTypeList:");
        stringBuffer.append(this.f55267r);
        stringBuffer.append("\r\nMatchResult:");
        stringBuffer.append(this.f55268s);
        stringBuffer.append("\r\nPatternType:");
        stringBuffer.append(this.f55269t);
        return stringBuffer.toString();
    }
}
