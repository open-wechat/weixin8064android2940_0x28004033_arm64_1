package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TextStatusOperateCliLogStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58302e;

    /* renamed from: g, reason: collision with root package name */
    public long f58304g;

    /* renamed from: h, reason: collision with root package name */
    public long f58305h;

    /* renamed from: j, reason: collision with root package name */
    public long f58307j;

    /* renamed from: d, reason: collision with root package name */
    public String f58301d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58303f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58306i = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f58308k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f58309l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f58310m = "";

    @Override // ql3.a
    public int g() {
        return 22208;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58301d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58302e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58303f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58304g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58305h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58306i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58307j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58308k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58309l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58310m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f58301d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58302e);
        stringBuffer.append("\r\nActionResult:");
        stringBuffer.append(this.f58303f);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f58304g);
        stringBuffer.append("\r\nAllFriendsStatusEntranceStyle:");
        stringBuffer.append(this.f58305h);
        stringBuffer.append("\r\nToStatusID:");
        stringBuffer.append(this.f58306i);
        stringBuffer.append("\r\nReddotType:");
        stringBuffer.append(this.f58307j);
        stringBuffer.append("\r\nPostRecomIconID:");
        stringBuffer.append(this.f58308k);
        stringBuffer.append("\r\nSceneSessionID:");
        stringBuffer.append(this.f58309l);
        stringBuffer.append("\r\nPageID:");
        stringBuffer.append(this.f58310m);
        return stringBuffer.toString();
    }
}
