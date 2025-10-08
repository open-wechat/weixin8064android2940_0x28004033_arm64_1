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

/* loaded from: classes3.dex */
public final class y2 extends BaseAdapter {

    /* renamed from: d */
    public ArrayList f194305d;

    /* renamed from: e */
    public final /* synthetic */ ContactSayHiImagePreviewUI f194306e;

    public y2(ContactSayHiImagePreviewUI contactSayHiImagePreviewUI) {
        this.f194306e = contactSayHiImagePreviewUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f194305d;
        if (arrayList == null) {
            return 0;
        }
        kotlin.jvm.internal.o.d(arrayList);
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        ArrayList arrayList = this.f194305d;
        if (arrayList == null) {
            return 0;
        }
        kotlin.jvm.internal.o.d(arrayList);
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        z2 z2Var;
        View viewInflate;
        kotlin.jvm.internal.o.g(parent, "parent");
        ContactSayHiImagePreviewUI contactSayHiImagePreviewUI = this.f194306e;
        if (view == null) {
            viewInflate = View.inflate(contactSayHiImagePreviewUI, R.layout.a2n, null);
            z2Var = new z2(contactSayHiImagePreviewUI);
            View viewFindViewById = viewInflate.findViewById(R.id.h88);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.ui.base.MultiTouchImageView");
            z2Var.f194318a = (MultiTouchImageView) viewFindViewById;
            viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            viewInflate.setTag(z2Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.contact.ContactSayHiImagePreviewUI.ViewHolder");
            z2Var = (z2) tag;
            viewInflate = view;
        }
        MultiTouchImageView multiTouchImageView = z2Var.f194318a;
        kotlin.jvm.internal.o.d(multiTouchImageView);
        multiTouchImageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        MultiTouchImageView multiTouchImageView2 = z2Var.f194318a;
        kotlin.jvm.internal.o.d(multiTouchImageView2);
        ArrayList arrayList = this.f194305d;
        kotlin.jvm.internal.o.d(arrayList);
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a((String) obj, is4.a.g(contactSayHiImagePreviewUI));
        if (bitmapA != null) {
            View view2 = contactSayHiImagePreviewUI.f193488f;
            kotlin.jvm.internal.o.d(view2);
            int width = view2.getWidth();
            View view3 = contactSayHiImagePreviewUI.f193488f;
            kotlin.jvm.internal.o.d(view3);
            int height = view3.getHeight();
            Matrix matrix = new Matrix();
            matrix.reset();
            float width2 = bitmapA.getWidth() / bitmapA.getHeight();
            float f16 = 1.0f;
            if (bitmapA.getHeight() / bitmapA.getWidth() >= 2.0f && bitmapA.getHeight() >= 480) {
                float f17 = width;
                float width3 = f17 / bitmapA.getWidth();
                if (bitmapA.getWidth() / f17 > 1.0d) {
                    matrix.postScale(width3, width3);
                    bitmapA.getHeight();
                    matrix.postTranslate((f17 - (bitmapA.getWidth() * width3)) / 2, 0.0f);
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
                }
                float f26 = 2;
                matrix.postTranslate((f18 - (bitmapA.getWidth() * f16)) / f26, (f19 - (bitmapA.getHeight() * f16)) / f26);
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
            multiTouchImageView2.setImageMatrix(matrix);
            int width6 = bitmapA.getWidth();
            int height6 = bitmapA.getHeight();
            multiTouchImageView2.f186055o = width6;
            multiTouchImageView2.f186056p = height6;
            multiTouchImageView2.setImageBitmap(bitmapA);
        }
        return viewInflate;
    }
}
