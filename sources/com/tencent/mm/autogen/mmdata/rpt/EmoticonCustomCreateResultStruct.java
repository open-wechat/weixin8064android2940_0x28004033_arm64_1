package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonCustomCreateResultStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53274d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f53275e;

    /* renamed from: f, reason: collision with root package name */
    public long f53276f;

    /* renamed from: g, reason: collision with root package name */
    public long f53277g;

    /* renamed from: h, reason: collision with root package name */
    public long f53278h;

    @Override // ql3.a
    public int g() {
        return 29611;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53274d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53275e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53276f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53277g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53278h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EditStickerSessionID:");
        stringBuffer.append(this.f53274d);
        stringBuffer.append("\r\nstatus:");
        stringBuffer.append(this.f53275e);
        stringBuffer.append("\r\nEditStickerSource:");
        stringBuffer.append(this.f53276f);
        stringBuffer.append("\r\nEditStickerType:");
        stringBuffer.append(this.f53277g);
        stringBuffer.append("\r\nEditFromScene:");
        stringBuffer.append(this.f53278h);
        return stringBuffer.toString();
    }
}
