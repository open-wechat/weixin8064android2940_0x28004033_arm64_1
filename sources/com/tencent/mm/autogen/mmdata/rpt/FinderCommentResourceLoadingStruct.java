package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderCommentResourceLoadingStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f53840f;

    /* renamed from: g, reason: collision with root package name */
    public long f53841g;

    /* renamed from: h, reason: collision with root package name */
    public long f53842h;

    /* renamed from: j, reason: collision with root package name */
    public long f53844j;

    /* renamed from: d, reason: collision with root package name */
    public String f53838d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53839e = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53843i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53845k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53846l = "";

    @Override // ql3.a
    public int g() {
        return 33864;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53838d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53839e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53840f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53841g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53842h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53843i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53844j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53845k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53846l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FeedId:");
        stringBuffer.append(this.f53838d);
        stringBuffer.append("\r\nCommentId:");
        stringBuffer.append(this.f53839e);
        stringBuffer.append("\r\nContentType:");
        stringBuffer.append(this.f53840f);
        stringBuffer.append("\r\nLoadFail:");
        stringBuffer.append(this.f53841g);
        stringBuffer.append("\r\nLoadTimeMs:");
        stringBuffer.append(this.f53842h);
        stringBuffer.append("\r\nUrl:");
        stringBuffer.append(this.f53843i);
        stringBuffer.append("\r\nIsThumbUrl:");
        stringBuffer.append(this.f53844j);
        stringBuffer.append("\r\nEmoticonMd5:");
        stringBuffer.append(this.f53845k);
        stringBuffer.append("\r\nToken:");
        stringBuffer.append(this.f53846l);
        return stringBuffer.toString();
    }

    public FinderCommentResourceLoadingStruct p(String str) {
        this.f53839e = b("CommentId", str, true);
        return this;
    }

    public FinderCommentResourceLoadingStruct q(String str) {
        this.f53838d = b("FeedId", str, true);
        return this;
    }
}
