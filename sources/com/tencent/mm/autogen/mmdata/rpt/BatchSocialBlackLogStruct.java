package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class BatchSocialBlackLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52677d;

    /* renamed from: e, reason: collision with root package name */
    public long f52678e;

    /* renamed from: f, reason: collision with root package name */
    public long f52679f;

    /* renamed from: h, reason: collision with root package name */
    public long f52681h;

    /* renamed from: i, reason: collision with root package name */
    public long f52682i;

    /* renamed from: j, reason: collision with root package name */
    public long f52683j;

    /* renamed from: m, reason: collision with root package name */
    public long f52686m;

    /* renamed from: g, reason: collision with root package name */
    public String f52680g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52684k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52685l = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52687n = "";

    @Override // ql3.a
    public int g() {
        return 19824;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52677d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52678e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52679f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52680g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52681h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52682i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52683j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52684k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52685l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52686m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52687n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actioncode:");
        stringBuffer.append(this.f52677d);
        stringBuffer.append("\r\nselectfriendnum:");
        stringBuffer.append(this.f52678e);
        stringBuffer.append("\r\nmodifiedsucfriendnum:");
        stringBuffer.append(this.f52679f);
        stringBuffer.append("\r\nmodifiedsucfriendlist:");
        stringBuffer.append(this.f52680g);
        stringBuffer.append("\r\nbeforsocialblackfriendnum:");
        stringBuffer.append(this.f52681h);
        stringBuffer.append("\r\naftersocialblackfriendnum:");
        stringBuffer.append(this.f52682i);
        stringBuffer.append("\r\nactionnum:");
        stringBuffer.append(this.f52683j);
        stringBuffer.append("\r\nselecttagname:");
        stringBuffer.append(this.f52684k);
        stringBuffer.append("\r\nselecttagid:");
        stringBuffer.append(this.f52685l);
        stringBuffer.append("\r\nstaytime:");
        stringBuffer.append(this.f52686m);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f52687n);
        return stringBuffer.toString();
    }
}
