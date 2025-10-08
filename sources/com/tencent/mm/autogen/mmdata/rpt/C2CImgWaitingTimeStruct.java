package com.tencent.mm.autogen.mmdata.rpt;

import fl.b;
import ql3.a;

/* loaded from: classes3.dex */
public final class C2CImgWaitingTimeStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public boolean f52771h;

    /* renamed from: n, reason: collision with root package name */
    public b f52777n;

    /* renamed from: d, reason: collision with root package name */
    public String f52767d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f52768e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f52769f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52770g = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f52772i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f52773j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f52774k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f52775l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f52776m = 0;

    @Override // ql3.a
    public int g() {
        return 15749;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52767d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52768e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52769f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52770g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52771h ? 1 : 0);
        stringBuffer.append(",");
        stringBuffer.append(this.f52772i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52773j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52774k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52775l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52776m);
        stringBuffer.append(",");
        b bVar = this.f52777n;
        stringBuffer.append(bVar != null ? bVar.f230761d : -1);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f52767d);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f52768e);
        stringBuffer.append("\r\nMsgSvrId:");
        stringBuffer.append(this.f52769f);
        stringBuffer.append("\r\nMsgCreateTime:");
        stringBuffer.append(this.f52770g);
        stringBuffer.append("\r\nIsHdImgBool:");
        stringBuffer.append(this.f52771h);
        stringBuffer.append("\r\nImgSize:");
        stringBuffer.append(this.f52772i);
        stringBuffer.append("\r\nImgWidth:");
        stringBuffer.append(this.f52773j);
        stringBuffer.append("\r\nImgHeight:");
        stringBuffer.append(this.f52774k);
        stringBuffer.append("\r\nStartDownloadTimeStampMs:");
        stringBuffer.append(this.f52775l);
        stringBuffer.append("\r\nFinishDownloadTimeStampMs:");
        stringBuffer.append(this.f52776m);
        stringBuffer.append("\r\nFinishCode:");
        stringBuffer.append(this.f52777n);
        return stringBuffer.toString();
    }
}
