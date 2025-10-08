package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class MultitalkScreenFunctionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56513d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f56514e;

    /* renamed from: f, reason: collision with root package name */
    public long f56515f;

    /* renamed from: g, reason: collision with root package name */
    public long f56516g;

    /* renamed from: h, reason: collision with root package name */
    public long f56517h;

    /* renamed from: i, reason: collision with root package name */
    public long f56518i;

    /* renamed from: j, reason: collision with root package name */
    public long f56519j;

    @Override // ql3.a
    public int g() {
        return 21344;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56513d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56514e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56515f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56516g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56517h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56518i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56519j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MultitalkGroupId:");
        stringBuffer.append(this.f56513d);
        stringBuffer.append("\r\nScreeningType:");
        stringBuffer.append(this.f56514e);
        stringBuffer.append("\r\nActiontype:");
        stringBuffer.append(this.f56515f);
        stringBuffer.append("\r\nUsertype:");
        stringBuffer.append(this.f56516g);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56517h);
        stringBuffer.append("\r\nroomid:");
        stringBuffer.append(this.f56518i);
        stringBuffer.append("\r\nroomkey:");
        stringBuffer.append(this.f56519j);
        return stringBuffer.toString();
    }
}
