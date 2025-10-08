package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderThumbCheckReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55077d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f55078e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f55079f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f55080g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f55081h = 0;

    @Override // ql3.a
    public int g() {
        return 26304;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55077d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55078e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55079f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55080g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55081h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ThumbTimeStamp:");
        stringBuffer.append(this.f55077d);
        stringBuffer.append("\r\nCheckThumbDuration:");
        stringBuffer.append(this.f55078e);
        stringBuffer.append("\r\nCoverTimeStamp:");
        stringBuffer.append(this.f55079f);
        stringBuffer.append("\r\nUseAlgorithmCheckBlackFrame:");
        stringBuffer.append(this.f55080g);
        stringBuffer.append("\r\nReplaceUserDefaultThumb:");
        stringBuffer.append(this.f55081h);
        return stringBuffer.toString();
    }
}
