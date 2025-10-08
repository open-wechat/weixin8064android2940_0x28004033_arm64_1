package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ld0;

/* loaded from: classes2.dex */
public final class d0 implements jm2.h1 {
    @Override // jm2.h1
    public void a(ld0 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f47232lw3, 0).show();
    }

    @Override // jm2.h1
    public void b(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        tw4.u7.g(com.tencent.mm.sdk.platformtools.a3.f181960a, errMsg);
    }
}
