package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public class d1 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ CardGiftImageUI f89597d;

    public d1(CardGiftImageUI cardGiftImageUI, u0 u0Var) {
        this.f89597d = cardGiftImageUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        MultiTouchImageView multiTouchImageView;
        Bitmap bitmapDa = ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).da(this.f89597d.f89431f);
        if (bitmapDa == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CardGiftImageUI", "get image fail", null);
            if (view != null && !(view instanceof MultiTouchImageView)) {
                return view;
            }
            View viewInflate = View.inflate(viewGroup.getContext(), R.layout.q_, null);
            ((ImageView) viewInflate.findViewById(R.id.h9o)).setImageResource(R.raw.download_image_icon);
            viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            return viewInflate;
        }
        Context context = viewGroup.getContext();
        if (view == null || !(view instanceof MultiTouchImageView)) {
            multiTouchImageView = new MultiTouchImageView(context, bitmapDa.getWidth(), bitmapDa.getHeight());
        } else {
            multiTouchImageView = (MultiTouchImageView) view;
            int width = bitmapDa.getWidth();
            int height = bitmapDa.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
        }
        multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        multiTouchImageView.setImageBitmap(bitmapDa);
        multiTouchImageView.setMaxZoomDoubleTab(true);
        return multiTouchImageView;
    }
}
