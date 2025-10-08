package com.tencent.mm.plugin.card.ui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMVerticalTextView;
import java.util.ArrayList;
import java.util.Collections;
import tw4.d5;

/* loaded from: classes13.dex */
public class x3 {

    /* renamed from: a, reason: collision with root package name */
    public MMActivity f90056a;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f90058c;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f90059d;

    /* renamed from: g, reason: collision with root package name */
    public View f90062g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f90063h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f90064i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f90065j;

    /* renamed from: k, reason: collision with root package name */
    public View f90066k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f90067l;

    /* renamed from: m, reason: collision with root package name */
    public MMVerticalTextView f90068m;

    /* renamed from: n, reason: collision with root package name */
    public MMVerticalTextView f90069n;

    /* renamed from: q, reason: collision with root package name */
    public cm1.j f90072q;

    /* renamed from: b, reason: collision with root package name */
    public boolean f90057b = true;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f90060e = null;

    /* renamed from: f, reason: collision with root package name */
    public d5 f90061f = null;

    /* renamed from: o, reason: collision with root package name */
    public float f90070o = 0.0f;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f90071p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public String f90073r = "";

    /* renamed from: s, reason: collision with root package name */
    public final View.OnClickListener f90074s = new u3(this);

    public x3(MMActivity mMActivity) {
        this.f90056a = mMActivity;
    }

    public void a(View view, boolean z16) {
        if (this.f90070o < 0.8f) {
            WindowManager.LayoutParams attributes = this.f90056a.getWindow().getAttributes();
            attributes.screenBrightness = 0.8f;
            this.f90056a.getWindow().setAttributes(attributes);
        }
        this.f90057b = z16;
        d5 d5Var = this.f90061f;
        if (d5Var == null || d5Var.isShowing()) {
            return;
        }
        this.f90061f.showAtLocation(view.getRootView(), 17, 0, 0);
        this.f90061f.setFocusable(true);
        this.f90061f.setTouchable(true);
        this.f90061f.setBackgroundDrawable(new ColorDrawable(16777215));
        this.f90061f.setOutsideTouchable(true);
        boolean z17 = this.f90057b;
        View.OnClickListener onClickListener = this.f90074s;
        String str = "";
        if (z17) {
            this.f90067l.setOnClickListener(onClickListener);
            Bitmap bitmap = this.f90060e;
            Bitmap bitmap2 = this.f90059d;
            if (bitmap2 != null) {
                Matrix matrix = new Matrix();
                matrix.reset();
                matrix.setRotate(90.0f, bitmap2.getWidth() / 2, bitmap2.getHeight() / 2);
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(Boolean.TRUE);
                aVar.c(matrix);
                aVar.c(Integer.valueOf(height));
                aVar.c(Integer.valueOf(width));
                aVar.c(0);
                aVar.c(0);
                aVar.c(bitmap2);
                Object obj = new Object();
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/card/util/CardUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/card/util/CardUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                this.f90060e = bitmapCreateBitmap;
            } else {
                this.f90060e = null;
            }
            this.f90067l.setImageBitmap(this.f90060e);
            ArrayList arrayList = this.f90071p;
            arrayList.add(0, bitmap);
            if (arrayList.size() > 2) {
                for (int size = arrayList.size() - 1; size > 1; size--) {
                    um1.a0.F((Bitmap) arrayList.remove(size));
                }
            }
            View view2 = this.f90062g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f90066k;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str2 = this.f90072q.q0().f416322o;
            if (this.f90072q.x0().f397572p0 == null || !this.f90072q.x0().f397572p0.f401475d) {
                if (!x8.K0(this.f90072q.q0().C)) {
                    str = this.f90072q.q0().C;
                } else if (!this.f90072q.K()) {
                    str = str2;
                } else if (!x8.K0(this.f90073r)) {
                    str = this.f90073r;
                }
            }
            if (TextUtils.isEmpty(str) || str.length() > 40) {
                this.f90068m.setVisibility(8);
            } else {
                this.f90068m.setText(um1.g0.a(4, str, true));
                if (this.f90072q.l()) {
                    this.f90068m.setVisibility(0);
                } else {
                    this.f90068m.setVisibility(8);
                }
            }
            if (x8.K0(this.f90072q.x0().f397574q)) {
                this.f90069n.setVisibility(8);
            } else {
                this.f90069n.setText(this.f90072q.x0().f397574q);
                this.f90069n.setVisibility(0);
            }
        } else {
            this.f90063h.setOnClickListener(onClickListener);
            this.f90063h.setImageBitmap(this.f90058c);
            String str3 = this.f90072q.q0().f416322o;
            if (this.f90072q.x0().f397572p0 == null || !this.f90072q.x0().f397572p0.f401475d) {
                if (!x8.K0(this.f90072q.q0().C)) {
                    str = this.f90072q.q0().C;
                } else if (!this.f90072q.K()) {
                    str = str3;
                } else if (!x8.K0(this.f90073r)) {
                    str = this.f90073r;
                }
            }
            if (TextUtils.isEmpty(str) || str.length() > 40) {
                this.f90064i.setVisibility(8);
            } else {
                this.f90064i.setText(um1.g0.a(4, str, true));
                if (this.f90072q.l()) {
                    this.f90064i.setVisibility(0);
                } else {
                    this.f90064i.setVisibility(8);
                }
            }
            if (TextUtils.isEmpty(this.f90072q.x0().f397574q)) {
                this.f90065j.setVisibility(8);
            } else {
                this.f90065j.setText(this.f90072q.x0().f397574q);
                this.f90065j.setVisibility(0);
            }
            View view4 = this.f90062g;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f90066k;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/card/ui/CardPopupWindow", "showPopupWindow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f90061f.update();
    }
}
