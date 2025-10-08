package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class RedDotFakeClickClearStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56970d;

    /* renamed from: e, reason: collision with root package name */
    public long f56971e;

    /* renamed from: f, reason: collision with root package name */
    public long f56972f;

    /* renamed from: i, reason: collision with root package name */
    public long f56975i;

    /* renamed from: l, reason: collision with root package name */
    public long f56978l;

    /* renamed from: g, reason: collision with root package name */
    public String f56973g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56974h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56976j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56977k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56979m = "";

    @Override // ql3.a
    public int g() {
        return 20951;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56970d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56971e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56972f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56973g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56974h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56975i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56976j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56977k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56978l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56979m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RedDotCtrlType:");
        stringBuffer.append(this.f56970d);
        stringBuffer.append("\r\nRedDotShowInfoType:");
        stringBuffer.append(this.f56971e);
        stringBuffer.append("\r\nRevokeState:");
        stringBuffer.append(this.f56972f);
        stringBuffer.append("\r\nRedDotTipsID:");
        stringBuffer.append(this.f56973g);
        stringBuffer.append("\r\nRedDotShowInfoPath:");
        stringBuffer.append(this.f56974h);
        stringBuffer.append("\r\nRevokeType:");
        stringBuffer.append(this.f56975i);
        stringBuffer.append("\r\nWhiteListReddotList:");
        stringBuffer.append(this.f56976j);
        stringBuffer.append("\r\nOverwriteRedDotTipsID:");
        stringBuffer.append(this.f56977k);
        stringBuffer.append("\r\nRedDotactiontimestamp:");
        stringBuffer.append(this.f56978l);
        stringBuffer.append("\r\nRedDotShowInfoExt:");
        stringBuffer.append(this.f56979m);
        return stringBuffer.toString();
    }
}
