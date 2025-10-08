package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class ra extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f124909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f124910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f124911f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f124912g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(Bitmap bitmap, WeImageView weImageView, int i16, String str) {
        super(0);
        this.f124909d = bitmap;
        this.f124910e = weImageView;
        this.f124911f = i16;
        this.f124912g = str;
    }

    @Override // di5.a
    public Object invoke() {
        WeImageView weImageView = this.f124910e;
        Bitmap bitmap = this.f124909d;
        if (bitmap == null) {
            weImageView.setVisibility(8);
        } else {
            weImageView.setImageBitmap(bitmap);
            weImageView.setIconColor(this.f124911f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", "getImage resource :" + bitmap + " iconUrl:" + this.f124912g, null);
        return oh5.f0.f319900a;
    }
}
