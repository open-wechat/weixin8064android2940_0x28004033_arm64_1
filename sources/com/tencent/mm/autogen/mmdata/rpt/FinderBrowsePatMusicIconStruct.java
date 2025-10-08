package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderBrowsePatMusicIconStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53732d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f53733e;

    /* renamed from: f, reason: collision with root package name */
    public long f53734f;

    /* renamed from: g, reason: collision with root package name */
    public long f53735g;

    @Override // ql3.a
    public int g() {
        return 21345;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53732d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53733e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53734f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53735g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f53732d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f53733e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53734f);
        stringBuffer.append("\r\nFollowcount:");
        stringBuffer.append(this.f53735g);
        return stringBuffer.toString();
    }
}
