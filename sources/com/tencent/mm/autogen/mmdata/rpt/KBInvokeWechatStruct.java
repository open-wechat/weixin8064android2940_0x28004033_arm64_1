package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class KBInvokeWechatStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55699d;

    /* renamed from: l, reason: collision with root package name */
    public long f55707l;

    /* renamed from: e, reason: collision with root package name */
    public String f55700e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55701f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55702g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55703h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55704i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55705j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55706k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55708m = "";

    @Override // ql3.a
    public int g() {
        return 25573;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55699d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55700e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55701f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55702g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55703h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55704i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55705j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55706k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55707l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55708m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f55699d);
        stringBuffer.append("\r\nContentType:0\r\nContentTitle:");
        stringBuffer.append(this.f55700e);
        stringBuffer.append("\r\nAppID:");
        stringBuffer.append(this.f55701f);
        stringBuffer.append("\r\nSongID:");
        stringBuffer.append(this.f55702g);
        stringBuffer.append("\r\nEmojiMd5:");
        stringBuffer.append(this.f55703h);
        stringBuffer.append("\r\nEmojiProductID:");
        stringBuffer.append(this.f55704i);
        stringBuffer.append("\r\nSongName:");
        stringBuffer.append(this.f55705j);
        stringBuffer.append("\r\nToUsername:");
        stringBuffer.append(this.f55706k);
        stringBuffer.append("\r\nWXKBMessageType:");
        stringBuffer.append(this.f55707l);
        stringBuffer.append("\r\nimageUrl:");
        stringBuffer.append(this.f55708m);
        return stringBuffer.toString();
    }
}
