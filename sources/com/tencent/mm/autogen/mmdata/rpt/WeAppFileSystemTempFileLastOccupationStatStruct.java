package com.tencent.mm.autogen.mmdata.rpt;

import fl.f;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppFileSystemTempFileLastOccupationStatStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public f f59352f;

    /* renamed from: d, reason: collision with root package name */
    public String f59350d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f59351e = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59353g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59354h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59355i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f59356j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59357k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59358l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59359m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f59360n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59361o = 0;

    @Override // ql3.a
    public int g() {
        return 17687;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59350d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59351e);
        stringBuffer.append(",");
        f fVar = this.f59352f;
        stringBuffer.append(fVar != null ? fVar.f230808d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59353g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59354h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59355i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59356j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59357k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59358l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59359m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59360n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59361o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59350d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59351e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59352f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59353g);
        stringBuffer.append("\r\nFileOccupation:");
        stringBuffer.append(this.f59354h);
        stringBuffer.append("\r\nDirPrefix:");
        stringBuffer.append(this.f59355i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59356j);
        stringBuffer.append("\r\nTotalFileOccupation:");
        stringBuffer.append(this.f59357k);
        stringBuffer.append("\r\nTriggerSingleAppClean:");
        stringBuffer.append(this.f59358l);
        stringBuffer.append("\r\nTriggerAllAppClean:");
        stringBuffer.append(this.f59359m);
        stringBuffer.append("\r\nRuntimeFileOccupation:");
        stringBuffer.append(this.f59360n);
        stringBuffer.append("\r\nRuntimeSpaceStaticsEnable:");
        stringBuffer.append(this.f59361o);
        return stringBuffer.toString();
    }
}
