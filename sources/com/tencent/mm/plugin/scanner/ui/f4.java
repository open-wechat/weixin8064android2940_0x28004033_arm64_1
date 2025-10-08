package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public class f4 extends BaseAdapter {

    /* renamed from: d */
    public Bitmap f150208d;

    /* renamed from: e */
    public final /* synthetic */ TranslationResultUI f150209e;

    public f4(TranslationResultUI translationResultUI, x3 x3Var) {
        this.f150209e = translationResultUI;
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
        TranslationResultUI translationResultUI = this.f150209e;
        if (translationResultUI.f150148r == null) {
            translationResultUI.f150148r = new MultiTouchImageView(translationResultUI, 0, 0);
            translationResultUI.f150148r.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            translationResultUI.f150148r.i();
        }
        Bitmap bitmap = this.f150208d;
        if (bitmap != null) {
            translationResultUI.f150148r.setImageBitmap(bitmap);
            MultiTouchImageView multiTouchImageView = translationResultUI.f150148r;
            int width = this.f150208d.getWidth();
            int height = this.f150208d.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
        }
        return translationResultUI.f150148r;
    }
}
