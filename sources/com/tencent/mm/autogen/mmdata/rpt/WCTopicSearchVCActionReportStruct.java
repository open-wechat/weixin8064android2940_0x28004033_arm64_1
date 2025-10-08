package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class WCTopicSearchVCActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59252d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59253e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59254f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59255g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59256h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59257i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59258j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59259k = "";

    @Override // ql3.a
    public int g() {
        return 20996;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59252d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59253e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59254f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59255g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59256h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59257i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59258j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59259k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f59252d);
        stringBuffer.append("\r\nDismissType:");
        stringBuffer.append(this.f59253e);
        stringBuffer.append("\r\nActionSourceType:");
        stringBuffer.append(this.f59254f);
        stringBuffer.append("\r\nEnterTimeStamp:");
        stringBuffer.append(this.f59255g);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f59256h);
        stringBuffer.append("\r\nEnterSceneId:");
        stringBuffer.append(this.f59257i);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f59258j);
        stringBuffer.append("\r\nQueryKey:");
        stringBuffer.append(this.f59259k);
        return stringBuffer.toString();
    }
}
