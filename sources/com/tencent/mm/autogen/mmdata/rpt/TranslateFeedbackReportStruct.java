package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class TranslateFeedbackReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58417d;

    /* renamed from: e, reason: collision with root package name */
    public String f58418e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58419f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f58420g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f58421h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58422i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58423j = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f58424k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f58425l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f58426m = "";

    @Override // ql3.a
    public int g() {
        return 28185;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58417d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58418e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58419f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58420g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58421h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58422i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58423j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58424k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58425l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58426m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f58417d);
        stringBuffer.append("\r\nReason:0\r\nOrigImgFileId:");
        stringBuffer.append(this.f58418e);
        stringBuffer.append("\r\nOrigImgAesKey:");
        stringBuffer.append(this.f58419f);
        stringBuffer.append("\r\nDocImgFileId:");
        stringBuffer.append(this.f58420g);
        stringBuffer.append("\r\nDocImgAesKey:");
        stringBuffer.append(this.f58421h);
        stringBuffer.append("\r\nTransImgFileId:");
        stringBuffer.append(this.f58422i);
        stringBuffer.append("\r\nTransImgAesKey:");
        stringBuffer.append(this.f58423j);
        stringBuffer.append("\r\nOrigText:");
        stringBuffer.append(this.f58424k);
        stringBuffer.append("\r\nTransText:");
        stringBuffer.append(this.f58425l);
        stringBuffer.append("\r\nMoreInfo:");
        stringBuffer.append(this.f58426m);
        return stringBuffer.toString();
    }
}
