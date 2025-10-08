package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ErrorMsgInfoStruct extends a {

    /* renamed from: d */
    public long f53338d;

    /* renamed from: e */
    public long f53339e;

    /* renamed from: g */
    public long f53341g;

    /* renamed from: i */
    public long f53343i;

    /* renamed from: j */
    public long f53344j;

    /* renamed from: k */
    public long f53345k;

    /* renamed from: f */
    public String f53340f = "";

    /* renamed from: h */
    public String f53342h = "";

    /* renamed from: l */
    public String f53346l = "";

    /* renamed from: m */
    public String f53347m = "";

    /* renamed from: n */
    public String f53348n = "";

    @Override // ql3.a
    public int g() {
        return 25996;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53338d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53339e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53340f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53341g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53342h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53343i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53344j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53345k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53346l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53347m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53348n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MsgCount:");
        stringBuffer.append(this.f53338d);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f53339e);
        stringBuffer.append("\r\nLastMsgId:");
        stringBuffer.append(this.f53340f);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f53341g);
        stringBuffer.append("\r\nMsgCreateTime:");
        stringBuffer.append(this.f53342h);
        stringBuffer.append("\r\nIntArg1:");
        stringBuffer.append(this.f53343i);
        stringBuffer.append("\r\nIntArg2:");
        stringBuffer.append(this.f53344j);
        stringBuffer.append("\r\nIntArg3:");
        stringBuffer.append(this.f53345k);
        stringBuffer.append("\r\nStrArg1:");
        stringBuffer.append(this.f53346l);
        stringBuffer.append("\r\nStrArg2:");
        stringBuffer.append(this.f53347m);
        stringBuffer.append("\r\nStrArg3:");
        stringBuffer.append(this.f53348n);
        return stringBuffer.toString();
    }

    public ErrorMsgInfoStruct p(String str) {
        this.f53340f = b("LastMsgId", str, true);
        return this;
    }

    public ErrorMsgInfoStruct q(String str) {
        this.f53342h = b("MsgCreateTime", str, true);
        return this;
    }

    public ErrorMsgInfoStruct r(String str) {
        this.f53346l = b("StrArg1", str, true);
        return this;
    }

    public ErrorMsgInfoStruct s(String str) {
        this.f53347m = b("StrArg2", str, true);
        return this;
    }

    public ErrorMsgInfoStruct t(String str) {
        this.f53348n = b("StrArg3", str, true);
        return this;
    }
}
