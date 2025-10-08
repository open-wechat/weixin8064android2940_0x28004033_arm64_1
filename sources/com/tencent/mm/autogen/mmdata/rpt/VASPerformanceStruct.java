package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class VASPerformanceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58621d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58622e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f58623f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f58624g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58625h;

    /* renamed from: i, reason: collision with root package name */
    public long f58626i;

    /* renamed from: j, reason: collision with root package name */
    public long f58627j;

    @Override // ql3.a
    public int g() {
        return 24933;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58621d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58622e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58623f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58624g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58625h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58626i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58627j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SrcPageName:");
        stringBuffer.append(this.f58621d);
        stringBuffer.append("\r\nDestPageName:");
        stringBuffer.append(this.f58622e);
        stringBuffer.append("\r\nSrcPageType:");
        stringBuffer.append(this.f58623f);
        stringBuffer.append("\r\nDestPageType:");
        stringBuffer.append(this.f58624g);
        stringBuffer.append("\r\nStart2OnCreateCost:");
        stringBuffer.append(this.f58625h);
        stringBuffer.append("\r\nStart2AnimBeginCost:");
        stringBuffer.append(this.f58626i);
        stringBuffer.append("\r\nStart2AnimEndCost:");
        stringBuffer.append(this.f58627j);
        return stringBuffer.toString();
    }
}
