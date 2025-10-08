package com.tencent.mm.ui.contact;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class p1 extends BaseAdapter {

    /* renamed from: d */
    public ArrayList f194139d;

    /* renamed from: e */
    public final /* synthetic */ ContactRemarkImagePreviewUI f194140e;

    public p1(ContactRemarkImagePreviewUI contactRemarkImagePreviewUI) {
        this.f194140e = contactRemarkImagePreviewUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f194139d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        ArrayList arrayList = this.f194139d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        q1 q1Var;
        View viewInflate;
        float f16;
        ContactRemarkImagePreviewUI contactRemarkImagePreviewUI = this.f194140e;
        if (view == null) {
            viewInflate = View.inflate(contactRemarkImagePreviewUI, R.layout.a2n, null);
            q1Var = new q1(contactRemarkImagePreviewUI, null);
            q1Var.f194187a = (MultiTouchImageView) viewInflate.findViewById(R.id.h88);
            viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            viewInflate.setTag(q1Var);
        } else {
            q1Var = (q1) view.getTag();
            viewInflate = view;
        }
        q1Var.f194187a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        MultiTouchImageView multiTouchImageView = q1Var.f194187a;
        Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a((String) this.f194139d.get(i16), is4.a.g(contactRemarkImagePreviewUI));
        if (bitmapA != null) {
            int width = contactRemarkImagePreviewUI.f193431f.getWidth();
            int height = contactRemarkImagePreviewUI.f193431f.getHeight();
            Matrix matrix = new Matrix();
            matrix.reset();
            float width2 = bitmapA.getWidth() / bitmapA.getHeight();
            if (bitmapA.getHeight() / bitmapA.getWidth() >= 2.0f && bitmapA.getHeight() >= 480) {
                float f17 = width;
                float width3 = f17 / bitmapA.getWidth();
                if (bitmapA.getWidth() / f17 > 1.0d) {
                    matrix.postScale(width3, width3);
                    bitmapA.getHeight();
                    matrix.postTranslate((f17 - (bitmapA.getWidth() * width3)) / 2.0f, 0.0f);
                } else {
                    matrix.postScale(1.0f, 1.0f);
                    matrix.postTranslate((width - bitmapA.getWidth()) / 2, 0.0f);
                }
            } else if (width2 < 2.0f || bitmapA.getWidth() < 480) {
                float f18 = width;
                float width4 = f18 / bitmapA.getWidth();
                float f19 = height;
                float height2 = f19 / bitmapA.getHeight();
                if (width4 >= height2) {
                    width4 = height2;
                }
                float width5 = bitmapA.getWidth() / f18;
                float height3 = bitmapA.getHeight() / f19;
                if (width5 <= height3) {
                    width5 = height3;
                }
                if (width5 > 1.0d) {
                    matrix.postScale(width4, width4);
                    f16 = width4;
                } else {
                    f16 = 1.0f;
                }
                matrix.postTranslate((f18 - (bitmapA.getWidth() * f16)) / 2.0f, (f19 - (bitmapA.getHeight() * f16)) / 2.0f);
            } else {
                float height4 = bitmapA.getHeight() / 480.0f;
                float height5 = 480.0f / bitmapA.getHeight();
                if (height4 > 1.0d) {
                    matrix.postScale(height4, height5);
                    matrix.postTranslate(0.0f, (height - 480) / 2);
                } else {
                    matrix.postScale(1.0f, 1.0f);
                    matrix.postTranslate(0.0f, (height - bitmapA.getHeight()) / 2);
                }
            }
            multiTouchImageView.setImageMatrix(matrix);
            int width6 = bitmapA.getWidth();
            int height6 = bitmapA.getHeight();
            multiTouchImageView.f186055o = width6;
            multiTouchImageView.f186056p = height6;
            multiTouchImageView.setImageBitmap(bitmapA);
        }
        return viewInflate;
    }
}
