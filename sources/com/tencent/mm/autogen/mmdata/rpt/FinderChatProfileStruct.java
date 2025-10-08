package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class FinderChatProfileStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f53773g;

    /* renamed from: j, reason: collision with root package name */
    public long f53776j;

    /* renamed from: k, reason: collision with root package name */
    public long f53777k;

    /* renamed from: l, reason: collision with root package name */
    public long f53778l;

    /* renamed from: m, reason: collision with root package name */
    public long f53779m;

    /* renamed from: d, reason: collision with root package name */
    public String f53770d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53771e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53772f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53774h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53775i = "";

    @Override // ql3.a
    public int g() {
        return 20692;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53770d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53771e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53772f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53773g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53774h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53775i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53776j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53777k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53778l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53779m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f53770d);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f53771e);
        stringBuffer.append("\r\nchatSessionid:");
        stringBuffer.append(this.f53772f);
        stringBuffer.append("\r\nmyAccountType:");
        stringBuffer.append(this.f53773g);
        stringBuffer.append("\r\nchatName:");
        stringBuffer.append(this.f53774h);
        stringBuffer.append("\r\ntalkerUsername:");
        stringBuffer.append(this.f53775i);
        stringBuffer.append("\r\nRejectMsgStatus:");
        stringBuffer.append(this.f53776j);
        stringBuffer.append("\r\nopenChatInfoCount:");
        stringBuffer.append(this.f53777k);
        stringBuffer.append("\r\nclearMsgHistoryClickCount:");
        stringBuffer.append(this.f53778l);
        stringBuffer.append("\r\ncomplianClickCount:");
        stringBuffer.append(this.f53779m);
        return stringBuffer.toString();
    }
}
