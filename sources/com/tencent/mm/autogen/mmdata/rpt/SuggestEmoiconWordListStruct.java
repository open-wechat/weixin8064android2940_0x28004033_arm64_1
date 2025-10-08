package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SuggestEmoiconWordListStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58093d;

    /* renamed from: e, reason: collision with root package name */
    public long f58094e;

    /* renamed from: f, reason: collision with root package name */
    public long f58095f;

    /* renamed from: g, reason: collision with root package name */
    public long f58096g;

    /* renamed from: h, reason: collision with root package name */
    public String f58097h = "";

    @Override // ql3.a
    public int g() {
        return 20203;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58093d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58094e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58095f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58096g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58097h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PullStartTimeStamp:");
        stringBuffer.append(this.f58093d);
        stringBuffer.append("\r\nPullEndTimeStamp:");
        stringBuffer.append(this.f58094e);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f58095f);
        stringBuffer.append("\r\nWordSize:");
        stringBuffer.append(this.f58096g);
        stringBuffer.append("\r\nWordVersion:");
        stringBuffer.append(this.f58097h);
        return stringBuffer.toString();
    }
}
