package com.tencent.mm.modelimage;

import com.tencent.mm.modelmulti.WxaInfo;

/* loaded from: classes7.dex */
public final class s2 implements un4.a {

    /* renamed from: a, reason: collision with root package name */
    public final WxaInfo f67080a;

    public s2(WxaInfo wxaInfo) {
        this.f67080a = wxaInfo;
    }

    @Override // un4.a
    public boolean a() {
        return this.f67080a != null;
    }

    @Override // un4.a
    public un4.b b(un4.b msgSrc) {
        kotlin.jvm.internal.o.g(msgSrc, "msgSrc");
        WxaInfo wxaInfo = this.f67080a;
        msgSrc.M(wxaInfo != null ? wxaInfo.c() : null);
        return msgSrc;
    }
}
