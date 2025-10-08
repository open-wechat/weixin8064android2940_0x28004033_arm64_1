package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class MagicCardRuntimeKVStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56210d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56211e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56212f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56213g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56214h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56215i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56216j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56217k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56218l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56219m = "";

    @Override // ql3.a
    public int g() {
        return 30450;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56210d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56211e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56212f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56213g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56214h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56215i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56216j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56217k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56218l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56219m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("bizType:");
        stringBuffer.append(this.f56210d);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f56211e);
        stringBuffer.append("\r\nsubType:");
        stringBuffer.append(this.f56212f);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f56213g);
        stringBuffer.append("\r\nbizName:");
        stringBuffer.append(this.f56214h);
        stringBuffer.append("\r\nframeSetRootPath:");
        stringBuffer.append(this.f56215i);
        stringBuffer.append("\r\nframeSetName:");
        stringBuffer.append(this.f56216j);
        stringBuffer.append("\r\nextInfoStr1:");
        stringBuffer.append(this.f56217k);
        stringBuffer.append("\r\nextInfoStr2:");
        stringBuffer.append(this.f56218l);
        stringBuffer.append("\r\nextInfoStr3:");
        stringBuffer.append(this.f56219m);
        return stringBuffer.toString();
    }
}
