package com.tencent.mm.ui.contact;

import android.content.res.Resources;

/* loaded from: classes4.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CategoryTipView f194087e;

    public n0(CategoryTipView categoryTipView, int i16) {
        this.f194087e = categoryTipView;
        this.f194086d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = CategoryTipView.f193403h;
        CategoryTipView categoryTipView = this.f194087e;
        categoryTipView.a(this.f194086d);
        categoryTipView.invalidate();
    }
}
