package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import com.tencent.mm.plugin.scanner.ui.ScanTranslationCaptureUI;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes11.dex */
public class x2 extends BaseAdapter {

    /* renamed from: d */
    public Bitmap f150444d;

    /* renamed from: e */
    public final /* synthetic */ ScanTranslationCaptureUI f150445e;

    public x2(ScanTranslationCaptureUI scanTranslationCaptureUI, ScanTranslationCaptureUI.AnonymousClass1 anonymousClass1) {
        this.f150445e = scanTranslationCaptureUI;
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
        if (view == null) {
            multiTouchImageView = new MultiTouchImageView(this.f150445e, 0, 0);
            multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        } else {
            multiTouchImageView = (MultiTouchImageView) view;
        }
        Bitmap bitmap = this.f150444d;
        if (bitmap != null) {
            multiTouchImageView.setImageBitmap(bitmap);
            int width = this.f150444d.getWidth();
            int height = this.f150444d.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
            multiTouchImageView.i();
        }
        return multiTouchImageView;
    }
}
