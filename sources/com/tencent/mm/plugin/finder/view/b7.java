package com.tencent.mm.plugin.finder.view;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class b7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f123855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f123856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(ImageView imageView, FinderCommentFooter finderCommentFooter) {
        super(0);
        this.f123855d = imageView;
        this.f123856e = finderCommentFooter;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f123855d;
        ViewParent parent = imageView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(imageView);
        }
        this.f123856e.A1 = null;
        return oh5.f0.f319900a;
    }
}
