package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class zj implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ dk f125432a;

    public zj(dk dkVar) {
        this.f125432a = dkVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        dk dkVar = this.f125432a;
        dkVar.f124057s.post(new yj((Bitmap) obj, dkVar));
    }
}
