package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class c4 implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f97488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f97489b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f97490c;

    public c4(WeImageView weImageView, int i16, int i17) {
        this.f97488a = weImageView;
        this.f97489b = i16;
        this.f97490c = i17;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        if (z16) {
            return;
        }
        this.f97488a.s(this.f97489b, this.f97490c);
    }
}
