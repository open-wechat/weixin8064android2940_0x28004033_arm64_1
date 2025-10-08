package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderUnflodActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55117d;

    /* renamed from: e, reason: collision with root package name */
    public String f55118e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55119f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55120g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55121h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f55122i;

    /* renamed from: j, reason: collision with root package name */
    public long f55123j;

    /* renamed from: k, reason: collision with root package name */
    public long f55124k;

    /* renamed from: l, reason: collision with root package name */
    public long f55125l;

    @Override // ql3.a
    public int g() {
        return 20044;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55117d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55118e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55119f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55120g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55121h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55122i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55123j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55124k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55125l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f55117d);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f55118e);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f55119f);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f55120g);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f55121h);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f55122i);
        stringBuffer.append("\r\nHasWording:0\r\nClickAction:");
        stringBuffer.append(this.f55123j);
        stringBuffer.append("\r\nActionStatus:");
        stringBuffer.append(this.f55124k);
        stringBuffer.append("\r\nwordingtype:");
        stringBuffer.append(this.f55125l);
        return stringBuffer.toString();
    }
}
