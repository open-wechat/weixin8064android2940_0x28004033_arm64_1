package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class WeAppAtChannelsStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f59312e;

    /* renamed from: i, reason: collision with root package name */
    public long f59316i;

    /* renamed from: d, reason: collision with root package name */
    public String f59311d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59313f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59314g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59315h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59317j = "";

    @Override // ql3.a
    public int g() {
        return 22265;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59311d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59312e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59313f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59314g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59315h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59316i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59317j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppID:");
        stringBuffer.append(this.f59311d);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f59312e);
        stringBuffer.append("\r\nsessionID:");
        stringBuffer.append(this.f59313f);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f59314g);
        stringBuffer.append("\r\nclick_tab_context_id:");
        stringBuffer.append(this.f59315h);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f59316i);
        stringBuffer.append("\r\npageResrouceID:");
        stringBuffer.append(this.f59317j);
        return stringBuffer.toString();
    }
}
