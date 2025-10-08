package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class b3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f188808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dp.a f188809e;

    public b3(View view, dp.a aVar) {
        this.f188808d = view;
        this.f188809e = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = this.f188808d;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        int width = view.getWidth();
        dp.a aVar = this.f188809e;
        RelativeLayout relativeLayout = aVar.f215204c;
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        layoutParams.width = width;
        relativeLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout = aVar.f215205d;
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        layoutParams2.width = width;
        linearLayout.setLayoutParams(layoutParams2);
        return true;
    }
}
