package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import bv4.n0;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.record.ui.c0;
import com.tencent.mm.plugin.record.ui.e0;
import com.tencent.mm.plugin.record.ui.f0;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import rd5.t0;
import v80.q2;
import w80.g2;
import w80.n2;

/* loaded from: classes7.dex */
public class m implements f0 {

    /* renamed from: a */
    public final e0 f146318a;

    /* renamed from: b */
    public int f146319b;

    /* renamed from: c */
    public i1 f146320c;

    /* renamed from: f */
    public final g2 f146323f;

    /* renamed from: k */
    public final IListener f146328k;

    /* renamed from: d */
    public int f146321d = 0;

    /* renamed from: e */
    public final Map f146322e = new HashMap();

    /* renamed from: g */
    public int f146324g = -1;

    /* renamed from: h */
    public int f146325h = -1;

    /* renamed from: i */
    public final View.OnClickListener f146326i = new c(this);

    /* renamed from: j */
    public final View.OnLongClickListener f146327j = new i(this);

    public m(e0 e0Var, ListView listView) {
        final b0 b0Var = b0.f50648d;
        IListener<RecogQBarOfImageFileResultEvent> iListener = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.record.ui.viewWrappers.ImageViewWrapper$6
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
                l lVar = new l(null);
                lVar.f146316a = recogQBarOfImageFileResultEvent;
                m mVar = this.f146278d;
                ((HashMap) mVar.f146322e).put(str, lVar);
                i1 i1Var = mVar.f146320c;
                if (i1Var == null || !i1Var.i()) {
                    return true;
                }
                ((i) mVar.f146327j).onLongClick(null);
                return true;
            }
        };
        this.f146328k = iListener;
        this.f146318a = e0Var;
        iListener.alive();
        n2 n2Var = (n2) n0.c(n2.class);
        Context context = listView.getContext();
        b bVar = new b(this);
        ((q2) n2Var).getClass();
        this.f146323f = new ScanCodeSheetItemLogic(context, bVar);
    }

    public static void c(m mVar, Intent intent, View view) {
        int height;
        int width;
        mVar.getClass();
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
            width = view.getWidth();
            height = view.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        intent.putExtra("img_gallery_left", iArr[0]);
        intent.putExtra("img_gallery_top", iArr[1]);
        intent.putExtra("img_gallery_width", width);
        intent.putExtra("img_gallery_height", height);
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public View a(Context context) {
        View viewInflate = View.inflate(context, R.layout.ccz, null);
        int iA = ((context == null || !(context instanceof MMActivity)) ? a3.f181964e.getDisplayMetrics() : ((MMActivity) context).getOriginalResources().getDisplayMetrics()).widthPixels - lk.a(context, 80);
        this.f146321d = iA;
        int iMax = Math.max(iA, 0);
        this.f146321d = iMax;
        if (iMax == 0) {
            this.f146321d = lk.a(context, km.f31538e);
        }
        this.f146319b = this.f146321d;
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void b(View view, int i16, rh3.b bVar, Object obj) throws Resources.NotFoundException {
        ImageView imageView = (ImageView) view.findViewById(R.id.lp8);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.imb);
        imageView.setTag(bVar);
        imageView.setOnClickListener(this.f146326i);
        if (bVar.f345984e == 1) {
            imageView.setOnLongClickListener(this.f146327j);
        }
        c0 c0Var = new c0();
        int i17 = bVar.f345984e;
        if (i17 == 0) {
            c0Var.f146139b = bVar.f345982c;
            c0Var.f146140c = bVar.f345990k;
        } else if (i17 == 1) {
            c0Var.f146139b = bVar.f345981b.field_localId;
        }
        c0Var.f146138a = bVar.f345980a;
        c0Var.f146142e = true;
        c0Var.f146141d = this.f146321d;
        Bitmap bitmapB = this.f146318a.b(c0Var);
        if (bitmapB != null) {
            String str = c0Var.f146138a.T;
            d(imageView, progressBar, bitmapB, true, 0, bVar.f345980a.T);
        } else {
            ((t0) t0.f344539d).g(new k(this, bVar, imageView, progressBar));
        }
    }

    public final void d(ImageView imageView, ProgressBar progressBar, Bitmap bitmap, boolean z16, int i16, String str) throws Resources.NotFoundException {
        int iF;
        int iF2;
        int iF3;
        int iF4;
        float height;
        int width;
        Bitmap bitmap2 = bitmap;
        if (!((rh3.b) imageView.getTag()).f345980a.T.equals(str)) {
            imageView.getTag();
            return;
        }
        if (bitmap2 == null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i17 = this.f146321d;
            layoutParams.height = i17;
            layoutParams.width = i17;
            imageView.setBackgroundResource(R.color.b);
            imageView.setImageResource(R.drawable.lw);
            progressBar.setVisibility(0);
            return;
        }
        progressBar.setVisibility(8);
        bitmap.getWidth();
        bitmap.getHeight();
        imageView.getWidth();
        imageView.getHeight();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        if (height2 >= width2) {
            float f16 = height2 / width2;
            if (z16) {
                iF2 = this.f146321d;
                height = bitmap.getHeight() * iF2;
                width = bitmap.getWidth();
                iF = (int) (height / width);
            } else {
                if (f16 > 2.5d) {
                    int height3 = (bitmap.getHeight() - ((int) (bitmap.getWidth() * 2.5f))) / 2;
                    int width3 = bitmap.getWidth();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf((int) (bitmap.getWidth() * 2.5f)));
                    arrayList.add(Integer.valueOf(width3));
                    arrayList.add(Integer.valueOf(height3));
                    arrayList.add(0);
                    arrayList.add(bitmap2);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper", "updateView", "(Landroid/widget/ImageView;Landroid/widget/ProgressBar;Landroid/graphics/Bitmap;ZILjava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper", "updateView", "(Landroid/widget/ImageView;Landroid/widget/ProgressBar;Landroid/graphics/Bitmap;ZILjava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmap2 = bitmapCreateBitmap;
                    f16 = 2.5f;
                }
                if (f16 <= 2.0f) {
                    iF4 = is4.a.f(imageView.getContext(), R.dimen.a3);
                    iF3 = (int) (iF4 / f16);
                    int i18 = iF3;
                    iF = iF4;
                    iF2 = i18;
                } else {
                    iF2 = is4.a.f(imageView.getContext(), R.dimen.a5);
                    iF = (int) (iF2 * f16);
                }
            }
        } else {
            float f17 = width2 / height2;
            if (f17 > 2.33f) {
                int width4 = (bitmap.getWidth() - ((int) (bitmap.getHeight() * 2.33f))) / 2;
                int height4 = bitmap.getHeight();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(height4));
                arrayList2.add(Integer.valueOf((int) (bitmap.getHeight() * 2.33f)));
                arrayList2.add(0);
                arrayList2.add(Integer.valueOf(width4));
                arrayList2.add(bitmap2);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper", "updateView", "(Landroid/widget/ImageView;Landroid/widget/ProgressBar;Landroid/graphics/Bitmap;ZILjava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper", "updateView", "(Landroid/widget/ImageView;Landroid/widget/ProgressBar;Landroid/graphics/Bitmap;ZILjava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmap2 = bitmapCreateBitmap2;
            }
            if (z16) {
                iF2 = this.f146321d;
                height = bitmap2.getHeight() * iF2;
                width = bitmap2.getWidth();
                iF = (int) (height / width);
            } else if (f17 <= 2.0f) {
                iF3 = is4.a.f(imageView.getContext(), R.dimen.a3);
                iF4 = (int) (iF3 / f17);
                int i182 = iF3;
                iF = iF4;
                iF2 = i182;
            } else {
                iF = is4.a.f(imageView.getContext(), R.dimen.a5);
                iF2 = (int) (iF * f17);
            }
        }
        layoutParams2.width = iF2;
        layoutParams2.height = iF;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageBitmap(bitmap2);
        imageView.setBackgroundResource(0);
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void destroy() {
        this.f146328k.dead();
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void pause() {
    }
}
