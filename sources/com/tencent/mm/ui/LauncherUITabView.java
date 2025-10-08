package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class LauncherUITabView extends RelativeLayout implements v1 {
    public boolean A;

    /* renamed from: d, reason: collision with root package name */
    public int f185271d;

    /* renamed from: e, reason: collision with root package name */
    public int f185272e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f185273f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f185274g;

    /* renamed from: h, reason: collision with root package name */
    public final Matrix f185275h;

    /* renamed from: i, reason: collision with root package name */
    public u1 f185276i;

    /* renamed from: m, reason: collision with root package name */
    public u8 f185277m;

    /* renamed from: n, reason: collision with root package name */
    public u8 f185278n;

    /* renamed from: o, reason: collision with root package name */
    public u8 f185279o;

    /* renamed from: p, reason: collision with root package name */
    public u8 f185280p;

    /* renamed from: q, reason: collision with root package name */
    public long f185281q;

    /* renamed from: r, reason: collision with root package name */
    public int f185282r;

    /* renamed from: s, reason: collision with root package name */
    public final View.OnClickListener f185283s;

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f185284t;

    /* renamed from: u, reason: collision with root package name */
    public LinearLayout f185285u;

    /* renamed from: v, reason: collision with root package name */
    public int f185286v;

    /* renamed from: w, reason: collision with root package name */
    public int f185287w;

    /* renamed from: x, reason: collision with root package name */
    public int f185288x;

    /* renamed from: y, reason: collision with root package name */
    public int f185289y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f185290z;

    public LauncherUITabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185272e = 0;
        this.f185275h = new Matrix();
        this.f185281q = 0L;
        this.f185282r = -1;
        this.f185283s = new s8(this);
        this.f185284t = new t8(this);
        this.f185286v = 0;
        this.f185287w = 0;
        this.f185288x = 0;
        this.f185289y = 0;
        this.f185290z = false;
        this.A = false;
        d();
    }

    @Override // com.tencent.mm.ui.v1
    public void b(boolean z16) {
        this.A = z16;
        this.f185280p.f197706a.f185341e.setVisibility(z16 ? 0 : 4);
    }

    public u8 c(int i16, ViewGroup viewGroup) {
        u8 u8Var = new u8(this);
        MMTabView mMTabView = new MMTabView(getContext(), i16);
        u8Var.f197706a = mMTabView;
        mMTabView.setTag(Integer.valueOf(i16));
        u8Var.f197706a.setOnClickListener(this.f185283s);
        return u8Var;
    }

    public final void d() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f185285u = linearLayout;
        linearLayout.setBackgroundColor(getContext().getResources().getColor(R.color.f35331b));
        this.f185285u.setId(2307141);
        this.f185285u.setOrientation(0);
        addView(this.f185285u, new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(getContext());
        this.f185274g = imageView;
        imageView.setImageMatrix(this.f185275h);
        this.f185274g.setScaleType(ImageView.ScaleType.MATRIX);
        this.f185274g.setId(2307142);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, is4.a.b(getContext(), 3));
        layoutParams.addRule(8, 2307141);
        addView(this.f185274g, layoutParams);
        ViewGroup viewGroup = this.f185285u;
        u8 u8VarC = c(0, viewGroup);
        u8VarC.f197706a.setText(R.string.gpw);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams2.weight = 1.0f;
        viewGroup.addView(u8VarC.f197706a, layoutParams2);
        this.f185277m = u8VarC;
        ViewGroup viewGroup2 = this.f185285u;
        u8 u8VarC2 = c(1, viewGroup2);
        u8VarC2.f197706a.setText(R.string.gpx);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams3.weight = 1.0f;
        viewGroup2.addView(u8VarC2.f197706a, layoutParams3);
        this.f185278n = u8VarC2;
        ViewGroup viewGroup3 = this.f185285u;
        u8 u8VarC3 = c(2, viewGroup3);
        u8VarC3.f197706a.setText(R.string.gpv);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams4.weight = 1.0f;
        viewGroup3.addView(u8VarC3.f197706a, layoutParams4);
        this.f185279o = u8VarC3;
        ViewGroup viewGroup4 = this.f185285u;
        u8 u8VarC4 = c(3, viewGroup4);
        u8VarC4.f197706a.setText(R.string.gqv);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams5.weight = 1.0f;
        viewGroup4.addView(u8VarC4.f197706a, layoutParams5);
        this.f185280p = u8VarC4;
    }

    @Override // com.tencent.mm.ui.v1
    public int getContactTabUnread() {
        return this.f185287w;
    }

    @Override // com.tencent.mm.ui.v1
    public int getCurIdx() {
        return this.f185272e;
    }

    @Override // com.tencent.mm.ui.v1
    public int getFriendTabUnread() {
        return this.f185288x;
    }

    @Override // com.tencent.mm.ui.v1
    public int getMainTabUnread() {
        return this.f185286v;
    }

    @Override // com.tencent.mm.ui.v1
    public boolean getSettingsPoint() {
        return this.A;
    }

    @Override // com.tencent.mm.ui.v1
    public int getSettingsTabUnread() {
        return this.f185289y;
    }

    @Override // com.tencent.mm.ui.v1
    public boolean getShowFriendPoint() {
        return this.f185290z;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = (i18 - i16) / 4;
        this.f185271d = i26;
        Bitmap bitmap = this.f185273f;
        if (bitmap == null || bitmap.getWidth() != i26) {
            Object[] objArr = new Object[2];
            Bitmap bitmap2 = this.f185273f;
            objArr[0] = Integer.valueOf(bitmap2 == null ? -1 : bitmap2.getWidth());
            objArr[1] = Integer.valueOf(i26);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUITabView", "sharp width changed, from %d to %d", objArr);
            int iB = is4.a.b(getContext(), 3);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iB));
            arrayList.add(Integer.valueOf(i26));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/LauncherUITabView", "checkSharp", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/LauncherUITabView", "checkSharp", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.f185273f = bitmapCreateBitmap;
            new Canvas(this.f185273f).drawColor(getResources().getColor(R.color.aaq));
            Matrix matrix = this.f185275h;
            matrix.setTranslate(this.f185271d * (this.f185272e + 0.0f), 0.0f);
            this.f185274g.setImageMatrix(matrix);
            this.f185274g.setImageBitmap(this.f185273f);
        }
        setTo(this.f185272e);
    }

    @Override // com.tencent.mm.ui.v1
    public void setOnTabClickListener(u1 u1Var) {
        this.f185276i = u1Var;
    }

    @Override // com.tencent.mm.ui.v1
    public void setTo(int i16) {
        this.f185272e = i16;
        this.f185277m.f197706a.setTextColor(i16 == 0 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
        this.f185277m.f197706a.setTag(R.id.hui, Boolean.valueOf(i16 == 0));
        this.f185278n.f197706a.setTextColor(i16 == 1 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
        this.f185278n.f197706a.setTag(R.id.hui, Boolean.valueOf(i16 == 1));
        this.f185279o.f197706a.setTextColor(i16 == 2 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
        this.f185279o.f197706a.setTag(R.id.hui, Boolean.valueOf(i16 == 2));
        this.f185280p.f197706a.setTextColor(i16 == 3 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
        this.f185280p.f197706a.setTag(R.id.hui, Boolean.valueOf(i16 == 3));
        this.f185281q = System.currentTimeMillis();
        this.f185282r = this.f185272e;
    }

    public LauncherUITabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185272e = 0;
        this.f185275h = new Matrix();
        this.f185281q = 0L;
        this.f185282r = -1;
        this.f185283s = new s8(this);
        this.f185284t = new t8(this);
        this.f185286v = 0;
        this.f185287w = 0;
        this.f185288x = 0;
        this.f185289y = 0;
        this.f185290z = false;
        this.A = false;
        d();
    }
}
