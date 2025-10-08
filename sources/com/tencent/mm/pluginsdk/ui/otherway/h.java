package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import tw4.i4;

/* loaded from: classes6.dex */
public final class h implements i4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f180510a;

    public h(t tVar) {
        this.f180510a = tVar;
    }

    @Override // tw4.i4
    public final void a(ImageView imageView, MenuItem menuItem) {
        u uVar = (u) this.f180510a.f180576l.get(Integer.valueOf(menuItem.getItemId()));
        if (uVar != null) {
            if (uVar.h() != 3) {
                imageView.setVisibility(8);
                return;
            }
            int iH = is4.a.h(imageView.getContext(), R.dimen.f36490c9);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.width = iH;
                layoutParams2.height = iH;
                layoutParams2.rightMargin = is4.a.h(imageView.getContext(), R.dimen.f36506cn);
                layoutParams2.bottomMargin = is4.a.h(imageView.getContext(), R.dimen.f36490c9);
            }
            imageView.setBackgroundResource(R.drawable.d3a);
            imageView.setImageResource(R.raw.app_brand_open_material_badge_icon);
        }
    }
}
