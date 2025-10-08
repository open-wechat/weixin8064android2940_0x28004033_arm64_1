package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderPrefetchDataStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54781d;

    /* renamed from: e, reason: collision with root package name */
    public long f54782e;

    /* renamed from: f, reason: collision with root package name */
    public long f54783f;

    /* renamed from: g, reason: collision with root package name */
    public long f54784g;

    /* renamed from: h, reason: collision with root package name */
    public long f54785h;

    /* renamed from: i, reason: collision with root package name */
    public long f54786i;

    /* renamed from: j, reason: collision with root package name */
    public long f54787j;

    @Override // ql3.a
    public int g() {
        return 23105;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54781d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54782e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54783f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54784g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54785h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54786i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54787j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("pullType:");
        stringBuffer.append(this.f54781d);
        stringBuffer.append("\r\ncurTabType:");
        stringBuffer.append(this.f54782e);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f54783f);
        stringBuffer.append("\r\nabandonReasonType:");
        stringBuffer.append(this.f54784g);
        stringBuffer.append("\r\nprefetchWithRedDot:");
        stringBuffer.append(this.f54785h);
        stringBuffer.append("\r\nrejectPrefetchReasonType:");
        stringBuffer.append(this.f54786i);
        stringBuffer.append("\r\nlocalHasPrefetchData:");
        stringBuffer.append(this.f54787j);
        return stringBuffer.toString();
    }
}
