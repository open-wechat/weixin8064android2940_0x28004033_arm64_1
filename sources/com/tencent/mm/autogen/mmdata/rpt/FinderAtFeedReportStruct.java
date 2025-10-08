package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderAtFeedReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53635d;

    /* renamed from: i, reason: collision with root package name */
    public long f53640i;

    /* renamed from: j, reason: collision with root package name */
    public long f53641j;

    /* renamed from: e, reason: collision with root package name */
    public String f53636e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53637f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53638g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53639h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53642k = "";

    @Override // ql3.a
    public int g() {
        return 21206;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53635d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53636e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53637f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53638g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53639h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53640i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53641j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53642k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("IfSelf:");
        stringBuffer.append(this.f53635d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f53636e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53637f);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f53638g);
        stringBuffer.append("\r\nFinderContexId:");
        stringBuffer.append(this.f53639h);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f53640i);
        stringBuffer.append("\r\nEventTarget:");
        stringBuffer.append(this.f53641j);
        stringBuffer.append("\r\nActivityId:");
        stringBuffer.append(this.f53642k);
        return stringBuffer.toString();
    }
}
