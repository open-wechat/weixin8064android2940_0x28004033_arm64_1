package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderSettingExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54976d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f54977e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f54978f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f54979g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f54980h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f54981i = "";

    @Override // ql3.a
    public int g() {
        return 20673;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54976d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54977e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54978f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54979g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54980h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54981i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("type:");
        stringBuffer.append(this.f54976d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f54977e);
        stringBuffer.append("\r\nhasReddot:");
        stringBuffer.append(this.f54978f);
        stringBuffer.append("\r\nfinderType:");
        stringBuffer.append(this.f54979g);
        stringBuffer.append("\r\nregion:");
        stringBuffer.append(this.f54980h);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f54981i);
        return stringBuffer.toString();
    }
}
