package com.tencent.mm.plugin.finder.ui;

import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityDescUI f121983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderActivityDescUI finderActivityDescUI) {
        super(0);
        this.f121983d = finderActivityDescUI;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f121983d.Q;
        if (imageView != null) {
            imageView.setVisibility(0);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("coverImageView");
        throw null;
    }
}
