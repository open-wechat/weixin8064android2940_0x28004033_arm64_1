package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MultiTaskPageActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56482d;

    /* renamed from: e, reason: collision with root package name */
    public String f56483e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f56484f;

    /* renamed from: g, reason: collision with root package name */
    public long f56485g;

    /* renamed from: h, reason: collision with root package name */
    public long f56486h;

    /* renamed from: i, reason: collision with root package name */
    public long f56487i;

    /* renamed from: j, reason: collision with root package name */
    public long f56488j;

    /* renamed from: k, reason: collision with root package name */
    public long f56489k;

    @Override // ql3.a
    public int g() {
        return 21920;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56482d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56483e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56484f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56485g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56486h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56487i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56488j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56489k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f56482d);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f56483e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56484f);
        stringBuffer.append("\r\nUserAction:");
        stringBuffer.append(this.f56485g);
        stringBuffer.append("\r\nFullScreen:");
        stringBuffer.append(this.f56486h);
        stringBuffer.append("\r\nTaskCount:");
        stringBuffer.append(this.f56487i);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f56488j);
        stringBuffer.append("\r\nEnterChatting:");
        stringBuffer.append(this.f56489k);
        return stringBuffer.toString();
    }
}
