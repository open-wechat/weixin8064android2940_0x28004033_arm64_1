package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class ua implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f125125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeImageView f125126b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f125127c;

    public ua(String str, WeImageView weImageView, int i16) {
        this.f125125a = str;
        this.f125126b = weImageView;
        this.f125127c = i16;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", "setImageDownloadListener iconUrl:" + this.f125125a + " success\uff1a" + z16, null);
        ah0.v.V(new ta(z16, this.f125126b, this.f125127c));
    }
}
