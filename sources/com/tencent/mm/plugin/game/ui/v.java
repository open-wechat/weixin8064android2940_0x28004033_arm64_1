package com.tencent.mm.plugin.game.ui;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final /* synthetic */ GameBannerView f133339d;

    public v(GameBannerView gameBannerView, t tVar) {
        this.f133339d = gameBannerView;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        int size = i16 % this.f133339d.f132231i.size();
        viewGroup.removeView((View) obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "destroyItem : new positon = %d, now position = %d", Integer.valueOf(size), Integer.valueOf(i16));
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        GameBannerView gameBannerView = this.f133339d;
        return gameBannerView.f132231i.size() <= 1 ? gameBannerView.f132231i.size() : gameBannerView.f132231i.size() * 1000 * 2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        GameBannerView gameBannerView = this.f133339d;
        int size = i16 % gameBannerView.f132231i.size();
        View viewInflate = View.inflate(gameBannerView.f132226d, R.layout.bdz, null);
        viewInflate.setTag(gameBannerView.f132231i.get(size));
        viewInflate.setOnClickListener(gameBannerView);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gim);
        String str = ((u) gameBannerView.f132231i.get(size)).f133323b;
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || !(drawable instanceof h3)) {
            imageView.setImageDrawable(new h3(str, null));
        } else {
            ((h3) drawable).a(str);
        }
        try {
            viewGroup.addView(viewInflate, 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameBannerView", "add view failed, " + e16.getMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "instantiateItem : new positon = %d, now position = %d", Integer.valueOf(size), Integer.valueOf(i16));
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
