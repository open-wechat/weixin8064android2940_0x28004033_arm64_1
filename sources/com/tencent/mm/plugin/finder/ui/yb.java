package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class yb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewCoverUI f122279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(FinderPreviewCoverUI finderPreviewCoverUI, Bitmap bitmap) {
        super(0);
        this.f122279d = finderPreviewCoverUI;
        this.f122280e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPreviewCoverUI finderPreviewCoverUI = this.f122279d;
        FinderPreviewCoverUI.U6(finderPreviewCoverUI);
        Bitmap bitmap = this.f122280e;
        kotlin.jvm.internal.o.f(bitmap, "$bitmap");
        FinderPreviewCoverUI.W6(finderPreviewCoverUI, bitmap);
        return oh5.f0.f319900a;
    }
}
