package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class FinderLiveThermalStateReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54557e;

    /* renamed from: g, reason: collision with root package name */
    public int f54559g;

    /* renamed from: h, reason: collision with root package name */
    public int f54560h;

    /* renamed from: i, reason: collision with root package name */
    public int f54561i;

    /* renamed from: k, reason: collision with root package name */
    public int f54563k;

    /* renamed from: n, reason: collision with root package name */
    public long f54566n;

    /* renamed from: d, reason: collision with root package name */
    public String f54556d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54558f = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f54562j = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f54564l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f54565m = "";

    @Override // ql3.a
    public int g() {
        return 23558;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f54556d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54557e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54558f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54559g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54560h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54561i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54562j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54563k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54564l);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f54565m);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54566n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ThermalState:0\r\nIsLowPowerModeEnabled:0\r\nLiveId:");
        stringBuffer.append(this.f54556d);
        stringBuffer.append("\r\nCurrentLiveScene:");
        stringBuffer.append(this.f54557e);
        stringBuffer.append("\r\nFinderNickname:");
        stringBuffer.append(this.f54558f);
        stringBuffer.append("\r\nBatteryState:");
        stringBuffer.append(this.f54559g);
        stringBuffer.append("\r\nBatteryLevelPercentage:");
        stringBuffer.append(this.f54560h);
        stringBuffer.append("\r\nDeviceTemperature:");
        stringBuffer.append(this.f54561i);
        stringBuffer.append("\r\nGPUUtilization:0\r\nNetworkType:");
        stringBuffer.append(this.f54562j);
        stringBuffer.append("\r\nAppCpuUsage:");
        stringBuffer.append(this.f54563k);
        stringBuffer.append("\r\nOverheatingEvent:0\r\nOverheatingDuration:");
        stringBuffer.append(this.f54564l);
        stringBuffer.append("\r\nOverheatingTorchStatus:0\r\nEnergyMode:0\r\nEnergyRuleID:");
        stringBuffer.append(this.f54565m);
        stringBuffer.append("\r\nDeviceCPUUsage:0\r\nAppFootprintMemory:");
        stringBuffer.append(this.f54566n);
        return stringBuffer.toString();
    }
}
