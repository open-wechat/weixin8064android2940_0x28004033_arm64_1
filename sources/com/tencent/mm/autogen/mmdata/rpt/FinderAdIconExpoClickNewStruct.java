package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderAdIconExpoClickNewStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53626e;

    /* renamed from: f, reason: collision with root package name */
    public long f53627f;

    /* renamed from: g, reason: collision with root package name */
    public long f53628g;

    /* renamed from: d, reason: collision with root package name */
    public String f53625d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53629h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53630i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53631j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53632k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53633l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53634m = "";

    @Override // ql3.a
    public int g() {
        return 22955;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53625d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53626e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53627f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53628g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53629h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53630i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53631j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53632k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53633l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53634m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feedid:");
        stringBuffer.append(this.f53625d);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f53626e);
        stringBuffer.append("\r\nIconType:");
        stringBuffer.append(this.f53627f);
        stringBuffer.append("\r\nactiontype:");
        stringBuffer.append(this.f53628g);
        stringBuffer.append("\r\nfeedplayinfo:");
        stringBuffer.append(this.f53629h);
        stringBuffer.append("\r\nMutualAdInfo:");
        stringBuffer.append(this.f53630i);
        stringBuffer.append("\r\nsessionbuffer:");
        stringBuffer.append(this.f53631j);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f53632k);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f53633l);
        stringBuffer.append("\r\nenterSourceInfo:");
        stringBuffer.append(this.f53634m);
        return stringBuffer.toString();
    }
}
