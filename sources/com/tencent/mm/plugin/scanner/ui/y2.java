package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public final class y2 extends BaseAdapter {

    /* renamed from: d */
    public Bitmap f150450d;

    /* renamed from: e */
    public final /* synthetic */ ScanTranslationResultUI f150451e;

    public y2(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150451e = scanTranslationResultUI;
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
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        if (view == null) {
            multiTouchImageView = new MultiTouchImageView(this.f150451e.getContext(), 0, 0);
            multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        } else {
            multiTouchImageView = (MultiTouchImageView) view;
        }
        Bitmap bitmap = this.f150450d;
        if (bitmap != null) {
            multiTouchImageView.setImageBitmap(bitmap);
            Bitmap bitmap2 = this.f150450d;
            kotlin.jvm.internal.o.d(bitmap2);
            int width = bitmap2.getWidth();
            Bitmap bitmap3 = this.f150450d;
            kotlin.jvm.internal.o.d(bitmap3);
            int height = bitmap3.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
            multiTouchImageView.i();
        }
        return multiTouchImageView;
    }
}
