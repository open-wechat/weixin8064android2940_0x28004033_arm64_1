package he2;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.bulletcommet.FlashFlightConstraintLayout;
import com.tencent.mm.plugin.finder.live.widget.bulletcommet.LightStartFrameLayout;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagImage;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;

/* loaded from: classes3.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f260759a;

    /* renamed from: b, reason: collision with root package name */
    public final n f260760b;

    /* renamed from: c, reason: collision with root package name */
    public final String f260761c;

    /* renamed from: d, reason: collision with root package name */
    public final String f260762d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f260763e;

    /* renamed from: f, reason: collision with root package name */
    public k f260764f;

    /* renamed from: g, reason: collision with root package name */
    public long f260765g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f260766h;

    public b0(o0 widget, n listener) {
        kotlin.jvm.internal.o.g(widget, "widget");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f260759a = widget;
        this.f260760b = listener;
        this.f260761c = "Finder.LiveCommentPlugin_BulletNew_Animation" + hashCode();
        this.f260762d = "finder_live_comment_bullet_float_cover.pag";
        this.f260766h = oh5.h.a(z.f260936d);
    }

    public static final void a(b0 b0Var, View view) {
        b0Var.getClass();
        View viewFindViewById = view.findViewById(R.id.b1v);
        MMPAGView mMPAGView = viewFindViewById instanceof MMPAGView ? (MMPAGView) viewFindViewById : null;
        if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
            if (mMPAGView != null) {
                mMPAGView.n();
            }
            if (mMPAGView == null) {
                return;
            }
            mMPAGView.setVisibility(4);
        }
    }

    public static final void b(b0 b0Var, View view) {
        i1 i1Var;
        b0Var.getClass();
        View viewFindViewById = view.findViewById(R.id.b1z);
        LightStartFrameLayout lightStartFrameLayout = viewFindViewById instanceof LightStartFrameLayout ? (LightStartFrameLayout) viewFindViewById : null;
        if (lightStartFrameLayout == null || (i1Var = lightStartFrameLayout.f111364e) == null) {
            return;
        }
        i1Var.b(1);
    }

    public static final void c(b0 b0Var, View view, Bitmap bitmap, long j16, float f16, float f17) {
        b0Var.getClass();
        View viewFindViewById = view.findViewById(R.id.f41135er2);
        FlashFlightConstraintLayout flashFlightConstraintLayout = viewFindViewById instanceof FlashFlightConstraintLayout ? (FlashFlightConstraintLayout) viewFindViewById : null;
        if (flashFlightConstraintLayout != null) {
            kotlin.jvm.internal.o.g(bitmap, "bitmap");
            d1 d1Var = flashFlightConstraintLayout.f111362w;
            if (d1Var == null) {
                d1Var = new d1(flashFlightConstraintLayout);
            }
            flashFlightConstraintLayout.f111362w = d1Var;
            m2.j(d1Var.f260777b, "play!", null);
            d1Var.f260781f = bitmap;
            d1Var.f260782g = f17;
            d1Var.f260786k = f16;
            if (d1Var.a().isRunning()) {
                d1Var.a().cancel();
            }
            d1Var.a().setDuration(j16);
            d1Var.a().start();
        }
    }

    public static final void d(b0 b0Var, View view, Object obj, long j16, long j17) {
        b0Var.getClass();
        View viewFindViewById = view.findViewById(R.id.b1v);
        ValueAnimator valueAnimatorOfFloat = null;
        MMPAGView mMPAGView = viewFindViewById instanceof MMPAGView ? (MMPAGView) viewFindViewById : null;
        boolean z16 = obj instanceof PAGImage;
        PAGImage pAGImage = z16 ? (PAGImage) obj : null;
        if (pAGImage != null) {
            pAGImage.setScaleMode(1);
        }
        boolean z17 = obj instanceof RfxPagImage;
        RfxPagImage rfxPagImage = z17 ? (RfxPagImage) obj : null;
        if (rfxPagImage != null) {
            rfxPagImage.setScaleMode(1);
        }
        view.findViewById(R.id.f41135er2);
        if (nl.f420402a.a(x5.f352698t)) {
            k2 k2Var = k2.f352543a;
            i2[] i2VarArr = i2.f352507d;
            if (mMPAGView != null) {
                mMPAGView.o(true);
            }
            if (mMPAGView != null) {
                mMPAGView.setComposition(b0Var.j());
            }
            int iNumImages = b0Var.j().numImages();
            for (int i16 = 0; i16 < iNumImages; i16++) {
                RfxPagImage rfxPagImage2 = z17 ? (RfxPagImage) obj : null;
                if (rfxPagImage2 != null) {
                    b0Var.j().replaceImage(i16, rfxPagImage2);
                }
            }
        } else {
            k2 k2Var2 = k2.f352543a;
            i2[] i2VarArr2 = i2.f352507d;
            if (mMPAGView != null) {
                mMPAGView.o(false);
            }
            if (mMPAGView != null) {
                mMPAGView.setComposition(b0Var.i());
            }
            int iNumImages2 = b0Var.i().numImages();
            for (int i17 = 0; i17 < iNumImages2; i17++) {
                PAGImage pAGImage2 = z16 ? (PAGImage) obj : null;
                if (pAGImage2 != null) {
                    b0Var.i().replaceImage(i17, pAGImage2);
                }
            }
        }
        if (mMPAGView != null) {
            mMPAGView.setProgress(0.0d);
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(1);
        }
        if (mMPAGView != null) {
            mMPAGView.g();
        }
        if (mMPAGView != null) {
            mMPAGView.setVisibility(0);
        }
        View viewFindViewById2 = view.findViewById(R.id.b1v);
        MMPAGView mMPAGView2 = viewFindViewById2 instanceof MMPAGView ? (MMPAGView) viewFindViewById2 : null;
        if (mMPAGView2 != null) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(mMPAGView2.getMeasuredWidth() > 0 ? mMPAGView2.getMeasuredWidth() * (-1.0f) : -500.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new q(mMPAGView2));
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(j16);
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setStartDelay(j17);
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.start();
        }
    }

    public static final Object e(b0 b0Var, View view, long j16, int i16, boolean z16, Continuation continuation) {
        b0Var.getClass();
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        if (b0Var.k().isRunning()) {
            m2.j(b0Var.f260761c, "startAnim but it's runing now!", null);
            b0Var.k().cancel();
        }
        b0Var.k().setDuration(j16);
        b0Var.k().addUpdateListener(new a0(view, i16, z16, new kotlin.jvm.internal.c0(), nVar));
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentAnimation", "startAnim", "(Landroid/view/View;JIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentAnimation", "startAnim", "(Landroid/view/View;JIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        b0Var.k().start();
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static final void g(kotlin.jvm.internal.c0 c0Var, Continuation continuation, boolean z16) {
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
    }

    public static final void m(kotlin.jvm.internal.c0 c0Var, Continuation continuation, boolean z16) {
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
    }

    public final Object f(View view, long j16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        if (view.getAlpha() <= 0.0f) {
            g(c0Var, nVar, false);
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(j16);
            objectAnimatorOfFloat.addListener(new o(c0Var, nVar));
            objectAnimatorOfFloat.start();
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(long r10, android.view.View r12, he2.k r13, di5.l r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: he2.b0.h(long, android.view.View, he2.k, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final PAGFile i() {
        PAGFile pAGFileLoad = PAGFile.Load(a3.f181960a.getResources().getAssets(), this.f260762d);
        kotlin.jvm.internal.o.f(pAGFileLoad, "Load(...)");
        return pAGFileLoad;
    }

    public final RfxPagFile j() {
        RfxPagFile rfxPagFileLoad = RfxPagFile.Load(a3.f181960a.getResources().getAssets(), this.f260762d);
        kotlin.jvm.internal.o.f(rfxPagFileLoad, "Load(...)");
        return rfxPagFileLoad;
    }

    public final ValueAnimator k() {
        Object value = ((oh5.n) this.f260766h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void l(int i16) {
        m2.j(this.f260761c, "hideAnim source:" + i16, null);
        q2 q2Var = this.f260763e;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f260763e = null;
    }
}
