package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class ShareRoomHistoryRevokeStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57432e;

    /* renamed from: h, reason: collision with root package name */
    public long f57435h;

    /* renamed from: i, reason: collision with root package name */
    public long f57436i;

    /* renamed from: d, reason: collision with root package name */
    public String f57431d = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57433f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57434g = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57437j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f57438k = "";

    @Override // ql3.a
    public int g() {
        return 20542;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57431d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57432e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57433f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57434g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57435h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57436i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57437j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57438k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RoomId:");
        stringBuffer.append(this.f57431d);
        stringBuffer.append("\r\nOrigInvitedUV:");
        stringBuffer.append(this.f57432e);
        stringBuffer.append("\r\nAvailUV:");
        stringBuffer.append(this.f57433f);
        stringBuffer.append("\r\nOpt:");
        stringBuffer.append(this.f57434g);
        stringBuffer.append("\r\nToUV:");
        stringBuffer.append(this.f57435h);
        stringBuffer.append("\r\nFinalResult:");
        stringBuffer.append(this.f57436i);
        stringBuffer.append("\r\nHistoryID:");
        stringBuffer.append(this.f57437j);
        stringBuffer.append("\r\nToUsers:");
        stringBuffer.append(this.f57438k);
        return stringBuffer.toString();
    }
}
