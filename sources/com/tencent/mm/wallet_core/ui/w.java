package com.tencent.mm.wallet_core.ui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMVerticalTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import tw4.d5;

/* loaded from: classes10.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public MMActivity f200888a;

    /* renamed from: b, reason: collision with root package name */
    public Bitmap f200889b = null;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f200890c = null;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f200891d = null;

    /* renamed from: e, reason: collision with root package name */
    public String f200892e = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f200893f = true;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f200894g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public d5 f200895h = null;

    /* renamed from: i, reason: collision with root package name */
    public View f200896i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f200897j;

    /* renamed from: k, reason: collision with root package name */
    public View f200898k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f200899l;

    /* renamed from: m, reason: collision with root package name */
    public MMVerticalTextView f200900m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f200901n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f200902o;

    public w(MMActivity mMActivity, boolean z16) {
        this.f200902o = false;
        this.f200888a = mMActivity;
        this.f200902o = z16;
    }

    public void a() {
        View viewInflate;
        if (this.f200895h != null) {
            return;
        }
        if (this.f200902o) {
            viewInflate = View.inflate(this.f200888a, R.layout.d7f, null);
            MMVerticalTextView mMVerticalTextView = (MMVerticalTextView) viewInflate.findViewById(R.id.oxk);
            MMVerticalTextView mMVerticalTextView2 = (MMVerticalTextView) viewInflate.findViewById(R.id.f42240jc2);
            mMVerticalTextView2.setMediumBold(true);
            mMVerticalTextView2.setAccessibilityViewType(1);
            this.f200901n = (ViewGroup) viewInflate.findViewById(R.id.kzg);
            View viewFindViewById = viewInflate.findViewById(R.id.kzf);
            viewFindViewById.setImportantForAccessibility(4);
            viewFindViewById.setOnClickListener(new q(this));
            mMVerticalTextView2.setOnClickListener(new r(this, viewFindViewById, mMVerticalTextView));
            ((ViewGroup) viewInflate.findViewById(R.id.jc9)).setContentDescription(a3.j(R.string.hdu) + a3.j(R.string.hdv));
        } else {
            viewInflate = View.inflate(this.f200888a, R.layout.d7i, null);
            viewInflate.setOnClickListener(new s(this));
        }
        this.f200896i = viewInflate.findViewById(R.id.kzi);
        this.f200897j = (ImageView) viewInflate.findViewById(R.id.kzh);
        this.f200898k = viewInflate.findViewById(R.id.kze);
        this.f200899l = (ImageView) viewInflate.findViewById(R.id.kzd);
        this.f200900m = (MMVerticalTextView) viewInflate.findViewById(R.id.oxl);
        d5 d5Var = new d5(viewInflate, -1, -1, true);
        this.f200895h = d5Var;
        d5Var.setClippingEnabled(false);
        this.f200895h.update();
        this.f200895h.setBackgroundDrawable(new ColorDrawable(16777215));
        this.f200895h.setOnDismissListener(new t(this));
    }

    public void b() {
        d5 d5Var = this.f200895h;
        if (d5Var != null && d5Var.isShowing()) {
            this.f200895h.dismiss();
        }
        r1.p0(this.f200891d);
        ArrayList arrayList = this.f200894g;
        r1.q0(arrayList);
        arrayList.clear();
        this.f200888a = null;
    }

    public void c(View view, boolean z16) {
        this.f200893f = z16;
        d5 d5Var = this.f200895h;
        if (d5Var == null || d5Var.isShowing()) {
            return;
        }
        this.f200895h.showAtLocation(view.getRootView(), 17, 0, 0);
        this.f200895h.setFocusable(true);
        this.f200895h.setTouchable(true);
        this.f200895h.setBackgroundDrawable(new ColorDrawable(16777215));
        this.f200895h.setOutsideTouchable(true);
        if (this.f200893f) {
            ViewGroup viewGroup = this.f200901n;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                this.f200901n.post(new u(this));
            }
        } else {
            ViewGroup viewGroup2 = this.f200901n;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
        d();
        this.f200888a.getWindow().addFlags(1024);
    }

    public final void d() {
        if (this.f200893f) {
            Bitmap bitmap = this.f200891d;
            Bitmap bitmap2 = this.f200890c;
            if (bitmap2 != null) {
                Pattern pattern = r1.f200865a;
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
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/wallet_core/ui/WalletBaseUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/wallet_core/ui/WalletBaseUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                this.f200891d = bitmapCreateBitmap;
                m2.j("MicroMsg.OfflinePopupWindow", "updatePopWindowContent mRoateBmp != null", null);
            } else {
                this.f200891d = null;
                m2.e("MicroMsg.OfflinePopupWindow", "updatePopWindowContent mRoateBmp == null", null);
            }
            this.f200899l.setImageBitmap(this.f200891d);
            ArrayList arrayList = this.f200894g;
            arrayList.add(0, bitmap);
            if (arrayList.size() >= 2) {
                for (int size = arrayList.size() - 1; size > 1; size--) {
                    r1.p0((Bitmap) arrayList.remove(size));
                }
            }
            View view = this.f200896i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f200898k;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            MMVerticalTextView mMVerticalTextView = this.f200900m;
            String str = this.f200892e;
            Pattern pattern2 = r1.f200865a;
            String string = "";
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb6 = new StringBuilder();
                int length = str.length() / 4;
                int length2 = str.length() % 4;
                sb6.append(r1.a(str.substring(0, length2), ""));
                for (int i16 = 0; i16 < 4; i16++) {
                    sb6.append(" ");
                }
                String strSubstring = str.substring(length2);
                int i17 = 0;
                while (i17 < length) {
                    int i18 = i17 + 1;
                    int iMin = Math.min(i18 * 4, strSubstring.length());
                    if (iMin + 4 > strSubstring.length()) {
                        iMin = strSubstring.length();
                    }
                    int i19 = i17 * 4;
                    sb6.append(r1.a(strSubstring.substring(i19, iMin), ""));
                    if (iMin - i19 == 4 && i17 != length - 1) {
                        for (int i26 = 0; i26 < 4; i26++) {
                            sb6.append(" ");
                        }
                    }
                    i17 = i18;
                }
                string = sb6.toString();
            }
            mMVerticalTextView.setText(string);
            this.f200900m.setContentDescription(this.f200892e);
        } else {
            this.f200897j.setImageBitmap(this.f200889b);
            if (this.f200889b != null) {
                m2.e("MicroMsg.OfflinePopupWindow", "updatePopWindowContent mQRCodeBmp != null", null);
            } else {
                m2.j("MicroMsg.OfflinePopupWindow", "updatePopWindowContent mQRCodeBmp == null", null);
            }
            View view3 = this.f200896i;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f200898k;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/wallet_core/ui/OfflinePopupWindow", "updatePopWindowContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f200897j.postDelayed(new v(this), 500L);
        }
        this.f200895h.update();
    }
}
