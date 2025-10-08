package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class wb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewCoverUI f122215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(FinderPreviewCoverUI finderPreviewCoverUI, Bitmap bitmap) {
        super(0);
        this.f122215d = finderPreviewCoverUI;
        this.f122216e = bitmap;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        FinderPreviewCoverUI finderPreviewCoverUI = this.f122215d;
        FinderPreviewCoverUI.U6(finderPreviewCoverUI);
        Bitmap bitmap = this.f122216e;
        kotlin.jvm.internal.o.f(bitmap, "$bitmap");
        FinderPreviewCoverUI.V6(finderPreviewCoverUI, bitmap);
        return oh5.f0.f319900a;
    }
}
