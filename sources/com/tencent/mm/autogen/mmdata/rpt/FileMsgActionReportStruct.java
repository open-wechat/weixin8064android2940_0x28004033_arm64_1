package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FileMsgActionReportStruct extends a {

    /* renamed from: n, reason: collision with root package name */
    public long f53546n;

    /* renamed from: o, reason: collision with root package name */
    public long f53547o;

    /* renamed from: p, reason: collision with root package name */
    public long f53548p;

    /* renamed from: d, reason: collision with root package name */
    public String f53536d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f53537e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f53538f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f53539g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f53540h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f53541i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53542j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f53543k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f53544l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53545m = "";

    /* renamed from: q, reason: collision with root package name */
    public String f53549q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f53550r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f53551s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f53552t = "";

    @Override // ql3.a
    public int g() {
        return 14665;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53536d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53537e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53538f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53539g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53540h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53541i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53542j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53543k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53544l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53545m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53546n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53547o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53548p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53549q);
        stringBuffer.append(",");
        stringBuffer.append(this.f53550r);
        stringBuffer.append(",");
        stringBuffer.append(this.f53551s);
        stringBuffer.append(",");
        stringBuffer.append(this.f53552t);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FileId:");
        stringBuffer.append(this.f53536d);
        stringBuffer.append("\r\nFileType:");
        stringBuffer.append(this.f53537e);
        stringBuffer.append("\r\nFileSize:");
        stringBuffer.append(this.f53538f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f53539g);
        stringBuffer.append("\r\nTimeDiff:");
        stringBuffer.append(this.f53540h);
        stringBuffer.append("\r\nFileExt:");
        stringBuffer.append(this.f53541i);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f53542j);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53543k);
        stringBuffer.append("\r\nDataId:");
        stringBuffer.append(this.f53544l);
        stringBuffer.append("\r\nMsgSvrId:");
        stringBuffer.append(this.f53545m);
        stringBuffer.append("\r\nCreateTime:");
        stringBuffer.append(this.f53546n);
        stringBuffer.append("\r\nActionTime:");
        stringBuffer.append(this.f53547o);
        stringBuffer.append("\r\nlogVersion:");
        stringBuffer.append(this.f53548p);
        stringBuffer.append("\r\nSenderUsername:");
        stringBuffer.append(this.f53549q);
        stringBuffer.append("\r\nActionUsername:");
        stringBuffer.append(this.f53550r);
        stringBuffer.append("\r\nisThisDeviceUpload:");
        stringBuffer.append(this.f53551s);
        stringBuffer.append("\r\nFileName:");
        stringBuffer.append(this.f53552t);
        return stringBuffer.toString();
    }
}
