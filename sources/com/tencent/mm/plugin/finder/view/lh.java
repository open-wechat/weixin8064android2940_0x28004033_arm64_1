package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class lh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f124577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRedDotTextView f124578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f124579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh(boolean z16, FinderRedDotTextView finderRedDotTextView, int i16) {
        super(0);
        this.f124577d = z16;
        this.f124578e = finderRedDotTextView;
        this.f124579f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f124577d;
        FinderRedDotTextView finderRedDotTextView = this.f124578e;
        if (z16) {
            WeImageView weImageView = finderRedDotTextView.f123632m;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("highLightIcon");
                throw null;
            }
            weImageView.setIconColor(this.f124579f);
        } else {
            WeImageView weImageView2 = finderRedDotTextView.f123632m;
            if (weImageView2 == null) {
                kotlin.jvm.internal.o.o("highLightIcon");
                throw null;
            }
            weImageView2.setVisibility(4);
        }
        return oh5.f0.f319900a;
    }
}
