package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f125052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f125053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125054f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(boolean z16, WeImageView weImageView, int i16) {
        super(0);
        this.f125052d = z16;
        this.f125053e = weImageView;
        this.f125054f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f125052d;
        WeImageView weImageView = this.f125053e;
        if (z16) {
            weImageView.setIconColor(this.f125054f);
        } else {
            weImageView.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
