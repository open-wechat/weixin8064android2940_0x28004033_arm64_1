package com.tencent.mm.plugin.fav.ui.gallery;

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
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.vfs.w6;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import vz1.g4;
import vz1.s1;

/* loaded from: classes13.dex */
public class q extends BaseAdapter {

    /* renamed from: d */
    public final SparseBooleanArray f95426d = new SparseBooleanArray();

    /* renamed from: e */
    public final /* synthetic */ FavMediaGalleryUI f95427e;

    public q(FavMediaGalleryUI favMediaGalleryUI, g gVar) {
        this.f95427e = favMediaGalleryUI;
    }

    public final void a(r rVar, Bitmap bitmap, String str) {
        rVar.f95435d.setVisibility(8);
        rVar.f95436e.setVisibility(8);
        rVar.f95434c.setVisibility(8);
        View view = rVar.f95432a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealSuc", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealSuc", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rVar.f95437f.setVisibility(8);
        f(rVar, bitmap, str);
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public c getItem(int i16) {
        FavMediaGalleryUI favMediaGalleryUI = this.f95427e;
        if (i16 < favMediaGalleryUI.f95313i.size()) {
            return (c) favMediaGalleryUI.f95313i.get(i16);
        }
        m2.s("MicroMsg.FavMediaGalleryUI", "get item fail, position %d error", Integer.valueOf(i16));
        return null;
    }

    public final Bitmap d(c cVar) {
        Bitmap bitmapU;
        return (cVar == null || (bitmapU = cVar.u()) == null) ? ao.b.decodeResource(this.f95427e.getResources(), R.raw.download_image_icon, null) : bitmapU;
    }

    public final void f(r rVar, Bitmap bitmap, String str) {
        Object obj;
        FavMediaGalleryUI favMediaGalleryUI = this.f95427e;
        int width = rVar.f95433b.getWidth();
        int height = rVar.f95433b.getHeight();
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
        rVar.f95433b.setImageMatrix(matrix);
        MultiTouchImageView multiTouchImageView = rVar.f95433b;
        int width6 = bitmap.getWidth();
        int height6 = bitmap.getHeight();
        multiTouchImageView.f186055o = width6;
        multiTouchImageView.f186056p = height6;
        rVar.f95433b.setMaxZoomDoubleTab(true);
        if (x8.K0(str)) {
            rVar.f95433b.setImageBitmap(bitmap);
            return;
        }
        try {
            com.tencent.mm.plugin.gif.k kVar = new com.tencent.mm.plugin.gif.k(str);
            rVar.f95433b.setGifDrawable(kVar);
            MultiTouchImageView multiTouchImageView2 = rVar.f95433b;
            int iB = is4.a.B(favMediaGalleryUI.getContext());
            multiTouchImageView2.f186062u = is4.a.k(favMediaGalleryUI.getContext());
            multiTouchImageView2.f186061t = iB;
            MultiTouchImageView multiTouchImageView3 = rVar.f95433b;
            int intrinsicWidth = kVar.getIntrinsicWidth();
            int intrinsicHeight = kVar.getIntrinsicHeight();
            multiTouchImageView3.f186055o = intrinsicWidth;
            multiTouchImageView3.f186056p = intrinsicHeight;
            MultiTouchImageView multiTouchImageView4 = rVar.f95433b;
            if (multiTouchImageView4.f186057p0 && (obj = multiTouchImageView4.f186066x0) != null) {
                ((y05.e) obj).start();
            }
            rVar.f95433b.h();
        } catch (Exception e16) {
            m2.e("MicroMsg.FavMediaGalleryUI", c4.c(e16), null);
            rVar.f95433b.setImageBitmap(bitmap);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f95427e.f95313i.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        FavMediaGalleryUI favMediaGalleryUI = this.f95427e;
        if (i16 > favMediaGalleryUI.f95313i.size()) {
            return 2;
        }
        return ((c) favMediaGalleryUI.f95313i.get(i16)).k();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View favVideoView;
        boolean z16;
        r rVar;
        View viewInflate;
        c item = getItem(i16);
        Objects.toString(view);
        Objects.toString(viewGroup);
        item.k();
        FavMediaGalleryUI favMediaGalleryUI = this.f95427e;
        int i17 = favMediaGalleryUI.f95309e;
        if (i17 != i16 && Math.abs(i17 - i16) > 1) {
            m2.j("MicroMsg.FavMediaGalleryUI", "getView not selected, " + favMediaGalleryUI.f95309e + ", " + i16, null);
            if (view != null) {
                return view;
            }
            if (item.k() == 15 || item.k() == 4) {
                return new FavVideoView(favMediaGalleryUI.getContext(), null);
            }
            r rVar2 = new r(favMediaGalleryUI, null);
            View viewInflate2 = View.inflate(favMediaGalleryUI.getContext(), R.layout.ab8, null);
            rVar2.f95432a = viewInflate2.findViewById(R.id.h9e);
            rVar2.f95433b = (MultiTouchImageView) viewInflate2.findViewById(R.id.h88);
            rVar2.f95435d = (ProgressBar) viewInflate2.findViewById(R.id.d4_);
            rVar2.f95434c = (ImageView) viewInflate2.findViewById(R.id.o70);
            rVar2.f95436e = (TextView) viewInflate2.findViewById(R.id.d4a);
            rVar2.f95437f = (LinearLayout) viewInflate2.findViewById(R.id.du_);
            ((TextView) viewInflate2.findViewById(R.id.dua)).setText(R.string.c_q);
            viewInflate2.setTag(rVar2);
            return viewInflate2;
        }
        if (item.k() == 15 || item.k() == 4) {
            if (view == null) {
                favVideoView = new FavVideoView(favMediaGalleryUI.getContext(), null);
                ((ArrayList) favMediaGalleryUI.f95316o).add(favVideoView);
            } else {
                favVideoView = view;
            }
            String strJ = item.j();
            HashMap map = favMediaGalleryUI.f95317p;
            List arrayList = (List) map.get(strJ);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            FavVideoView favVideoView2 = (FavVideoView) favVideoView;
            arrayList.add(favVideoView2);
            map.put(strJ, arrayList);
            favVideoView2.f95886i.setVisibility(8);
            favVideoView2.setCallback(new p(this));
            if (w6.k(strJ)) {
                favVideoView2.setVideoData(strJ);
            } else {
                String strI = item.i();
                s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(strI);
                if (s1VarB8 != null) {
                    z16 = true;
                    if (s1VarB8.field_status != 1) {
                    }
                } else {
                    z16 = true;
                }
                if (x8.K0(item.f()) || x8.K0(item.e())) {
                    favVideoView2.j(strJ, false, strI);
                    favVideoView2.f95886i.setVisibility(0);
                } else {
                    item.y();
                    favVideoView2.j(strJ, z16, strI);
                }
            }
            String strW = item.w();
            if (w6.k(strW)) {
                favVideoView2.setThumbView(strW);
            } else {
                m2.j("MicroMsg.FavMediaGalleryUI", "getView, no thumb, start download, path:%s", strW);
                item.y();
            }
            favVideoView2.setVideoScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
            return favVideoView;
        }
        if (view == null) {
            rVar = new r(favMediaGalleryUI, null);
            viewInflate = View.inflate(favMediaGalleryUI.getContext(), R.layout.ab8, null);
            rVar.f95432a = viewInflate.findViewById(R.id.h9e);
            rVar.f95433b = (MultiTouchImageView) viewInflate.findViewById(R.id.h88);
            rVar.f95435d = (ProgressBar) viewInflate.findViewById(R.id.d4_);
            rVar.f95434c = (ImageView) viewInflate.findViewById(R.id.o70);
            rVar.f95436e = (TextView) viewInflate.findViewById(R.id.d4a);
            rVar.f95437f = (LinearLayout) viewInflate.findViewById(R.id.du_);
            ((TextView) viewInflate.findViewById(R.id.dua)).setText(R.string.c_q);
            viewInflate.setTag(rVar);
        } else {
            rVar = (r) view.getTag();
            viewInflate = view;
        }
        viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        SparseBooleanArray sparseBooleanArray = this.f95426d;
        boolean z17 = sparseBooleanArray.get(i16, true);
        sparseBooleanArray.put(i16, false);
        Bitmap bitmapD = item.d(z17);
        m2.j("MicroMsg.FavMediaGalleryUI", "index %d item favid %d, localid %d, itemStatus %d", Integer.valueOf(i16), Integer.valueOf(item.o()), Long.valueOf(item.s()), Integer.valueOf(item.r()));
        m2.j("MicroMsg.FavMediaGalleryUI", "item dataId %s, item data url %s, key %s, fullsize %d, thumb url %s, key %s, thumb size %d", item.i(), item.f(), item.e(), Long.valueOf(item.q()), item.h(), item.g(), Long.valueOf(item.v()));
        if (bitmapD != null || !item.x()) {
            favMediaGalleryUI.enableOptionMenu(true);
            if (y1.c(item.j())) {
                a(rVar, bitmapD, item.j());
            } else {
                a(rVar, bitmapD, "");
            }
            return viewInflate;
        }
        favMediaGalleryUI.enableOptionMenu(false);
        m2.s("MicroMsg.FavMediaGalleryUI", "get big image fail", null);
        s1 s1VarB82 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(item.i());
        if (s1VarB82 != null) {
            m2.j("MicroMsg.FavMediaGalleryUI", "fav cdnInfo status %d", Integer.valueOf(s1VarB82.field_status));
            rVar.f95435d.setVisibility(0);
            rVar.f95436e.setVisibility(0);
            rVar.f95434c.setVisibility(0);
            View view2 = rVar.f95432a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealDownloading", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;Lcom/tencent/mm/plugin/fav/api/FavCdnInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealDownloading", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;Lcom/tencent/mm/plugin/fav/api/FavCdnInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f95434c.setImageBitmap(d(item));
            int i18 = s1VarB82.field_totalLen > 0 ? ((s1VarB82.field_offset * 100) / r1) - 1 : 0;
            int i19 = i18 >= 0 ? i18 : 0;
            rVar.f95435d.setProgress(i19);
            rVar.f95436e.setText(i19 + "%");
            return viewInflate;
        }
        rVar.f95437f.setVisibility(8);
        if (item.o() < 0) {
            rVar.f95435d.setVisibility(0);
            rVar.f95436e.setVisibility(0);
            rVar.f95434c.setVisibility(0);
            View view3 = rVar.f95432a;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f95434c.setImageBitmap(d(item));
            rVar.f95435d.setProgress(0);
            rVar.f95436e.setText("0%");
        } else {
            rVar.f95435d.setVisibility(8);
            rVar.f95436e.setVisibility(8);
            rVar.f95434c.setVisibility(8);
            View view4 = rVar.f95432a;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ImageAdapter", "dealFailed", "(Lcom/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI$ViewHolder;Lcom/tencent/mm/plugin/fav/ui/gallery/FavImgDataItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (item.l() != 0) {
                rVar.f95437f.setVisibility(0);
            }
            f(rVar, d(item), "");
        }
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
