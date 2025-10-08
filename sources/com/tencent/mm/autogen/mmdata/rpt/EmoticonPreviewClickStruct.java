package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class EmoticonPreviewClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53296d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53297e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f53298f = "";

    @Override // ql3.a
    public int g() {
        return 25690;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53296d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53297e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53298f);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("md5:");
        stringBuffer.append(this.f53296d);
        stringBuffer.append("\r\npid:");
        stringBuffer.append(this.f53297e);
        stringBuffer.append("\r\nraw_md5:");
        stringBuffer.append(this.f53298f);
        stringBuffer.append("\r\nraw_md5_type:0\r\nmd5_type:0");
        return stringBuffer.toString();
    }
}
