package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class dc implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ FinderPreviewCoverUI f121386a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.c0 f121387b;

    public dc(FinderPreviewCoverUI finderPreviewCoverUI, kotlin.jvm.internal.c0 c0Var) {
        this.f121386a = finderPreviewCoverUI;
        this.f121387b = c0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new cc(this.f121386a, (Bitmap) obj, this.f121387b));
    }
}
