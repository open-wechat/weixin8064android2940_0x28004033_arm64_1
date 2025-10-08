package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderVideoPlayerSizeMonitorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55239d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55240e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f55241f;

    /* renamed from: g, reason: collision with root package name */
    public int f55242g;

    /* renamed from: h, reason: collision with root package name */
    public int f55243h;

    /* renamed from: i, reason: collision with root package name */
    public int f55244i;

    /* renamed from: j, reason: collision with root package name */
    public int f55245j;

    @Override // ql3.a
    public int g() {
        return 36040;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55239d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55240e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55241f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55242g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55243h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55244i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55245j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feed_id:");
        stringBuffer.append(this.f55239d);
        stringBuffer.append("\r\nfeed_bitrate_level:");
        stringBuffer.append(this.f55240e);
        stringBuffer.append("\r\nfinder_object_width:");
        stringBuffer.append(this.f55241f);
        stringBuffer.append("\r\nfinder_object_height:");
        stringBuffer.append(this.f55242g);
        stringBuffer.append("\r\nvideo_moov_width:");
        stringBuffer.append(this.f55243h);
        stringBuffer.append("\r\nvideo_moov_height:");
        stringBuffer.append(this.f55244i);
        stringBuffer.append("\r\nratio_delta:");
        stringBuffer.append(this.f55245j);
        return stringBuffer.toString();
    }
}
