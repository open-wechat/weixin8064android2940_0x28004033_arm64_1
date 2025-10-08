package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class ac extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewCoverUI f121195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f121196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(FinderPreviewCoverUI finderPreviewCoverUI, Bitmap bitmap) {
        super(0);
        this.f121195d = finderPreviewCoverUI;
        this.f121196e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPreviewCoverUI finderPreviewCoverUI = this.f121195d;
        FinderPreviewCoverUI.U6(finderPreviewCoverUI);
        Bitmap bitmap = this.f121196e;
        kotlin.jvm.internal.o.f(bitmap, "$bitmap");
        FinderPreviewCoverUI.W6(finderPreviewCoverUI, bitmap);
        return oh5.f0.f319900a;
    }
}
