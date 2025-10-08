package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WCTopicSearchContentActionStruct extends a {

    /* renamed from: j, reason: collision with root package name */
    public long f59229j;

    /* renamed from: k, reason: collision with root package name */
    public long f59230k;

    /* renamed from: d, reason: collision with root package name */
    public long f59223d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59224e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59225f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f59226g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f59227h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59228i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59231l = "";

    /* renamed from: m, reason: collision with root package name */
    public int f59232m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f59233n = -1;

    @Override // ql3.a
    public int g() {
        return 20998;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59223d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59224e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59225f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59226g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59227h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59228i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59229j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59230k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59231l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59232m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59233n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f59223d);
        stringBuffer.append("\r\nActionTimeStamp:");
        stringBuffer.append(this.f59224e);
        stringBuffer.append("\r\nResultType:");
        stringBuffer.append(this.f59225f);
        stringBuffer.append("\r\nResultQuery:");
        stringBuffer.append(this.f59226g);
        stringBuffer.append("\r\nShareScene:");
        stringBuffer.append(this.f59227h);
        stringBuffer.append("\r\nShareSceneId:");
        stringBuffer.append(this.f59228i);
        stringBuffer.append("\r\nCreateTime:");
        stringBuffer.append(this.f59229j);
        stringBuffer.append("\r\nTimelineEnterSource:");
        stringBuffer.append(this.f59230k);
        stringBuffer.append("\r\nSearchSessionId:");
        stringBuffer.append(this.f59231l);
        stringBuffer.append("\r\nPageType:");
        stringBuffer.append(this.f59232m);
        stringBuffer.append("\r\nAccountType:");
        stringBuffer.append(this.f59233n);
        return stringBuffer.toString();
    }
}
