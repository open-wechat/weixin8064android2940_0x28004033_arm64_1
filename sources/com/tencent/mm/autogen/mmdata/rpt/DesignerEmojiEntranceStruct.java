package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class DesignerEmojiEntranceStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f53048g;

    /* renamed from: k, reason: collision with root package name */
    public long f53052k;

    /* renamed from: d, reason: collision with root package name */
    public long f53045d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f53046e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f53047f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53049h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53050i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53051j = "";

    @Override // ql3.a
    public int g() {
        return 12875;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53045d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53046e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53047f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53048g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53049h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53050i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53051j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53052k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f53045d);
        stringBuffer.append("\r\nDesignerUin:0\r\nSetID:");
        stringBuffer.append(this.f53046e);
        stringBuffer.append("\r\nSetName:");
        stringBuffer.append(this.f53047f);
        stringBuffer.append("\r\nentrance_scene:");
        stringBuffer.append(this.f53048g);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53049h);
        stringBuffer.append("\r\nmd5:");
        stringBuffer.append(this.f53050i);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f53051j);
        stringBuffer.append("\r\npage:");
        stringBuffer.append(this.f53052k);
        return stringBuffer.toString();
    }
}
