package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class z extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public a0 f140308d;

    /* renamed from: e, reason: collision with root package name */
    public int f140309e;

    /* renamed from: f, reason: collision with root package name */
    public int f140310f;

    /* renamed from: g, reason: collision with root package name */
    public View f140311g;

    /* renamed from: h, reason: collision with root package name */
    public View f140312h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBar f140313i;

    public z(RecyclerThumbSeekBar recyclerThumbSeekBar, q qVar) {
        this.f140313i = recyclerThumbSeekBar;
        this.f140308d = new a0(recyclerThumbSeekBar);
        int i16 = recyclerThumbSeekBar.f140079q;
        this.f140309e = i16;
        this.f140310f = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        if (this.f140313i.f140071f <= 0) {
            return 0;
        }
        return Math.max(0, (int) Math.floor(r1 / r0.f140070e)) + 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            return 1;
        }
        return i16 == getItemCount() - 1 ? 2 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b0 b0Var = (b0) h3Var;
        int itemViewType = getItemViewType(i16);
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140313i;
        if (itemViewType == 1 || getItemViewType(i16) == 2) {
            if (i16 == 0) {
                b0Var.itemView.setMinimumWidth(this.f140309e);
            } else {
                b0Var.itemView.setMinimumWidth(this.f140310f);
            }
            b0Var.itemView.setBackgroundColor(0);
            b0Var.itemView.setMinimumHeight(recyclerThumbSeekBar.f140072g);
            return;
        }
        a0 a0Var = this.f140308d;
        if (a0Var == null) {
            m2.e("RecyclerThumbSeekBar", "onBindViewHolder ImageLoader invoked after released.", null);
            return;
        }
        int i17 = i16 * recyclerThumbSeekBar.f140070e;
        ImageView imageView = b0Var.f140183d;
        if (imageView == null || i17 < 0) {
            return;
        }
        int i18 = a0Var.f140177e.f140071f;
        int i19 = i17 > i18 ? i18 : i17;
        m2.j("RecyclerThumbSeekBar", "loadImageAsync() called with: time = [" + i19 + "], view = [" + imageView + "]", null);
        Object tag = imageView.getTag();
        y yVar = (tag == null || !(tag instanceof y)) ? null : (y) tag;
        if (yVar != null && yVar.f140301d == i19) {
            m2.j("RecyclerThumbSeekBar", "SimpleImageLoader.loadImageAsync time equals %d return directly", Integer.valueOf(i19));
            return;
        }
        if (yVar != null) {
            yVar.f140303f = true;
        }
        Bitmap bitmap = (imageView.getDrawable() == null || !(imageView.getDrawable() instanceof BitmapDrawable)) ? null : ((BitmapDrawable) imageView.getDrawable()).getBitmap();
        imageView.setImageBitmap(null);
        y yVar2 = new y(a0Var.f140177e, i19, imageView, bitmap, a0Var.f140173a);
        imageView.setTag(yVar2);
        int i26 = a0Var.f140176d;
        int i27 = i26 % a0Var.f140174b;
        a0Var.f140176d = i26 + 1;
        q3[] q3VarArr = a0Var.f140175c;
        if (q3VarArr[i27] == null) {
            return;
        }
        new q3(q3VarArr[i27].getSerial()).post(yVar2);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140313i;
        if (i16 == 1 || i16 == 2) {
            View view = new View(recyclerThumbSeekBar.getContext());
            if (i16 == 1) {
                this.f140311g = view;
            } else {
                this.f140312h = view;
            }
            return new b0(recyclerThumbSeekBar, view, 1);
        }
        ImageView imageView = new ImageView(recyclerThumbSeekBar.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setMinimumWidth(recyclerThumbSeekBar.f140073h);
        imageView.setMinimumHeight(recyclerThumbSeekBar.f140072g);
        LinearLayout linearLayout = new LinearLayout(recyclerThumbSeekBar.getContext());
        linearLayout.addView(imageView, recyclerThumbSeekBar.f140073h, recyclerThumbSeekBar.f140072g);
        return new b0(recyclerThumbSeekBar, linearLayout, 0);
    }

    public void v(boolean z16, int i16) {
        if (!z16) {
            this.f140310f = i16;
            View view = this.f140312h;
            if (view != null) {
                view.setMinimumWidth(i16);
                return;
            }
            return;
        }
        View view2 = this.f140311g;
        if (view2 != null) {
            view2.setMinimumWidth(i16);
        }
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140313i;
        if (((LinearLayoutManager) recyclerThumbSeekBar.f140076n.getLayoutManager()).w() == 0) {
            recyclerThumbSeekBar.f140076n.scrollBy(i16 - this.f140309e, 0);
        }
        this.f140309e = i16;
    }
}
