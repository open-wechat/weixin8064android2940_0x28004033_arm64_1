package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderClickPatMusicIconStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53798d;

    /* renamed from: e, reason: collision with root package name */
    public long f53799e;

    /* renamed from: f, reason: collision with root package name */
    public long f53800f;

    /* renamed from: g, reason: collision with root package name */
    public long f53801g;

    /* renamed from: h, reason: collision with root package name */
    public long f53802h;

    @Override // ql3.a
    public int g() {
        return 21077;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53798d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53799e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53800f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53801g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53802h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickTimestamps:");
        stringBuffer.append(this.f53798d);
        stringBuffer.append("\r\nClickType:");
        stringBuffer.append(this.f53799e);
        stringBuffer.append("\r\nOutcome:");
        stringBuffer.append(this.f53800f);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f53801g);
        stringBuffer.append("\r\nFollowcount:");
        stringBuffer.append(this.f53802h);
        return stringBuffer.toString();
    }
}
