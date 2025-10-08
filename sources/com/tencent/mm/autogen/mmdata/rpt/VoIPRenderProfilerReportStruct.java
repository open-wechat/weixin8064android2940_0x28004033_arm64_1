package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class VoIPRenderProfilerReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f58726d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f58727e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f58728f = "";

    @Override // ql3.a
    public int g() {
        return 24089;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58726d);
        stringBuffer.append(",0,0,0,0,0,0,");
        stringBuffer.append(this.f58727e);
        stringBuffer.append(",0,0,0,0,0,0,0,0,0,");
        stringBuffer.append(this.f58728f);
        stringBuffer.append(",0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("voipInfo:");
        stringBuffer.append(this.f58726d);
        stringBuffer.append("\r\ngpuMemoryGL:0\r\ngpuMemoryEGL:0\r\ngpuMemoryGFX:0\r\nmemoryTotal:0\r\nopenCameraCost:0\r\ncameraFps:0\r\ncameraResolution:");
        stringBuffer.append(this.f58727e);
        stringBuffer.append("\r\nisVoipBeauty:0\r\nlocalRenderCost:0\r\nlocalRenderFps:0\r\nremoteRenderSoftCost:0\r\nremoteRenderSoftFps:0\r\nremoteRenderHardCost:0\r\nremoteRenderHardFps:0\r\nencoderFunc:0\r\nencoderCost:0\r\nencoderSize:");
        stringBuffer.append(this.f58728f);
        stringBuffer.append("\r\npixelReadFunc:0\r\npixelReadCost:0\r\ncpuLoad:0");
        return stringBuffer.toString();
    }
}
