package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class DesignerEmojiStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53053d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f53054e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f53055f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53056g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53057h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53058i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f53059j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f53060k = "";

    @Override // ql3.a
    public int g() {
        return 12787;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53053d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53054e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53055f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53056g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53057h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53058i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53059j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53060k);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f53053d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f53054e);
        stringBuffer.append("\r\nMD5Key:");
        stringBuffer.append(this.f53055f);
        stringBuffer.append("\r\nSearchID:");
        stringBuffer.append(this.f53056g);
        stringBuffer.append("\r\nDesignerId:");
        stringBuffer.append(this.f53057h);
        stringBuffer.append("\r\nPid:");
        stringBuffer.append(this.f53058i);
        stringBuffer.append("\r\nEmoticonScene:");
        stringBuffer.append(this.f53059j);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53060k);
        stringBuffer.append("\r\npage:0");
        return stringBuffer.toString();
    }
}
