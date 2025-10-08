package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinishSelectPOIStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55270d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55271e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55272f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55273g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55274h;

    /* renamed from: i, reason: collision with root package name */
    public long f55275i;

    /* renamed from: j, reason: collision with root package name */
    public long f55276j;

    /* renamed from: k, reason: collision with root package name */
    public long f55277k;

    @Override // ql3.a
    public int g() {
        return 17993;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55270d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55271e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55272f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55273g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55274h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55275i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55276j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55277k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FinishType:");
        stringBuffer.append(this.f55270d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55271e);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f55272f);
        stringBuffer.append("\r\nSelectPOIIndex:");
        stringBuffer.append(this.f55273g);
        stringBuffer.append("\r\nFloorWidgetShowCount:");
        stringBuffer.append(this.f55274h);
        stringBuffer.append("\r\nFloorWidgetClkCount:");
        stringBuffer.append(this.f55275i);
        stringBuffer.append("\r\nIsFinalPoiIndoor:");
        stringBuffer.append(this.f55276j);
        stringBuffer.append("\r\nIsFinalPoiIndoorSameFloorOfSender:0\r\nFinalPoiAndSenderDistanceRange:");
        stringBuffer.append(this.f55277k);
        return stringBuffer.toString();
    }
}
