package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class AndroidWAServiceLibSnapshotQualityStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f52448g;

    /* renamed from: d, reason: collision with root package name */
    public int f52445d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f52446e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f52447f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52449h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52450i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f52451j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52452k = "";

    /* renamed from: l, reason: collision with root package name */
    public int f52453l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f52454m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52455n = "";

    @Override // ql3.a
    public int g() {
        return 25956;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52445d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52446e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52447f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52448g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52449h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52450i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52451j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52452k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52453l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52454m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52455n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f52445d);
        stringBuffer.append("\r\nLibVersionInfo:");
        stringBuffer.append(this.f52446e);
        stringBuffer.append("\r\nV8Version:");
        stringBuffer.append(this.f52447f);
        stringBuffer.append("\r\nActionCostTimeMs:");
        stringBuffer.append(this.f52448g);
        stringBuffer.append("\r\nActionParams1:");
        stringBuffer.append(this.f52449h);
        stringBuffer.append("\r\nActionParams2:");
        stringBuffer.append(this.f52450i);
        stringBuffer.append("\r\nActionParams3:");
        stringBuffer.append(this.f52451j);
        stringBuffer.append("\r\nActionParams4:");
        stringBuffer.append(this.f52452k);
        stringBuffer.append("\r\nIsPreload:");
        stringBuffer.append(this.f52453l);
        stringBuffer.append("\r\nActionParams5:");
        stringBuffer.append(this.f52454m);
        stringBuffer.append("\r\nActionParams6:");
        stringBuffer.append(this.f52455n);
        return stringBuffer.toString();
    }

    public AndroidWAServiceLibSnapshotQualityStruct p(String str) {
        this.f52449h = b("ActionParams1", str, true);
        return this;
    }

    public AndroidWAServiceLibSnapshotQualityStruct q(String str) {
        this.f52450i = b("ActionParams2", str, true);
        return this;
    }

    public AndroidWAServiceLibSnapshotQualityStruct r(String str) {
        this.f52446e = b("LibVersionInfo", str, true);
        return this;
    }

    public AndroidWAServiceLibSnapshotQualityStruct s(String str) {
        this.f52447f = b("V8Version", str, true);
        return this;
    }
}
