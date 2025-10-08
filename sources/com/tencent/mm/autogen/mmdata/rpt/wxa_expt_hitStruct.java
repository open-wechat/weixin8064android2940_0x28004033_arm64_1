package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class wxa_expt_hitStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f60320i;

    /* renamed from: d, reason: collision with root package name */
    public String f60315d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f60316e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f60317f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f60318g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60319h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f60321j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f60322k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f60323l = 0;

    @Override // ql3.a
    public int g() {
        return 21627;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60315d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60316e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60317f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60318g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60319h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60320i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60321j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60322k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60323l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f60315d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f60316e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f60317f);
        stringBuffer.append("\r\nlibVersion:");
        stringBuffer.append(this.f60318g);
        stringBuffer.append("\r\nlibUpdateTime:");
        stringBuffer.append(this.f60319h);
        stringBuffer.append("\r\nexptGroupId:");
        stringBuffer.append(this.f60320i);
        stringBuffer.append("\r\nexptParam:");
        stringBuffer.append(this.f60321j);
        stringBuffer.append("\r\nHitSrcType:");
        stringBuffer.append(this.f60322k);
        stringBuffer.append("\r\nAppUin:0\r\nJsDataType:");
        stringBuffer.append(this.f60323l);
        return stringBuffer.toString();
    }
}
