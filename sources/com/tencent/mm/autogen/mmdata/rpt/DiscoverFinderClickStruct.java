package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class DiscoverFinderClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53088d;

    /* renamed from: e, reason: collision with root package name */
    public long f53089e;

    /* renamed from: f, reason: collision with root package name */
    public long f53090f;

    /* renamed from: g, reason: collision with root package name */
    public long f53091g;

    /* renamed from: h, reason: collision with root package name */
    public long f53092h;

    /* renamed from: i, reason: collision with root package name */
    public long f53093i;

    /* renamed from: j, reason: collision with root package name */
    public long f53094j;

    /* renamed from: k, reason: collision with root package name */
    public long f53095k;

    /* renamed from: l, reason: collision with root package name */
    public String f53096l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53097m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53098n = "";

    /* renamed from: o, reason: collision with root package name */
    public long f53099o;

    @Override // ql3.a
    public int g() {
        return 19025;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53088d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53089e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53090f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53091g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53092h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53093i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53094j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53095k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53096l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53097m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53098n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53099o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReddotFlag:");
        stringBuffer.append(this.f53088d);
        stringBuffer.append("\r\nHasLocation:");
        stringBuffer.append(this.f53089e);
        stringBuffer.append("\r\nHasLocationPermission:");
        stringBuffer.append(this.f53090f);
        stringBuffer.append("\r\nFollowInitPosition:");
        stringBuffer.append(this.f53091g);
        stringBuffer.append("\r\nFriendInitPosition:");
        stringBuffer.append(this.f53092h);
        stringBuffer.append("\r\nLBSInitPosition:");
        stringBuffer.append(this.f53093i);
        stringBuffer.append("\r\nHotInitPosition:");
        stringBuffer.append(this.f53094j);
        stringBuffer.append("\r\nEnterTab:");
        stringBuffer.append(this.f53095k);
        stringBuffer.append("\r\nEnterRedDotId:");
        stringBuffer.append(this.f53096l);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53097m);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f53098n);
        stringBuffer.append("\r\nAutoRefresh:");
        stringBuffer.append(this.f53099o);
        return stringBuffer.toString();
    }
}
