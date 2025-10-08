package com.tencent.mm.plugin.fav.ui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class r3 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final SparseBooleanArray f95706d = new SparseBooleanArray();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95707e;

    public r3(FavImgGalleryUI favImgGalleryUI, h3 h3Var) {
        this.f95707e = favImgGalleryUI;
    }

    public final void a(t3 t3Var, Bitmap bitmap, String str) {
        t3Var.f95773d.setVisibility(8);
        t3Var.f95774e.setVisibility(8);
        t3Var.f95772c.setVisibility(8);
        View view = t3Var.f95770a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealSuc", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealSuc", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        t3Var.f95775f.setVisibility(8);
        f(t3Var, bitmap, str);
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.plugin.fav.ui.gallery.c getItem(int i16) {
        FavImgGalleryUI favImgGalleryUI = this.f95707e;
        if (i16 < favImgGalleryUI.f94816h.size()) {
            return (com.tencent.mm.plugin.fav.ui.gallery.c) favImgGalleryUI.f94816h.get(i16);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavImgGalleryUI", "get item fail, position %d error", Integer.valueOf(i16));
        return null;
    }

    public final Bitmap d(com.tencent.mm.plugin.fav.ui.gallery.c cVar) {
        Bitmap bitmapU;
        return (cVar == null || (bitmapU = cVar.u()) == null) ? ao.b.decodeResource(this.f95707e.getResources(), R.raw.download_image_icon, null) : bitmapU;
    }

    public final void f(t3 t3Var, Bitmap bitmap, String str) {
        Object obj;
        FavImgGalleryUI favImgGalleryUI = this.f95707e;
        int width = t3Var.f95771b.getWidth();
        int height = t3Var.f95771b.getHeight();
        Matrix matrix = new Matrix();
        matrix.reset();
        float width2 = bitmap.getWidth() / bitmap.getHeight();
        float f16 = 1.0f;
        if (bitmap.getHeight() / bitmap.getWidth() >= 2.0f && bitmap.getHeight() >= 480) {
            float f17 = width;
            float width3 = f17 / bitmap.getWidth();
            if (bitmap.getWidth() / f17 > 1.0d) {
                matrix.postScale(width3, width3);
                bitmap.getHeight();
                matrix.postTranslate((f17 - (bitmap.getWidth() * width3)) / 2.0f, 0.0f);
            } else {
                matrix.postScale(1.0f, 1.0f);
                matrix.postTranslate((width - bitmap.getWidth()) / 2, 0.0f);
            }
        } else if (width2 < 2.0f || bitmap.getWidth() < 480) {
            float f18 = width;
            float width4 = f18 / bitmap.getWidth();
            float f19 = height;
            float height2 = f19 / bitmap.getHeight();
            if (width4 >= height2) {
                width4 = height2;
            }
            float width5 = bitmap.getWidth() / f18;
            float height3 = bitmap.getHeight() / f19;
            if (width5 <= height3) {
                width5 = height3;
            }
            if (width5 > 1.0d) {
                matrix.postScale(width4, width4);
                f16 = width4;
            }
            matrix.postTranslate((f18 - (bitmap.getWidth() * f16)) / 2.0f, (f19 - (bitmap.getHeight() * f16)) / 2.0f);
        } else {
            float height4 = bitmap.getHeight() / 480.0f;
            float height5 = 480.0f / bitmap.getHeight();
            if (height4 > 1.0d) {
                matrix.postScale(height4, height5);
                matrix.postTranslate(0.0f, (height - 480) / 2);
            } else {
                matrix.postScale(1.0f, 1.0f);
                matrix.postTranslate(0.0f, (height - bitmap.getHeight()) / 2);
            }
        }
        t3Var.f95771b.setImageMatrix(matrix);
        MultiTouchImageView multiTouchImageView = t3Var.f95771b;
        int width6 = bitmap.getWidth();
        int height6 = bitmap.getHeight();
        multiTouchImageView.f186055o = width6;
        multiTouchImageView.f186056p = height6;
        t3Var.f95771b.setMaxZoomDoubleTab(true);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            t3Var.f95771b.setImageBitmap(bitmap);
            return;
        }
        try {
            com.tencent.mm.plugin.gif.k kVar = new com.tencent.mm.plugin.gif.k(str);
            t3Var.f95771b.setGifDrawable(kVar);
            MultiTouchImageView multiTouchImageView2 = t3Var.f95771b;
            int iB = is4.a.B(favImgGalleryUI.getContext());
            multiTouchImageView2.f186062u = is4.a.k(favImgGalleryUI.getContext());
            multiTouchImageView2.f186061t = iB;
            MultiTouchImageView multiTouchImageView3 = t3Var.f95771b;
            int intrinsicWidth = kVar.getIntrinsicWidth();
            int intrinsicHeight = kVar.getIntrinsicHeight();
            multiTouchImageView3.f186055o = intrinsicWidth;
            multiTouchImageView3.f186056p = intrinsicHeight;
            MultiTouchImageView multiTouchImageView4 = t3Var.f95771b;
            if (multiTouchImageView4.f186057p0 && (obj = multiTouchImageView4.f186066x0) != null) {
                ((y05.e) obj).start();
            }
            t3Var.f95771b.h();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavImgGalleryUI", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
            t3Var.f95771b.setImageBitmap(bitmap);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f95707e.f94816h.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        t3 t3Var;
        View viewInflate;
        FavImgGalleryUI favImgGalleryUI = this.f95707e;
        if (view == null) {
            t3Var = new t3(favImgGalleryUI, null);
            viewInflate = View.inflate(favImgGalleryUI.getContext(), R.layout.ab8, null);
            t3Var.f95770a = viewInflate.findViewById(R.id.h9e);
            t3Var.f95771b = (MultiTouchImageView) viewInflate.findViewById(R.id.h88);
            t3Var.f95773d = (ProgressBar) viewInflate.findViewById(R.id.d4_);
            t3Var.f95772c = (ImageView) viewInflate.findViewById(R.id.f43475o70);
            t3Var.f95774e = (TextView) viewInflate.findViewById(R.id.d4a);
            t3Var.f95775f = (LinearLayout) viewInflate.findViewById(R.id.du_);
            ((TextView) viewInflate.findViewById(R.id.dua)).setText(R.string.c_q);
            viewInflate.setTag(t3Var);
        } else {
            t3Var = (t3) view.getTag();
            viewInflate = view;
        }
        viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        com.tencent.mm.plugin.fav.ui.gallery.c item = getItem(i16);
        SparseBooleanArray sparseBooleanArray = this.f95706d;
        boolean z16 = sparseBooleanArray.get(i16, true);
        sparseBooleanArray.put(i16, false);
        Bitmap bitmapD = item.d(z16);
        if (item.p() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "index %d item favid %d, localid %d, itemStatus %d", Integer.valueOf(i16), Integer.valueOf(item.o()), Long.valueOf(item.s()), Integer.valueOf(item.r()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "item dataId %s, item data url %s, key %s, fullsize %d, thumb url %s, key %s, thumb size %d", item.i(), item.f(), item.e(), Long.valueOf(item.q()), item.h(), item.g(), Long.valueOf(item.v()));
        if (bitmapD != null) {
            favImgGalleryUI.enableOptionMenu(true);
            if (com.tencent.mm.sdk.platformtools.y1.c(item.j())) {
                a(t3Var, bitmapD, item.j());
            } else {
                a(t3Var, bitmapD, "");
            }
            return viewInflate;
        }
        favImgGalleryUI.enableOptionMenu(false);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavImgGalleryUI", "get big image fail", null);
        vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ma().B8(item.i());
        if (s1VarB8 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "fav cdnInfo status %d", Integer.valueOf(s1VarB8.field_status));
            t3Var.f95773d.setVisibility(0);
            t3Var.f95774e.setVisibility(0);
            t3Var.f95772c.setVisibility(0);
            View view2 = t3Var.f95770a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealDownloading", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;Lcom/tencent/mm/plugin/fav/api/FavCdnInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealDownloading", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;Lcom/tencent/mm/plugin/fav/api/FavCdnInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t3Var.f95772c.setImageBitmap(d(item));
            int i17 = s1VarB8.field_totalLen > 0 ? ((s1VarB8.field_offset * 100) / r1) - 1 : 0;
            int i18 = i17 >= 0 ? i17 : 0;
            t3Var.f95773d.setProgress(i18);
            t3Var.f95774e.setText(i18 + "%");
            return viewInflate;
        }
        t3Var.f95775f.setVisibility(8);
        if (item.o() < 0) {
            t3Var.f95773d.setVisibility(0);
            t3Var.f95774e.setVisibility(0);
            t3Var.f95772c.setVisibility(0);
            View view3 = t3Var.f95770a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t3Var.f95772c.setImageBitmap(d(item));
            t3Var.f95773d.setProgress(0);
            t3Var.f95774e.setText("0%");
        } else {
            t3Var.f95773d.setVisibility(8);
            t3Var.f95774e.setVisibility(8);
            t3Var.f95772c.setVisibility(8);
            View view4 = t3Var.f95770a;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/FavImgGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (item.l() != 0) {
                t3Var.f95775f.setVisibility(0);
            }
            f(t3Var, d(item), "");
        }
        return viewInflate;
    }
}
