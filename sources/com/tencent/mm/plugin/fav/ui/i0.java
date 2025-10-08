package com.tencent.mm.plugin.fav.ui;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class i0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f95504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f95505e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f95506f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f95507g;

    public i0(FavBaseUI favBaseUI, TextView textView, TextView textView2, TextView textView3) {
        this.f95507g = favBaseUI;
        this.f95504d = textView;
        this.f95505e = textView2;
        this.f95506f = textView3;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        FavBaseUI favBaseUI = this.f95507g;
        favBaseUI.f94740t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = favBaseUI.f94740t.findViewById(R.id.dx5).getWidth() / 3;
        if (width > 0) {
            TextView textView = this.f95504d;
            if (textView.getWidth() < width) {
                this.f95505e.setWidth(width);
                textView.setWidth(width);
                this.f95506f.setWidth(width);
            }
        }
    }
}
