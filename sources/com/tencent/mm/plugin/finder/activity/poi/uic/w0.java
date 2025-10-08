package com.tencent.mm.plugin.finder.activity.poi.uic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class w0 implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ b1 f96303a;

    /* renamed from: b */
    public final /* synthetic */ l22.c f96304b;

    public w0(b1 b1Var, l22.c cVar) {
        this.f96303a = b1Var;
        this.f96304b = cVar;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        if (z16) {
            return;
        }
        b1 b1Var = this.f96303a;
        b1Var.getClass();
        m2.j(b1Var.f96213d, "handleFail: " + this.f96304b.f295300d, null);
    }
}
