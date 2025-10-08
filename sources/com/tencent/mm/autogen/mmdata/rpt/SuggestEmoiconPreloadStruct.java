package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mars.cdn.CdnLogic;
import ql3.a;

/* loaded from: classes4.dex */
public final class SuggestEmoiconPreloadStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58072d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f58073e;

    /* renamed from: f, reason: collision with root package name */
    public long f58074f;

    /* renamed from: g, reason: collision with root package name */
    public long f58075g;

    /* renamed from: h, reason: collision with root package name */
    public long f58076h;

    @Override // ql3.a
    public int g() {
        return CdnLogic.MediaTypeFriendsImageThumb;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58072d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58073e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58074f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58075g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58076h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f58072d);
        stringBuffer.append("\r\nPullStartTimeStamp:");
        stringBuffer.append(this.f58073e);
        stringBuffer.append("\r\nPullEndTimeStamp:");
        stringBuffer.append(this.f58074f);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f58075g);
        stringBuffer.append("\r\nFailedType:");
        stringBuffer.append(this.f58076h);
        return stringBuffer.toString();
    }
}
