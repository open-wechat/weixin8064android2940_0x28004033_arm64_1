package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class OpenSmallappShopStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56887d;

    /* renamed from: e, reason: collision with root package name */
    public long f56888e;

    /* renamed from: f, reason: collision with root package name */
    public long f56889f;

    /* renamed from: g, reason: collision with root package name */
    public String f56890g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56891h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56892i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56893j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56894k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56895l = "";

    @Override // ql3.a
    public int g() {
        return 21837;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56887d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56888e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56889f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56890g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56891h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56892i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56893j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56894k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56895l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionTS:");
        stringBuffer.append(this.f56887d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f56888e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f56889f);
        stringBuffer.append("\r\nsetting:");
        stringBuffer.append(this.f56890g);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f56891h);
        stringBuffer.append("\r\nsession_id:");
        stringBuffer.append(this.f56892i);
        stringBuffer.append("\r\nfinderid:");
        stringBuffer.append(this.f56893j);
        stringBuffer.append("\r\nclickid:");
        stringBuffer.append(this.f56894k);
        stringBuffer.append("\r\nrequestID:");
        stringBuffer.append(this.f56895l);
        return stringBuffer.toString();
    }
}
