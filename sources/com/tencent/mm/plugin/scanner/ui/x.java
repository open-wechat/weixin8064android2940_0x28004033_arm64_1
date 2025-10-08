package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class x extends androidx.viewpager.widget.a implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public final Context f150437d;

    /* renamed from: e, reason: collision with root package name */
    public List f150438e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final Map f150439f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final int f150440g;

    public x(ProductFurtherInfoUI productFurtherInfoUI, Context context) {
        this.f150437d = context;
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        this.f150440g = context.getResources().getColor(R.color.f36063tl);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        ImageView imageViewA;
        if (bitmap == null || bitmap.isRecycled() || x8.K0(str) || (imageViewA = a(str)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new w(this, imageViewA, bitmap));
    }

    public final ImageView a(String str) {
        Map map = this.f150439f;
        if (((HashMap) map).containsKey(str)) {
            return (ImageView) ((HashMap) map).get(str);
        }
        ImageView imageView = new ImageView(this.f150437d);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((HashMap) map).put(str, imageView);
        return imageView;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        viewGroup.removeView((ImageView) obj);
        String str = (String) this.f150438e.get(i16);
        HashMap map = (HashMap) this.f150439f;
        if (map.containsKey(str)) {
            map.remove(str);
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f150438e.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        String str = (String) this.f150438e.get(i16);
        ImageView imageViewA = a(str);
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        go3.j3 j3Var = new go3.j3(str);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(j3Var);
        if (bitmapD == null || bitmapD.isRecycled()) {
            imageViewA.setImageBitmap(null);
            imageViewA.setBackgroundColor(this.f150440g);
        } else {
            imageViewA.setImageBitmap(bitmapD);
            imageViewA.setBackgroundColor(0);
        }
        try {
            viewGroup.addView(imageViewA);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProductFurtherInfoUI", "Add view failed: " + e16.getMessage(), null);
        }
        return imageViewA;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
