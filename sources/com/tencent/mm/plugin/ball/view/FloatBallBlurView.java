package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.graphics.e;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import ji1.a;
import ki1.e0;
import ki1.f0;
import ki1.h0;
import ki1.i0;
import ki1.j0;
import ki1.k0;
import ki1.l0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import qa0.t;
import rd5.t0;
import s65.a1;
import s74.m0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aB!\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\t\u00a2\u0006\u0004\b\u0019\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallBlurView;", "Landroid/widget/FrameLayout;", "", "url", "Loh5/f0;", "setImageUrl", "Landroid/graphics/Bitmap;", "bitmap", "setBitmap", "", "color", "setBottomMaskColor", "(Ljava/lang/Integer;)V", "d", "Loh5/g;", "getBitmapTargetSize", "()I", "bitmapTargetSize", "e", "getDefaultBottomMaskColor", "defaultBottomMaskColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FloatBallBlurView extends FrameLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f88042p = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g bitmapTargetSize;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g defaultBottomMaskColor;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f88045f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f88046g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f88047h;

    /* renamed from: i, reason: collision with root package name */
    public String f88048i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f88049m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f88050n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f88051o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallBlurView(Context context) {
        super(context);
        o.g(context, "context");
        this.bitmapTargetSize = h.a(new e0(this));
        this.defaultBottomMaskColor = h.a(new f0(this));
        this.f88048i = "";
        this.f88049m = true;
        d(null, 0);
    }

    public static final Bitmap a(FloatBallBlurView floatBallBlurView, String str) throws Throwable {
        floatBallBlurView.getClass();
        int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
        Bitmap bitmapI = x.I(str, floatBallBlurView.getBitmapTargetSize(), floatBallBlurView.getBitmapTargetSize(), true, null);
        if (bitmapI != null) {
            return x.s0(bitmapI, orientationInDegree);
        }
        return null;
    }

    private final int getBitmapTargetSize() {
        return ((Number) this.bitmapTargetSize.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDefaultBottomMaskColor() {
        return ((Number) this.defaultBottomMaskColor.getValue()).intValue();
    }

    public final void c(Bitmap bitmap, String str) {
        if (bitmap == null || bitmap.isRecycled()) {
            a1.f(new i0(this));
            return;
        }
        h0 h0Var = new h0(this);
        boolean z16 = true ^ (str == null || str.length() == 0);
        a aVar = a.f280137a;
        if (z16) {
            Bitmap bitmap2 = str == null ? null : (Bitmap) ((mn0.h) a.f280138b).get(str);
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                h0Var.invoke(bitmap2);
                return;
            }
        }
        System.currentTimeMillis();
        int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
        try {
            Bitmap bitmapR = x.R(bitmap, 0.1f, (int) (iMax <= 480 ? 15.0f : iMax <= 720 ? 30.0f : iMax <= 1080 ? 50.0f : iMax <= 1440 ? 70.0f : 80.0f), true, 500L);
            System.currentTimeMillis();
            bitmap.getWidth();
            bitmap.getHeight();
            if (bitmapR == null || bitmapR.isRecycled()) {
                h0Var.invoke(null);
            } else {
                a.f280137a.a(str, bitmapR);
                h0Var.invoke(bitmapR);
            }
        } catch (OutOfMemoryError e16) {
            m2.n("MicroMsg.FloatBallBlurImageManager", e16, "blurBitmap oom", new Object[0]);
            h0Var.invoke(null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.FloatBallBlurImageManager", th6, "blurBitmap exception", new Object[0]);
            h0Var.invoke(null);
        }
    }

    public final void d(AttributeSet attributeSet, int i16) {
        LayoutInflater.from(getContext()).inflate(R.layout.f45251bo3, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f40138at1);
        o.f(viewFindViewById, "findViewById(...)");
        this.f88045f = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ofd);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f88046g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ats);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f88047h = (ImageView) viewFindViewById3;
        ImageView imageView = this.f88046g;
        if (imageView == null) {
            o.o("mTopBlurMask");
            throw null;
        }
        imageView.setAlpha(0.0f);
        ImageView imageView2 = this.f88047h;
        if (imageView2 != null) {
            imageView2.setAlpha(1.0f);
        } else {
            o.o("mBottomBlurMask");
            throw null;
        }
    }

    public final void e(Bitmap bitmap, String str, boolean z16) {
        if (!z16) {
            c(bitmap, str);
            return;
        }
        ((t0) t0.f344539d).g(new l0(this, bitmap, str));
    }

    public final void f() {
        Integer num = this.f88050n;
        if (num == null) {
            ImageView imageView = this.f88047h;
            if (imageView != null) {
                imageView.setBackgroundColor(getDefaultBottomMaskColor());
                return;
            } else {
                o.o("mBottomBlurMask");
                throw null;
            }
        }
        ImageView imageView2 = this.f88047h;
        if (imageView2 == null) {
            o.o("mBottomBlurMask");
            throw null;
        }
        o.d(num);
        imageView2.setBackgroundColor(num.intValue());
    }

    public final void setBitmap(Bitmap bitmap) {
        e(bitmap, null, true);
    }

    public final void setBottomMaskColor(Integer color) {
        this.f88050n = color;
        f();
    }

    public final void setImageUrl(String str) {
        boolean z16 = false;
        if (str == null || str.length() == 0) {
            a1.f(new i0(this));
            return;
        }
        if (!o.b(str, this.f88048i) || this.f88051o) {
            this.f88048i = str;
            if (wk5.i0.w(str, "http", false) || wk5.i0.x(this.f88048i, "https", false, 2, null)) {
                ((m0) ((t) n0.c(t.class))).Fa(this.f88048i, null, 0, new k0(this));
                return;
            }
            String strI = w6.i(this.f88048i, false);
            if (!w6.k(strI)) {
                m2.e("MicroMsg.FloatBallBlurView", "loadImageBitmap file not exist %s", strI);
                a1.f(new i0(this));
                return;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            e.d(strI, options);
            ki1.m0 m0Var = new ki1.m0(this, strI);
            int i16 = options.outWidth;
            int i17 = options.outHeight;
            if (i16 <= 480 && i17 <= 480) {
                z16 = true;
            }
            if (z16) {
                m0Var.invoke();
            } else {
                ((t0) t0.f344539d).g(new j0(m0Var));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallBlurView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.bitmapTargetSize = h.a(new e0(this));
        this.defaultBottomMaskColor = h.a(new f0(this));
        this.f88048i = "";
        this.f88049m = true;
        d(attrs, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallBlurView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.bitmapTargetSize = h.a(new e0(this));
        this.defaultBottomMaskColor = h.a(new f0(this));
        this.f88048i = "";
        this.f88049m = true;
        d(attrs, i16);
    }
}
