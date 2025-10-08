package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MvCardActionReportStruct extends a {

    /* renamed from: j, reason: collision with root package name */
    public long f56549j;

    /* renamed from: k, reason: collision with root package name */
    public long f56550k;

    /* renamed from: d, reason: collision with root package name */
    public String f56543d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56544e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56545f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56546g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56547h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56548i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56551l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56552m = "";

    @Override // ql3.a
    public int g() {
        return 22243;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56543d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56544e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56545f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56546g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56547h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56548i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56549j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56550k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56551l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56552m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f56543d);
        stringBuffer.append("\r\nSongName:");
        stringBuffer.append(this.f56544e);
        stringBuffer.append("\r\nSongId:");
        stringBuffer.append(this.f56545f);
        stringBuffer.append("\r\nWebUrl:");
        stringBuffer.append(this.f56546g);
        stringBuffer.append("\r\nDataUrl:");
        stringBuffer.append(this.f56547h);
        stringBuffer.append("\r\nSinger:");
        stringBuffer.append(this.f56548i);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f56549j);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56550k);
        stringBuffer.append("\r\nFromSourceId:");
        stringBuffer.append(this.f56551l);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f56552m);
        return stringBuffer.toString();
    }
}
