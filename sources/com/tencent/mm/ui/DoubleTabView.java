package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class DoubleTabView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f185036d;

    /* renamed from: e, reason: collision with root package name */
    public int f185037e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f185038f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f185039g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f185040h;

    /* renamed from: i, reason: collision with root package name */
    public final Matrix f185041i;

    /* renamed from: m, reason: collision with root package name */
    public MMTabView f185042m;

    /* renamed from: n, reason: collision with root package name */
    public MMTabView f185043n;

    /* renamed from: o, reason: collision with root package name */
    public String f185044o;

    /* renamed from: p, reason: collision with root package name */
    public String f185045p;

    /* renamed from: q, reason: collision with root package name */
    public r3 f185046q;

    /* renamed from: r, reason: collision with root package name */
    public final View.OnClickListener f185047r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f185048s;

    public DoubleTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185037e = 0;
        this.f185041i = new Matrix();
        this.f185047r = new q3(this);
        this.f185048s = false;
        a();
    }

    public final void a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f185039g = linearLayout;
        linearLayout.setBackgroundResource(R.color.aaw);
        this.f185039g.setId(R.id.d2k);
        this.f185039g.setOrientation(0);
        addView(this.f185039g, new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(getContext());
        this.f185040h = imageView;
        imageView.setImageMatrix(this.f185041i);
        this.f185040h.setScaleType(ImageView.ScaleType.MATRIX);
        this.f185040h.setId(R.id.d2l);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, is4.a.b(getContext(), 3));
        layoutParams.addRule(8, R.id.d2k);
        addView(this.f185040h, layoutParams);
        MMTabView mMTabView = new MMTabView(getContext(), 0);
        mMTabView.setTag(0);
        View.OnClickListener onClickListener = this.f185047r;
        mMTabView.setOnClickListener(onClickListener);
        this.f185042m = mMTabView;
        mMTabView.setText(this.f185044o);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams2.weight = 1.0f;
        this.f185039g.addView(this.f185042m, layoutParams2);
        MMTabView mMTabView2 = new MMTabView(getContext(), 1);
        mMTabView2.setTag(1);
        mMTabView2.setOnClickListener(onClickListener);
        this.f185043n = mMTabView2;
        mMTabView2.setText(this.f185045p);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams3.weight = 1.0f;
        this.f185039g.addView(this.f185043n, layoutParams3);
    }

    public int getCurentIndex() {
        return this.f185037e;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = (i18 - i16) / 2;
        this.f185036d = i26;
        Bitmap bitmap = this.f185038f;
        if (bitmap == null || bitmap.getWidth() != i26) {
            Object[] objArr = new Object[2];
            Bitmap bitmap2 = this.f185038f;
            objArr[0] = Integer.valueOf(bitmap2 == null ? -1 : bitmap2.getWidth());
            objArr[1] = Integer.valueOf(i26);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DoubleTabView", "sharp width changed, from %d to %d", objArr);
            int iB = is4.a.b(getContext(), 3);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iB));
            arrayList.add(Integer.valueOf(i26));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/DoubleTabView", "initSharpBarBitmap", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/DoubleTabView", "initSharpBarBitmap", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.f185038f = bitmapCreateBitmap;
            new Canvas(this.f185038f).drawColor(getResources().getColor(R.color.aaq));
            Matrix matrix = this.f185041i;
            matrix.setTranslate(this.f185036d * (this.f185037e + 0.0f), 0.0f);
            this.f185040h.setImageMatrix(matrix);
            this.f185040h.setImageBitmap(this.f185038f);
        }
        setTo(this.f185037e);
    }

    public void setFirstTabString(String str) {
        this.f185044o = str;
        this.f185042m.setText(str);
        this.f185042m.setContentDescription(str + "\uff0c" + getResources().getString(R.string.igy));
        requestLayout();
    }

    public void setFirstTabUnReadCount(String str) {
        MMTabView mMTabView = this.f185042m;
        if (mMTabView != null) {
            mMTabView.setUnread(str);
        }
    }

    public void setOnTabClickListener(r3 r3Var) {
        this.f185046q = r3Var;
    }

    public void setSecondTabString(String str) {
        this.f185045p = str;
        this.f185043n.setText(str);
        this.f185043n.setContentDescription(str + "\uff0c" + getResources().getString(R.string.igy));
        requestLayout();
    }

    public void setSecondTabUnReadCount(String str) {
        MMTabView mMTabView = this.f185043n;
        if (mMTabView != null) {
            mMTabView.setUnread(str);
        }
    }

    public void setThirdTabString(String str) {
        throw null;
    }

    public void setTo(int i16) {
        this.f185037e = i16;
        this.f185042m.setTextColor(i16 == 0 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
        this.f185043n.setTextColor(this.f185037e == 1 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
    }

    public DoubleTabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185037e = 0;
        this.f185041i = new Matrix();
        this.f185047r = new q3(this);
        this.f185048s = false;
        a();
    }
}
