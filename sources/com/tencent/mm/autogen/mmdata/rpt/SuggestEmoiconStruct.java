package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class SuggestEmoiconStruct extends a {

    /* renamed from: n, reason: collision with root package name */
    public long f58087n;

    /* renamed from: o, reason: collision with root package name */
    public long f58088o;

    /* renamed from: s, reason: collision with root package name */
    public long f58092s;

    /* renamed from: d, reason: collision with root package name */
    public long f58077d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f58078e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f58079f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f58080g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f58081h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f58082i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f58083j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f58084k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f58085l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f58086m = "";

    /* renamed from: p, reason: collision with root package name */
    public String f58089p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f58090q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f58091r = "";

    @Override // ql3.a
    public int g() {
        return 10994;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58077d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58078e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58079f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58080g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58081h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58082i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58083j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58084k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58085l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58086m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58087n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58088o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58089p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58090q);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58091r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58092s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f58077d);
        stringBuffer.append("\r\nWord:");
        stringBuffer.append(this.f58078e);
        stringBuffer.append("\r\nExpId:");
        stringBuffer.append(this.f58079f);
        stringBuffer.append("\r\nPosition:");
        stringBuffer.append(this.f58080g);
        stringBuffer.append("\r\nmd5:");
        stringBuffer.append(this.f58081h);
        stringBuffer.append("\r\nTotalCount:");
        stringBuffer.append(this.f58082i);
        stringBuffer.append("\r\nIndex:");
        stringBuffer.append(this.f58083j);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f58084k);
        stringBuffer.append("\r\nIsLocal:0\r\nIsLocalSearch:");
        stringBuffer.append(this.f58085l);
        stringBuffer.append("\r\nWordVersion:");
        stringBuffer.append(this.f58086m);
        stringBuffer.append("\r\nWordType:");
        stringBuffer.append(this.f58087n);
        stringBuffer.append("\r\nWordSize:");
        stringBuffer.append(this.f58088o);
        stringBuffer.append("\r\nRecSessionId:");
        stringBuffer.append(this.f58089p);
        stringBuffer.append("\r\nChatId:");
        stringBuffer.append(this.f58090q);
        stringBuffer.append("\r\nEmojiType:0\r\nmd5Type:");
        stringBuffer.append(this.f58091r);
        stringBuffer.append("\r\nClickTime:");
        stringBuffer.append(this.f58092s);
        return stringBuffer.toString();
    }
}
