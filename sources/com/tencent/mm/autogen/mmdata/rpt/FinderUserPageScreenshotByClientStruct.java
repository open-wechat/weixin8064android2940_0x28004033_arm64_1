package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderUserPageScreenshotByClientStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55133e;

    /* renamed from: f, reason: collision with root package name */
    public long f55134f;

    /* renamed from: d, reason: collision with root package name */
    public String f55132d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55135g = "";

    @Override // ql3.a
    public int g() {
        return 36194;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55132d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55133e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55134f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55135g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("finder_user_name:");
        stringBuffer.append(this.f55132d);
        stringBuffer.append("\r\ncomment_scene:");
        stringBuffer.append(this.f55133e);
        stringBuffer.append("\r\nenter_type:");
        stringBuffer.append(this.f55134f);
        stringBuffer.append("\r\nfeedid_list:");
        stringBuffer.append(this.f55135g);
        return stringBuffer.toString();
    }
}
