package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class AppBrandTaskBar_CloseStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52537d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f52538e;

    /* renamed from: f, reason: collision with root package name */
    public long f52539f;

    /* renamed from: g, reason: collision with root package name */
    public long f52540g;

    /* renamed from: h, reason: collision with root package name */
    public long f52541h;

    /* renamed from: i, reason: collision with root package name */
    public long f52542i;

    @Override // ql3.a
    public int g() {
        return 21929;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52537d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52538e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52539f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52540g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52541h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52542i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("session_id:");
        stringBuffer.append(this.f52537d);
        stringBuffer.append("\r\naction_type:");
        stringBuffer.append(this.f52538e);
        stringBuffer.append("\r\nlive_duration:");
        stringBuffer.append(this.f52539f);
        stringBuffer.append("\r\npage_type:");
        stringBuffer.append(this.f52540g);
        stringBuffer.append("\r\npage:");
        stringBuffer.append(this.f52541h);
        stringBuffer.append("\r\nlive_duration_ms:");
        stringBuffer.append(this.f52542i);
        return stringBuffer.toString();
    }
}
