package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryProfileTabExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58016d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58017e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58018f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58019g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58020h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58021i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f58022j = 0;

    @Override // ql3.a
    public int g() {
        return 16844;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58016d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58017e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58018f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58019g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58020h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58021i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58022j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickMyProfileTime:");
        stringBuffer.append(this.f58016d);
        stringBuffer.append("\r\nClickCameraTime:");
        stringBuffer.append(this.f58017e);
        stringBuffer.append("\r\nClickGuidePageTime:");
        stringBuffer.append(this.f58018f);
        stringBuffer.append("\r\nisProfileRedPoint:");
        stringBuffer.append(this.f58019g);
        stringBuffer.append("\r\nisCameraRedPoint:");
        stringBuffer.append(this.f58020h);
        stringBuffer.append("\r\nVideoObjectId:");
        stringBuffer.append(this.f58021i);
        stringBuffer.append("\r\nisStoryCommentRedDot:");
        stringBuffer.append(this.f58022j);
        return stringBuffer.toString();
    }
}
