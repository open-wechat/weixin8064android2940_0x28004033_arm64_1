package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class cc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewCoverUI f121313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f121314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f121315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(FinderPreviewCoverUI finderPreviewCoverUI, Bitmap bitmap, kotlin.jvm.internal.c0 c0Var) {
        super(0);
        this.f121313d = finderPreviewCoverUI;
        this.f121314e = bitmap;
        this.f121315f = c0Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        FinderPreviewCoverUI finderPreviewCoverUI = this.f121313d;
        FinderPreviewCoverUI.U6(finderPreviewCoverUI);
        Bitmap bitmap = this.f121314e;
        kotlin.jvm.internal.o.f(bitmap, "$bitmap");
        FinderPreviewCoverUI.V6(finderPreviewCoverUI, bitmap);
        if (this.f121315f.f292771d) {
            finderPreviewCoverUI.M = finderPreviewCoverUI.L;
            FinderPreviewCoverUI.W6(finderPreviewCoverUI, bitmap);
        }
        return oh5.f0.f319900a;
    }
}
