package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class kh implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ FinderRedDotTextView f124498a;

    /* renamed from: b */
    public final /* synthetic */ String f124499b;

    /* renamed from: c */
    public final /* synthetic */ int f124500c;

    public kh(FinderRedDotTextView finderRedDotTextView, String str, int i16) {
        this.f124498a = finderRedDotTextView;
        this.f124499b = str;
        this.f124500c = i16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new jh((Bitmap) obj, this.f124498a, this.f124499b, this.f124500c));
    }
}
