package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ZoomControls;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.bk;
import com.tencent.mapsdk.internal.eu;
import com.tencent.mapsdk.vector.VectorMap;

/* loaded from: classes11.dex */
public final class sl extends es {

    /* renamed from: a, reason: collision with root package name */
    public Context f32873a;

    /* renamed from: b, reason: collision with root package name */
    public ZoomControls f32874b;

    /* renamed from: e, reason: collision with root package name */
    tr f32877e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f32878f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f32879g;

    /* renamed from: h, reason: collision with root package name */
    Bitmap f32880h;

    /* renamed from: i, reason: collision with root package name */
    Bitmap f32881i;

    /* renamed from: j, reason: collision with root package name */
    Bitmap f32882j;

    /* renamed from: k, reason: collision with root package name */
    Bitmap f32883k;

    /* renamed from: n, reason: collision with root package name */
    private LinearLayout f32886n;

    /* renamed from: c, reason: collision with root package name */
    public sk f32875c = null;

    /* renamed from: l, reason: collision with root package name */
    private eu.b f32884l = eu.b.RIGHT_BOTTOM;

    /* renamed from: d, reason: collision with root package name */
    public bk.a f32876d = null;

    /* renamed from: m, reason: collision with root package name */
    private int f32885m = 0;

    /* renamed from: com.tencent.mapsdk.internal.sl$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f32890a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f32891b;

        public AnonymousClass4(boolean z16, boolean z17) {
            this.f32890a = z16;
            this.f32891b = z17;
        }

        @Override // java.lang.Runnable
        public final void run() {
            sl.this.f32874b.setIsZoomInEnabled(this.f32890a);
            sl.this.f32874b.setIsZoomOutEnabled(this.f32891b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sl$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32893a;

        static {
            int[] iArr = new int[eu.b.values().length];
            f32893a = iArr;
            try {
                iArr[eu.b.LEFT_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32893a[eu.b.CENTER_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32893a[eu.b.RIGHT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32893a[eu.b.LEFT_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32893a[eu.b.CENTER_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32893a[eu.b.RIGHT_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public sl(Context context, tr trVar) {
        this.f32873a = context;
        this.f32877e = trVar;
    }

    private void e() {
        if (this.f32886n == null || this.f32874b == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (this.f32886n.indexOfChild(this.f32874b) < 0) {
            this.f32886n.addView(this.f32874b, layoutParams);
        } else {
            this.f32886n.updateViewLayout(this.f32874b, layoutParams);
        }
    }

    private void f() {
        tr trVar;
        if (this.f32886n == null || this.f32875c == null || (trVar = this.f32877e) == null || trVar.e_ == 0) {
            return;
        }
        a(((ne) trVar.d_).o());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (this.f32886n.indexOfChild(this.f32875c) >= 0) {
            this.f32886n.updateViewLayout(this.f32875c, layoutParams);
            return;
        }
        ZoomControls zoomControls = this.f32874b;
        if (zoomControls == null || this.f32886n.indexOfChild(zoomControls) < 0) {
            this.f32886n.addView(this.f32875c, layoutParams);
            return;
        }
        this.f32886n.removeViewInLayout(this.f32874b);
        this.f32886n.addView(this.f32875c, layoutParams);
        this.f32886n.addView(this.f32874b, layoutParams);
    }

    private boolean g() {
        ZoomControls zoomControls = this.f32874b;
        return zoomControls != null && zoomControls.getVisibility() == 0;
    }

    private FrameLayout.LayoutParams h() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iA = kl.a(this.f32873a, 5);
        switch (AnonymousClass5.f32893a[this.f32884l.ordinal()]) {
            case 1:
                layoutParams.gravity = 83;
                layoutParams.bottomMargin = iA * 2;
                layoutParams.leftMargin = iA;
                return layoutParams;
            case 2:
                layoutParams.gravity = 81;
                layoutParams.bottomMargin = iA;
                return layoutParams;
            case 3:
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = iA * 6;
                layoutParams.rightMargin = iA;
                return layoutParams;
            case 4:
                layoutParams.gravity = 51;
                layoutParams.topMargin = iA;
                layoutParams.leftMargin = iA;
                return layoutParams;
            case 5:
                layoutParams.gravity = 49;
                layoutParams.topMargin = iA;
                return layoutParams;
            case 6:
                layoutParams.gravity = 53;
                layoutParams.topMargin = iA;
                layoutParams.rightMargin = iA;
                return layoutParams;
            default:
                LogUtil.d("Unknown position:" + this.f32884l);
                return layoutParams;
        }
    }

    @Override // com.tencent.mapsdk.internal.fn
    public final void b(int i16, int i17) {
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final eu.b d() {
        return this.f32884l;
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final boolean a(ViewGroup viewGroup, Bundle bundle) {
        if (viewGroup == null) {
            return false;
        }
        LinearLayout linearLayout = this.f32886n;
        if (linearLayout == null || linearLayout.getParent() != viewGroup) {
            LinearLayout linearLayout2 = new LinearLayout(this.f32873a);
            this.f32886n = linearLayout2;
            linearLayout2.setOrientation(1);
            viewGroup.addView(this.f32886n);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iA = kl.a(this.f32873a, 5);
        switch (AnonymousClass5.f32893a[this.f32884l.ordinal()]) {
            case 1:
                layoutParams.gravity = 83;
                layoutParams.bottomMargin = iA * 2;
                layoutParams.leftMargin = iA;
                break;
            case 2:
                layoutParams.gravity = 81;
                layoutParams.bottomMargin = iA;
                break;
            case 3:
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = iA * 6;
                layoutParams.rightMargin = iA;
                break;
            case 4:
                layoutParams.gravity = 51;
                layoutParams.topMargin = iA;
                layoutParams.leftMargin = iA;
                break;
            case 5:
                layoutParams.gravity = 49;
                layoutParams.topMargin = iA;
                break;
            case 6:
                layoutParams.gravity = 53;
                layoutParams.topMargin = iA;
                layoutParams.rightMargin = iA;
                break;
            default:
                LogUtil.d("Unknown position:" + this.f32884l);
                break;
        }
        this.f32886n.setGravity(layoutParams.gravity);
        this.f32886n.setLayoutParams(layoutParams);
        if (this.f32879g && this.f32874b == null) {
            a(this.f32873a);
        } else {
            e();
        }
        if (this.f32878f && this.f32875c == null) {
            b(this.f32873a);
        } else {
            f();
        }
        a(v.b(bundle != null ? bundle.getInt(bk.f30414a, -1) : -1));
        this.f32886n.requestLayout();
        return true;
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void c() {
        sk skVar = this.f32875c;
        if (skVar != null) {
            skVar.setClickable(false);
            Drawable background = skVar.getBackground();
            if (background != null) {
                background.setCallback(null);
            }
            skVar.setBackgroundDrawable(null);
        }
    }

    public final void b(Context context) {
        this.f32875c = new sk(context);
        Bitmap bitmapB = hl.b(hl.b(this.f32873a, "location_enable.png"));
        this.f32875c.setScaleType(ImageView.ScaleType.CENTER);
        this.f32875c.setImageBitmap(bitmapB);
        this.f32875c.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mapsdk.internal.sl.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bk.a aVar = sl.this.f32876d;
                if (aVar != null) {
                    aVar.a();
                }
            }
        });
        f();
    }

    private void c(boolean z16) {
        this.f32878f = z16;
        if (z16 && this.f32875c == null) {
            b(this.f32873a);
        }
        sk skVar = this.f32875c;
        if (skVar != null) {
            skVar.setVisibility(z16 ? 0 : 8);
        }
    }

    private void b(boolean z16) {
        this.f32879g = z16;
        if (z16 && this.f32874b == null) {
            a(this.f32873a);
        }
        ZoomControls zoomControls = this.f32874b;
        if (zoomControls != null) {
            zoomControls.setVisibility(z16 ? 0 : 8);
        }
    }

    @Override // com.tencent.mapsdk.internal.es
    public final View[] b() {
        return new View[]{this.f32874b, this.f32875c};
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void a(eu.b bVar) {
        if (this.f32884l != bVar) {
            this.f32884l = bVar;
            a(this.f32877e.ac(), (Bundle) null);
        }
    }

    public final void a(Context context) {
        try {
            ZoomControls zoomControls = new ZoomControls(context);
            this.f32874b = zoomControls;
            zoomControls.setId(View.generateViewId());
            this.f32874b.setOnZoomInClickListener(new View.OnClickListener() { // from class: com.tencent.mapsdk.internal.sl.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((VectorMap) sl.this.f32877e.e_).f33928o.f31949k.a((Runnable) null);
                }
            });
            this.f32874b.setOnZoomOutClickListener(new View.OnClickListener() { // from class: com.tencent.mapsdk.internal.sl.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((VectorMap) sl.this.f32877e.e_).f33928o.f31949k.b((Runnable) null);
                }
            });
            e();
        } catch (Exception unused) {
        }
    }

    private void a(boolean z16) {
        if (this.f32875c == null) {
            return;
        }
        if (z16) {
            Bitmap bitmap = this.f32882j;
            if (bitmap == null || bitmap.isRecycled()) {
                this.f32882j = hl.b(hl.b(this.f32873a, "location_state_dark_normal.png"));
            }
            Bitmap bitmap2 = this.f32883k;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.f32883k = hl.b(hl.b(this.f32873a, "location_state_dark_selected.png"));
            }
        } else {
            Bitmap bitmap3 = this.f32880h;
            if (bitmap3 == null || bitmap3.isRecycled()) {
                this.f32880h = hl.b(hl.b(this.f32873a, "location_state_normal.png"));
            }
            Bitmap bitmap4 = this.f32881i;
            if (bitmap4 == null || bitmap4.isRecycled()) {
                this.f32881i = hl.b(hl.b(this.f32873a, "location_state_selected.png"));
            }
        }
        this.f32875c.a(this.f32873a, z16 ? this.f32882j : this.f32880h, z16 ? this.f32883k : this.f32881i);
        this.f32875c.setVisibility(this.f32878f ? 0 : 8);
    }

    private void a(bk.a aVar) {
        this.f32876d = aVar;
    }

    private void a(boolean z16, boolean z17) {
        if (this.f32874b != null) {
            ko.a(new AnonymousClass4(z16, z17));
        }
    }

    @Override // com.tencent.mapsdk.internal.es, com.tencent.mapsdk.internal.eu
    public final Rect a() {
        Rect rect = new Rect();
        ZoomControls zoomControls = this.f32874b;
        if (zoomControls != null && this.f32875c != null) {
            rect.bottom = Math.min(zoomControls.getBottom(), this.f32875c.getBottom());
            rect.right = Math.max(this.f32874b.getRight(), this.f32875c.getRight());
            rect.left = Math.min(this.f32874b.getLeft(), this.f32875c.getLeft());
            rect.top = Math.min(this.f32874b.getTop(), this.f32875c.getTop());
        }
        return rect;
    }
}
