package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes12.dex */
public final class GameWebPageTimeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55519d;

    /* renamed from: e, reason: collision with root package name */
    public long f55520e;

    /* renamed from: g, reason: collision with root package name */
    public long f55522g;

    /* renamed from: i, reason: collision with root package name */
    public long f55524i;

    /* renamed from: f, reason: collision with root package name */
    public String f55521f = "";

    /* renamed from: h, reason: collision with root package name */
    public final int f55523h = 1;

    /* renamed from: j, reason: collision with root package name */
    public String f55525j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55526k = "";

    @Override // ql3.a
    public int g() {
        return 27743;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55519d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55520e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55521f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55522g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55523h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55524i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55525j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55526k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Time:");
        stringBuffer.append(this.f55519d);
        stringBuffer.append("\r\nSceneId:");
        stringBuffer.append(this.f55520e);
        stringBuffer.append("\r\nsession_id:");
        stringBuffer.append(this.f55521f);
        stringBuffer.append("\r\nssid:");
        stringBuffer.append(this.f55522g);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f55523h);
        stringBuffer.append("\r\nclient_timestamp:");
        stringBuffer.append(this.f55524i);
        stringBuffer.append("\r\nURL:");
        stringBuffer.append(this.f55525j);
        stringBuffer.append("\r\nextern_info:");
        stringBuffer.append(this.f55526k);
        return stringBuffer.toString();
    }
}
