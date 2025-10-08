package com.tencent.mm.modelimage;

import com.tencent.mm.modelmulti.SourceImgInfo;

/* loaded from: classes3.dex */
public final class w1 implements un4.a {

    /* renamed from: a, reason: collision with root package name */
    public final SourceImgInfo f67096a;

    public w1(SourceImgInfo sourceImgInfo) {
        this.f67096a = sourceImgInfo;
    }

    @Override // un4.a
    public boolean a() {
        return this.f67096a != null;
    }

    @Override // un4.a
    public un4.b b(un4.b msgSrc) {
        kotlin.jvm.internal.o.g(msgSrc, "msgSrc");
        SourceImgInfo sourceImgInfo = this.f67096a;
        msgSrc.D(sourceImgInfo != null ? sourceImgInfo.b() : null);
        return msgSrc;
    }
}
