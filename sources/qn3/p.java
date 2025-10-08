package qn3;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import tw4.f0;

/* loaded from: classes14.dex */
public final class p implements an3.u {

    /* renamed from: d */
    public final Context f338258d;

    /* renamed from: e */
    public final r f338259e;

    /* renamed from: f */
    public xm3.l f338260f;

    /* renamed from: g */
    public View f338261g;

    /* renamed from: h */
    public View f338262h;

    /* renamed from: i */
    public int f338263i;

    /* renamed from: m */
    public int f338264m;

    /* renamed from: n */
    public final int f338265n;

    /* renamed from: o */
    public final int f338266o;

    /* renamed from: p */
    public float f338267p;

    /* renamed from: q */
    public float f338268q;

    /* renamed from: r */
    public final q f338269r;

    /* renamed from: s */
    public rn3.e f338270s;

    /* renamed from: t */
    public int f338271t;

    /* renamed from: u */
    public rn3.c f338272u;

    /* renamed from: v */
    public boolean f338273v;

    /* renamed from: w */
    public boolean f338274w;

    public p(Context context, r ocrViewModel) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ocrViewModel, "ocrViewModel");
        this.f338258d = context;
        this.f338259e = ocrViewModel;
        this.f338269r = new q();
        this.f338265n = nk.h(context);
        this.f338266o = context.getResources().getDimensionPixelSize(R.dimen.dv);
    }

    @Override // an3.u
    public void a(int i16, float f16, float f17) {
        this.f338274w = true;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Float.valueOf(f16);
        objArr[2] = Float.valueOf(f17);
        objArr[3] = Integer.valueOf(this.f338265n);
        xm3.l lVar = this.f338260f;
        objArr[4] = lVar != null ? Boolean.valueOf(lVar.f425337a) : null;
        m2.j("MicroMsg.ImageOcrResultDialogMoveListener", "onDialogShowAnimationStart dialogHeight: %s, startTransY: %s, endTransY: %s, statusBarHeight: %s, enableFullScreen: %s", objArr);
        this.f338267p = f16;
        this.f338268q = f17;
        m(false);
        rn3.c cVar = new rn3.c();
        cVar.f347574a = this.f338261g;
        cVar.f347576c.set(this.f338264m, this.f338263i);
        cVar.f347577d.set(k(), j());
        this.f338272u = cVar;
        rn3.e eVar = this.f338270s;
        if (eVar != null) {
            eVar.e(cVar);
        }
        rn3.c cVar2 = this.f338272u;
        kotlin.jvm.internal.o.d(cVar2);
        boolean z16 = cVar2.f347575b;
        q qVar = this.f338269r;
        qVar.f338275a = z16;
        rn3.c cVar3 = this.f338272u;
        kotlin.jvm.internal.o.d(cVar3);
        qVar.f338277c = cVar3.f347579f.f347580a.x;
        rn3.c cVar4 = this.f338272u;
        kotlin.jvm.internal.o.d(cVar4);
        if (cVar4.f347575b && (this.f338261g instanceof f0)) {
            kotlin.jvm.internal.o.e(this.f338261g, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            qVar.f338276b = (k() * 1.0f) / ((f0) r0).getImageWidth();
        }
        m2.j("MicroMsg.ImageOcrResultDialogMoveListener", "onDialogShowAnimationStart isLongImage: %s, showDefaultScale: %s, showDoubleScale: %s", Boolean.valueOf(qVar.f338275a), Float.valueOf(qVar.f338277c), Float.valueOf(qVar.f338276b));
        o();
        g();
        View view = this.f338261g;
        if (view instanceof WxImageView) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.base.WxImageView");
            ((WxImageView) view).setAllowInterceptTouchEvent(false);
        }
    }

    @Override // an3.u
    public void b() {
        ((l) this.f338259e).f338252r = false;
    }

    @Override // an3.u
    public void c() {
        rn3.e eVar;
        this.f338274w = true;
        if (this.f338273v) {
            this.f338273v = false;
            return;
        }
        rn3.c cVar = this.f338272u;
        if (cVar != null && (eVar = this.f338270s) != null) {
            eVar.a(cVar);
        }
        m(false);
        n(false);
        if (this.f338271t == 1 && !l()) {
            int i16 = this.f338263i;
            View view = this.f338262h;
            if (view == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i16;
            } else {
                layoutParams = null;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // an3.u
    public void d(int i16, float f16, float f17) {
        rn3.e eVar;
        rn3.e eVar2;
        float fMin = Math.min(Math.max((Math.abs(this.f338267p - f16) * 1.0f) / Math.abs(this.f338268q - this.f338267p), 0.0f), 1.0f);
        if (i16 == 0) {
            if (this.f338271t == 1 && !l()) {
                int iJ = this.f338263i + ((int) ((j() - r6) * fMin));
                int iK = k();
                i((int) (this.f338264m + ((iK - r3) * fMin)), iJ);
                View view = this.f338262h;
                if (view != null) {
                    view.getLayoutParams();
                }
                View view2 = this.f338262h;
                if (view2 != null) {
                    view2.getLayoutParams();
                }
            }
            if (this.f338261g instanceof f0) {
                rn3.e eVar3 = this.f338270s;
                if ((eVar3 != null && eVar3.d()) && (eVar2 = this.f338270s) != null) {
                    eVar2.c(fMin);
                }
            }
        } else {
            int iK2 = k();
            float f18 = this.f338264m + ((iK2 - r2) * fMin);
            if (this.f338271t == 1 && !l()) {
                int i17 = (int) f18;
                View view3 = this.f338262h;
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = i17;
                    } else {
                        layoutParams = null;
                    }
                    view3.setLayoutParams(layoutParams);
                }
            }
            if (this.f338261g instanceof f0) {
                rn3.e eVar4 = this.f338270s;
                if ((eVar4 != null && eVar4.d()) && (eVar = this.f338270s) != null) {
                    eVar.b(1.0f - fMin);
                }
            }
        }
        if (fMin < 1.0f) {
            n(false);
        } else {
            n(true);
            this.f338273v = false;
        }
    }

    @Override // an3.u
    public void e() {
        this.f338274w = false;
        m(true);
        KeyEvent.Callback callback = this.f338261g;
        if (callback instanceof f0) {
            kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback).f();
        }
        View view = this.f338261g;
        if (view instanceof WxImageView) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.base.WxImageView");
            ((WxImageView) view).setAllowInterceptTouchEvent(true);
        }
        View view2 = this.f338261g;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ocr/ImageOCRResultDialogMoveListener", "onDialogDismissAnimationEnd", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ocr/ImageOCRResultDialogMoveListener", "onDialogDismissAnimationEnd", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (this.f338271t == 1 && l() && (this.f338261g instanceof f0)) {
            i(this.f338263i, this.f338264m);
            KeyEvent.Callback callback2 = this.f338261g;
            kotlin.jvm.internal.o.e(callback2, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback2).i();
        }
    }

    @Override // an3.u
    public void f() {
        this.f338274w = false;
        if (this.f338271t == 1 && l()) {
            n(true);
        }
    }

    public final void g() {
        View view = this.f338261g;
        if (view instanceof WxImageView) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.base.WxImageView");
            float minScale = ((WxImageView) view).getMinScale();
            q qVar = this.f338269r;
            if (minScale > qVar.f338277c) {
                View view2 = this.f338261g;
                kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type com.tencent.mm.ui.base.WxImageView");
                ((WxImageView) view2).setMinScale(qVar.f338277c);
            }
        }
    }

    @Override // an3.u
    public void h() {
        c();
        this.f338273v = true;
    }

    public final void i(int i16, int i17) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.f338262h;
        if (view == null) {
            return;
        }
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            layoutParams = null;
        } else {
            layoutParams.width = i16;
            layoutParams.height = i17;
        }
        view.setLayoutParams(layoutParams);
    }

    public final int j() {
        xm3.l lVar = this.f338260f;
        return (int) (lVar != null ? lVar.f425337a : true ? this.f338268q + this.f338265n : this.f338268q);
    }

    public final int k() {
        return this.f338264m - (this.f338266o * 2);
    }

    public final boolean l() {
        return this.f338258d.getResources().getConfiguration().orientation == 2;
    }

    public final void m(boolean z16) {
        m2.j("MicroMsg.ImageOcrResultDialogMoveListener", "setCanRefresh %b, view: %s", Boolean.valueOf(z16), this.f338261g);
        KeyEvent.Callback callback = this.f338261g;
        if (callback instanceof f0) {
            kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback).setCanRefresh(z16);
        }
    }

    public final void n(boolean z16) {
        View view;
        Object obj = ((l) this.f338259e).f338249o;
        if (!(obj instanceof View) || (view = (View) obj) == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ocr/ImageGalleryImageOCRHelper", "showBackgroundOpView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ocr/ImageGalleryImageOCRHelper", "showBackgroundOpView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void o() {
        KeyEvent.Callback callback = this.f338261g;
        if ((callback instanceof f0) && this.f338271t == 1) {
            kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback).setCustomScaleRate(Float.valueOf(this.f338269r.f338277c));
        }
    }
}
