package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class NewPoiDetailFinderStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56798d;

    /* renamed from: e, reason: collision with root package name */
    public long f56799e;

    /* renamed from: f, reason: collision with root package name */
    public long f56800f;

    /* renamed from: g, reason: collision with root package name */
    public long f56801g;

    /* renamed from: h, reason: collision with root package name */
    public String f56802h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56803i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56804j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56805k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f56806l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56807m = "";

    @Override // ql3.a
    public int g() {
        return 22116;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56798d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56799e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56800f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56801g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56802h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56803i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56804j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56805k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56806l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56807m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f56798d);
        stringBuffer.append("\r\nactionTS:");
        stringBuffer.append(this.f56799e);
        stringBuffer.append("\r\nduration:");
        stringBuffer.append(this.f56800f);
        stringBuffer.append("\r\nDynamicState:");
        stringBuffer.append(this.f56801g);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f56802h);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f56803i);
        stringBuffer.append("\r\nPOIID:");
        stringBuffer.append(this.f56804j);
        stringBuffer.append("\r\nPOIDetail:");
        stringBuffer.append(this.f56805k);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f56806l);
        stringBuffer.append("\r\nsourceid:");
        stringBuffer.append(this.f56807m);
        return stringBuffer.toString();
    }
}
