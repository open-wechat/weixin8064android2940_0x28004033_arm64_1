package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class f0 extends c2 {

    /* renamed from: d */
    public final ArrayList f140209d;

    /* renamed from: e */
    public g0 f140210e;

    /* renamed from: f */
    public int f140211f;

    /* renamed from: g */
    public int f140212g;

    /* renamed from: h */
    public View f140213h;

    /* renamed from: i */
    public View f140214i;

    /* renamed from: m */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140215m;

    public f0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend, ArrayList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f140215m = recyclerThumbSeekBarExtend;
        this.f140209d = dataList;
        this.f140210e = new g0(recyclerThumbSeekBarExtend);
        int i16 = recyclerThumbSeekBarExtend.f140092n;
        this.f140211f = i16;
        this.f140212g = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f140209d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((e0) this.f140209d.get(i16)).f140207c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        Bitmap bitmap;
        h0 vh6 = (h0) h3Var;
        kotlin.jvm.internal.o.g(vh6, "vh");
        int itemViewType = getItemViewType(i16);
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140215m;
        if (itemViewType == recyclerThumbSeekBarExtend.f140103y || getItemViewType(i16) == recyclerThumbSeekBarExtend.f140104z) {
            if (i16 == 0) {
                vh6.itemView.setMinimumWidth(this.f140211f);
            } else {
                vh6.itemView.setMinimumWidth(this.f140212g);
            }
            vh6.itemView.setBackgroundColor(0);
            vh6.itemView.setMinimumHeight(recyclerThumbSeekBarExtend.f140087f);
            return;
        }
        ArrayList arrayList = this.f140209d;
        int iB = fi5.d.b((((e0) arrayList.get(i16)).f140206b / recyclerThumbSeekBarExtend.f140098t) * recyclerThumbSeekBarExtend.f140088g);
        ImageView imageView = vh6.f140226d;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = iB;
        }
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
        m2.j("RecyclerThumbSeekBar", "onBindViewHolder pos:" + i16 + " time:" + ((e0) arrayList.get(i16)).f140205a + " width:" + iB + " thumbWidth:" + recyclerThumbSeekBarExtend.f140088g, null);
        g0 g0Var = this.f140210e;
        if (g0Var == null) {
            m2.e("RecyclerThumbSeekBar", "onBindViewHolder ImageLoader invoked after released.", null);
            return;
        }
        int i17 = ((e0) arrayList.get(i16)).f140205a;
        if (imageView == null || i17 < 0) {
            return;
        }
        int i18 = g0Var.f140222e.f140086e;
        int i19 = i17 > i18 ? i18 : i17;
        m2.j("RecyclerThumbSeekBar", "loadImageAsync() called with: time = [" + i19 + "], view = [" + imageView + ']', null);
        Object tag = imageView.getTag();
        d0 d0Var = (tag == null || !(tag instanceof d0)) ? null : (d0) tag;
        if (d0Var != null && d0Var.f140198d == i19) {
            m2.j("RecyclerThumbSeekBar", "SimpleImageLoader.loadImageAsync time equals %d return directly", Integer.valueOf(i19));
            return;
        }
        if (d0Var != null) {
            d0Var.f140202h = true;
        }
        if (imageView.getDrawable() == null || !(imageView.getDrawable() instanceof BitmapDrawable)) {
            bitmap = null;
        } else {
            Drawable drawable = imageView.getDrawable();
            kotlin.jvm.internal.o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        }
        imageView.setImageBitmap(null);
        d0 d0Var2 = new d0(g0Var.f140222e, i19, imageView, bitmap, g0Var.f140218a);
        imageView.setTag(d0Var2);
        int i26 = g0Var.f140221d;
        int i27 = i26 % g0Var.f140219b;
        g0Var.f140221d = i26 + 1;
        q3[] q3VarArr = g0Var.f140220c;
        if (q3VarArr[i27] == null) {
            return;
        }
        q3 q3Var = q3VarArr[i27];
        kotlin.jvm.internal.o.d(q3Var);
        new q3(q3Var.getSerial()).post(d0Var2);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140215m;
        if (i16 == recyclerThumbSeekBarExtend.f140103y || i16 == recyclerThumbSeekBarExtend.f140104z) {
            View view = new View(recyclerThumbSeekBarExtend.getContext());
            if (i16 == recyclerThumbSeekBarExtend.f140103y) {
                this.f140213h = view;
            } else {
                this.f140214i = view;
            }
            return new h0(recyclerThumbSeekBarExtend, view, i16);
        }
        ImageView imageView = new ImageView(recyclerThumbSeekBarExtend.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setMinimumWidth(recyclerThumbSeekBarExtend.f140088g);
        imageView.setMinimumHeight(recyclerThumbSeekBarExtend.f140087f);
        LinearLayout linearLayout = new LinearLayout(recyclerThumbSeekBarExtend.getContext());
        linearLayout.addView(imageView, recyclerThumbSeekBarExtend.f140088g, recyclerThumbSeekBarExtend.f140087f);
        return new h0(recyclerThumbSeekBarExtend, linearLayout, recyclerThumbSeekBarExtend.A);
    }

    public final void v(boolean z16, int i16) {
        if (z16) {
            View view = this.f140213h;
            if (view != null) {
                kotlin.jvm.internal.o.d(view);
                view.setMinimumWidth(i16);
            }
            RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140215m;
            RecyclerView recyclerView = recyclerThumbSeekBarExtend.f140094p;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.d(linearLayoutManager);
            if (linearLayoutManager.w() == 0) {
                RecyclerView recyclerView2 = recyclerThumbSeekBarExtend.f140094p;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                recyclerView2.scrollBy(i16 - this.f140211f, 0);
            }
            this.f140211f = i16;
        } else {
            this.f140212g = i16;
            View view2 = this.f140214i;
            if (view2 != null) {
                kotlin.jvm.internal.o.d(view2);
                view2.setMinimumWidth(this.f140212g);
            }
        }
        m2.j("RecyclerThumbSeekBar", "setCanScrollOverLength left:%B length:%d headLength:%d tailLength:%d", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(this.f140211f), Integer.valueOf(this.f140212g));
    }
}
