package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class TimelineTrashReEditStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58371d;

    /* renamed from: f, reason: collision with root package name */
    public long f58373f;

    /* renamed from: g, reason: collision with root package name */
    public long f58374g;

    /* renamed from: j, reason: collision with root package name */
    public long f58377j;

    /* renamed from: k, reason: collision with root package name */
    public long f58378k;

    /* renamed from: e, reason: collision with root package name */
    public String f58372e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58375h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58376i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f58379l = "";

    @Override // ql3.a
    public int g() {
        return 19750;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58371d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58372e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58373f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58374g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58375h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58376i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58377j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58378k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58379l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f58371d);
        stringBuffer.append("\r\nPublishId:");
        stringBuffer.append(this.f58372e);
        stringBuffer.append("\r\nLikeCnt:");
        stringBuffer.append(this.f58373f);
        stringBuffer.append("\r\nCommCnt:");
        stringBuffer.append(this.f58374g);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f58375h);
        stringBuffer.append("\r\nActionTimeStamp:");
        stringBuffer.append(this.f58376i);
        stringBuffer.append("\r\nNextAction:");
        stringBuffer.append(this.f58377j);
        stringBuffer.append("\r\nExposeCnt:");
        stringBuffer.append(this.f58378k);
        stringBuffer.append("\r\nNextPublishId:");
        stringBuffer.append(this.f58379l);
        return stringBuffer.toString();
    }

    public TimelineTrashReEditStruct p(String str) {
        this.f58379l = b("NextPublishId", str, true);
        return this;
    }
}
