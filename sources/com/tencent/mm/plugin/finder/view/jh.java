package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class jh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f124441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRedDotTextView f124442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f124443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f124444g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(Bitmap bitmap, FinderRedDotTextView finderRedDotTextView, String str, int i16) {
        super(0);
        this.f124441d = bitmap;
        this.f124442e = finderRedDotTextView;
        this.f124443f = str;
        this.f124444g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f124443f;
        FinderRedDotTextView finderRedDotTextView = this.f124442e;
        Bitmap bitmap = this.f124441d;
        if (bitmap == null) {
            WeImageView weImageView = finderRedDotTextView.f123632m;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("highLightIcon");
                throw null;
            }
            weImageView.setVisibility(4);
        } else {
            int i16 = FinderRedDotTextView.f123625w;
            boolean zJ = finderRedDotTextView.j(str);
            int i17 = this.f124444g;
            if (zJ) {
                WeImageView weImageView2 = finderRedDotTextView.f123632m;
                if (weImageView2 == null) {
                    kotlin.jvm.internal.o.o("highLightIcon");
                    throw null;
                }
                weImageView2.setIconColor(i17);
            } else {
                WeImageView weImageView3 = finderRedDotTextView.f123632m;
                if (weImageView3 == null) {
                    kotlin.jvm.internal.o.o("highLightIcon");
                    throw null;
                }
                weImageView3.setImageBitmap(bitmap);
                WeImageView weImageView4 = finderRedDotTextView.f123632m;
                if (weImageView4 == null) {
                    kotlin.jvm.internal.o.o("highLightIcon");
                    throw null;
                }
                weImageView4.setIconColor(i17);
            }
            finderRedDotTextView.f123638s = str == null ? "" : str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "getImage resource :" + bitmap + " iconUrl:" + str, null);
        return oh5.f0.f319900a;
    }
}
