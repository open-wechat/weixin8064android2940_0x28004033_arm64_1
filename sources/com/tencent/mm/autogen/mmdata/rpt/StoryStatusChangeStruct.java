package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryStatusChangeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58059d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f58060e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58061f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58062g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58063h = 0;

    @Override // ql3.a
    public int g() {
        return 17090;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58059d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58060e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58061f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58062g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58063h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("StoryId:");
        stringBuffer.append(this.f58059d);
        stringBuffer.append("\r\nVideoType:");
        stringBuffer.append(this.f58060e);
        stringBuffer.append("\r\nPreviewEnterScene:");
        stringBuffer.append(this.f58061f);
        stringBuffer.append("\r\nProfileSource:");
        stringBuffer.append(this.f58062g);
        stringBuffer.append("\r\nIsAlbumStarButton:");
        stringBuffer.append(this.f58063h);
        return stringBuffer.toString();
    }
}
