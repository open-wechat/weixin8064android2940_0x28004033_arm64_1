package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TextStateFriendTopicListStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58195e;

    /* renamed from: h, reason: collision with root package name */
    public int f58198h;

    /* renamed from: j, reason: collision with root package name */
    public long f58200j;

    /* renamed from: k, reason: collision with root package name */
    public long f58201k;

    /* renamed from: l, reason: collision with root package name */
    public long f58202l;

    /* renamed from: n, reason: collision with root package name */
    public long f58204n;

    /* renamed from: o, reason: collision with root package name */
    public long f58205o;

    /* renamed from: q, reason: collision with root package name */
    public long f58207q;

    /* renamed from: d, reason: collision with root package name */
    public String f58194d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58196f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58197g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58199i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f58203m = "";

    /* renamed from: p, reason: collision with root package name */
    public String f58206p = "";

    /* renamed from: r, reason: collision with root package name */
    public String f58208r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f58209s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f58210t = "";

    @Override // ql3.a
    public int g() {
        return 22663;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58194d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58195e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58196f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58197g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58198h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58199i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58200j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58201k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58202l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58203m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58204n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58205o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58206p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58207q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58208r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58209s);
        stringBuffer.append(",");
        stringBuffer.append(this.f58210t);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f58194d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58195e);
        stringBuffer.append("\r\nIconID:");
        stringBuffer.append(this.f58196f);
        stringBuffer.append("\r\nToUsername:");
        stringBuffer.append(this.f58197g);
        stringBuffer.append("\r\nSameStatusUsersCount:");
        stringBuffer.append(this.f58198h);
        stringBuffer.append("\r\nUvPerIcon:");
        stringBuffer.append(this.f58199i);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f58200j);
        stringBuffer.append("\r\nReddotType:");
        stringBuffer.append(this.f58201k);
        stringBuffer.append("\r\nIsSameTopic:");
        stringBuffer.append(this.f58202l);
        stringBuffer.append("\r\nSceneSessionID:");
        stringBuffer.append(this.f58203m);
        stringBuffer.append("\r\nSceneStaytime:");
        stringBuffer.append(this.f58204n);
        stringBuffer.append("\r\nClusterMethod:");
        stringBuffer.append(this.f58205o);
        stringBuffer.append("\r\nCustomTitle:");
        stringBuffer.append(this.f58206p);
        stringBuffer.append("\r\nIconType:");
        stringBuffer.append(this.f58207q);
        stringBuffer.append("\r\nContentList:");
        stringBuffer.append(this.f58208r);
        stringBuffer.append("\r\nActionResult:");
        stringBuffer.append(this.f58209s);
        stringBuffer.append("\r\nMyStatusList:");
        stringBuffer.append(this.f58210t);
        return stringBuffer.toString();
    }
}
