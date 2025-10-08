package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WCMomentsStarActionReporterLogIDStruct extends a {

    /* renamed from: j, reason: collision with root package name */
    public long f59156j;

    /* renamed from: d, reason: collision with root package name */
    public long f59150d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59151e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59152f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f59153g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f59154h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59155i = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59157k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59158l = 0;

    @Override // ql3.a
    public int g() {
        return 28263;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59150d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59151e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59152f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59153g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59154h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59155i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59156j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59157k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59158l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f59150d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f59151e);
        stringBuffer.append("\r\nentranceType:");
        stringBuffer.append(this.f59152f);
        stringBuffer.append("\r\nfeedID:");
        stringBuffer.append(this.f59153g);
        stringBuffer.append("\r\ncurrentLikeCnt:");
        stringBuffer.append(this.f59154h);
        stringBuffer.append("\r\ncurrentCommentCnt:");
        stringBuffer.append(this.f59155i);
        stringBuffer.append("\r\npublishTime:");
        stringBuffer.append(this.f59156j);
        stringBuffer.append("\r\nuserAlbumVisibleSetting:");
        stringBuffer.append(this.f59157k);
        stringBuffer.append("\r\nprivacyType:");
        stringBuffer.append(this.f59158l);
        return stringBuffer.toString();
    }
}
