package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.plugin.finder.storage.ld0;
import jm2.h1;

/* loaded from: classes2.dex */
public final class v0 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f104148a;

    public v0(di5.l onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        this.f104148a = onComplete;
    }

    @Override // jm2.h1
    public void a(ld0 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        this.f104148a.invoke(Boolean.TRUE);
    }

    @Override // jm2.h1
    public void b(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f104148a.invoke(Boolean.FALSE);
    }
}
