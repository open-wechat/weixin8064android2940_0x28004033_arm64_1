package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentEditText f123909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f123910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f123911f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f123912g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f123913h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(FinderCommentEditText finderCommentEditText, CharSequence charSequence, FrameLayout frameLayout, View view, View view2) {
        super(0);
        this.f123909d = finderCommentEditText;
        this.f123910e = charSequence;
        this.f123911f = frameLayout;
        this.f123912g = view;
        this.f123913h = view2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f123909d.setHint(this.f123910e);
        FrameLayout frameLayout = this.f123911f;
        frameLayout.removeView(this.f123912g);
        frameLayout.removeView(this.f123913h);
        return oh5.f0.f319900a;
    }
}
