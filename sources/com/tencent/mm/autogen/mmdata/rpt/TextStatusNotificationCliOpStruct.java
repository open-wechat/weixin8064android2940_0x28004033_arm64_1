package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TextStatusNotificationCliOpStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f58287f;

    /* renamed from: h, reason: collision with root package name */
    public long f58289h;

    /* renamed from: i, reason: collision with root package name */
    public long f58290i;

    /* renamed from: j, reason: collision with root package name */
    public long f58291j;

    /* renamed from: k, reason: collision with root package name */
    public long f58292k;

    /* renamed from: l, reason: collision with root package name */
    public long f58293l;

    /* renamed from: m, reason: collision with root package name */
    public long f58294m;

    /* renamed from: d, reason: collision with root package name */
    public String f58285d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58286e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58288g = "";

    /* renamed from: n, reason: collision with root package name */
    public String f58295n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f58296o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f58297p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f58298q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f58299r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f58300s = "";

    @Override // ql3.a
    public int g() {
        return 23836;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58285d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58286e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58287f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58288g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58289h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58290i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58291j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58292k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58293l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58294m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58295n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58296o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58297p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58298q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58299r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58300s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f58285d);
        stringBuffer.append("\r\nNotificationSessionID:");
        stringBuffer.append(this.f58286e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58287f);
        stringBuffer.append("\r\nActionResult:");
        stringBuffer.append(this.f58288g);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f58289h);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f58290i);
        stringBuffer.append("\r\nEnterPosition:");
        stringBuffer.append(this.f58291j);
        stringBuffer.append("\r\nUnreadInteractCount:");
        stringBuffer.append(this.f58292k);
        stringBuffer.append("\r\nUnreadMsgCount:");
        stringBuffer.append(this.f58293l);
        stringBuffer.append("\r\nUnreadHelloToMeCount:");
        stringBuffer.append(this.f58294m);
        stringBuffer.append("\r\nToUserSessionID:");
        stringBuffer.append(this.f58295n);
        stringBuffer.append("\r\nToUserIconID:");
        stringBuffer.append(this.f58296o);
        stringBuffer.append("\r\nToUserSourceID:");
        stringBuffer.append(this.f58297p);
        stringBuffer.append("\r\nToUserHashTag:");
        stringBuffer.append(this.f58298q);
        stringBuffer.append("\r\nToUserStatusID:");
        stringBuffer.append(this.f58299r);
        stringBuffer.append("\r\nMyCurrentStatusID:");
        stringBuffer.append(this.f58300s);
        return stringBuffer.toString();
    }
}
