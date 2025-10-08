package com.tencent.mm.plugin.component.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class m0 extends BaseAdapter {

    /* renamed from: d */
    public List f91173d = new LinkedList();

    public m0(d0 d0Var) {
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public qp1.a getItem(int i16) {
        return (qp1.a) this.f91173d.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f91173d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        MultiTouchImageView multiTouchImageView;
        Bitmap bitmapF = t1.f(((qp1.c) getItem(i16)).f338708s, null);
        if (bitmapF == null) {
            m2.s("MicroMsg.Editor.EditorImageUI", "get image fail", null);
            if (view == null || (view instanceof MultiTouchImageView)) {
                view = View.inflate(viewGroup.getContext(), R.layout.a5i, null);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.crq);
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.download_image_icon);
            view.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            return view;
        }
        Context context = viewGroup.getContext();
        if (view == null || !(view instanceof MultiTouchImageView)) {
            multiTouchImageView = new MultiTouchImageView(context, bitmapF.getWidth(), bitmapF.getHeight());
        } else {
            multiTouchImageView = (MultiTouchImageView) view;
            int width = bitmapF.getWidth();
            int height = bitmapF.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
        }
        multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        multiTouchImageView.setImageBitmap(bitmapF);
        multiTouchImageView.setMaxZoomDoubleTab(true);
        return multiTouchImageView;
    }
}
