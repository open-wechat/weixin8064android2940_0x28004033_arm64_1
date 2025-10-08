package v83;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b93.l;
import b93.v;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.animation.swipeahead.FloatMultiTaskIndicatorView;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import java.io.IOException;
import kotlin.jvm.internal.o;
import u3.j;
import u83.p;
import wq4.dg4;
import wq4.xf4;

/* loaded from: classes9.dex */
public final class c implements s83.a {

    /* renamed from: a */
    public final /* synthetic */ e f380222a;

    public c(e eVar) {
        this.f380222a = eVar;
    }

    @Override // s83.a
    public void a(MotionEvent event) throws Resources.NotFoundException, IOException {
        boolean zContains;
        Animator animator;
        ImageView imageView;
        Animator animator2;
        ImageView imageView2;
        o.g(event, "event");
        e eVar = this.f380222a;
        if (eVar.f380224a.a()) {
            return;
        }
        eVar.f380237n = event.getX();
        boolean z16 = eVar.f380232i;
        if (eVar.f380233j) {
            FloatMultiTaskIndicatorView floatMultiTaskIndicatorView = eVar.f380227d;
            int rawX = (int) event.getRawX();
            int rawY = (int) event.getRawY();
            if (floatMultiTaskIndicatorView == null) {
                zContains = false;
            } else {
                int[] iArr = new int[2];
                floatMultiTaskIndicatorView.getLocationOnScreen(iArr);
                int i16 = iArr[0];
                int i17 = iArr[1];
                zContains = new Rect(i16, i17, floatMultiTaskIndicatorView.getWidth() + i16, floatMultiTaskIndicatorView.getHeight() + i17).contains(rawX, rawY);
            }
            eVar.f380232i = zContains;
        } else {
            eVar.f380232i = false;
        }
        boolean z17 = eVar.f380232i;
        if (eVar.f380233j && z17 != z16) {
            if (z17) {
                FrameLayout.LayoutParams layoutParams = eVar.f380230g;
                if (layoutParams != null) {
                    layoutParams.bottomMargin = eVar.f380229f;
                }
                if (layoutParams != null) {
                    layoutParams.rightMargin = eVar.f380228e;
                }
                FloatMultiTaskIndicatorView floatMultiTaskIndicatorView2 = eVar.f380227d;
                if (floatMultiTaskIndicatorView2 != null) {
                    floatMultiTaskIndicatorView2.setLayoutParams(layoutParams);
                }
            }
            FloatMultiTaskIndicatorView floatMultiTaskIndicatorView3 = eVar.f380227d;
            if (floatMultiTaskIndicatorView3 != null) {
                boolean z18 = eVar.f380232i;
                int i18 = R.raw.icons_multi_task_star_line_regular;
                if (z18) {
                    Vibrator vibrator = floatMultiTaskIndicatorView3.f141606g;
                    if (vibrator != null) {
                        vibrator.vibrate(10L);
                    }
                    ImageView imageView3 = floatMultiTaskIndicatorView3.indicatorImageView;
                    if (imageView3 != null) {
                        Drawable drawableE = floatMultiTaskIndicatorView3.f141610n;
                        if (drawableE == null) {
                            Resources resources = floatMultiTaskIndicatorView3.getResources();
                            if (!((p1) ((l0) n0.c(l0.class))).da()) {
                                i18 = R.raw.multitask_indicator_scale_icon;
                            }
                            drawableE = fv4.a.e(resources, i18, 0.0f);
                        }
                        imageView3.setImageDrawable(drawableE);
                    }
                    if (floatMultiTaskIndicatorView3.a() && (imageView2 = floatMultiTaskIndicatorView3.indicatorImageView) != null) {
                        Context context = floatMultiTaskIndicatorView3.getContext();
                        Object obj = j.f369215a;
                        imageView2.setColorFilter(new PorterDuffColorFilter(u3.f.a(context, R.color.adh), PorterDuff.Mode.SRC_IN));
                    }
                    Animator animator3 = floatMultiTaskIndicatorView3.f141607h;
                    if ((animator3 != null && animator3.isRunning()) && (animator2 = floatMultiTaskIndicatorView3.f141607h) != null) {
                        animator2.cancel();
                    }
                    ImageView imageView4 = floatMultiTaskIndicatorView3.f141603d;
                    if (imageView4 != null) {
                        imageView4.setScaleX(q0.f141679g);
                    }
                    ImageView imageView5 = floatMultiTaskIndicatorView3.f141603d;
                    if (imageView5 != null) {
                        imageView5.setScaleY(q0.f141679g);
                    }
                    ImageView imageView6 = floatMultiTaskIndicatorView3.indicatorImageView;
                    if (imageView6 != null) {
                        imageView6.setScaleX(q0.f141679g);
                    }
                    ImageView imageView7 = floatMultiTaskIndicatorView3.indicatorImageView;
                    if (imageView7 != null) {
                        imageView7.setScaleY(q0.f141679g);
                    }
                } else {
                    ImageView imageView8 = floatMultiTaskIndicatorView3.indicatorImageView;
                    if (imageView8 != null) {
                        Drawable drawableE2 = floatMultiTaskIndicatorView3.f141610n;
                        if (drawableE2 == null) {
                            Resources resources2 = floatMultiTaskIndicatorView3.getResources();
                            if (!((p1) ((l0) n0.c(l0.class))).da()) {
                                i18 = R.raw.multitask_indicator_scale_icon;
                            }
                            drawableE2 = fv4.a.e(resources2, i18, 0.0f);
                        }
                        imageView8.setImageDrawable(drawableE2);
                    }
                    if (floatMultiTaskIndicatorView3.a() && (imageView = floatMultiTaskIndicatorView3.indicatorImageView) != null) {
                        Context context2 = floatMultiTaskIndicatorView3.getContext();
                        Object obj2 = j.f369215a;
                        imageView.setColorFilter(new PorterDuffColorFilter(u3.f.a(context2, R.color.adh), PorterDuff.Mode.SRC_IN));
                    }
                    Animator animator4 = floatMultiTaskIndicatorView3.f141608i;
                    if ((animator4 != null && animator4.isRunning()) && (animator = floatMultiTaskIndicatorView3.f141608i) != null) {
                        animator.cancel();
                    }
                    ImageView imageView9 = floatMultiTaskIndicatorView3.f141603d;
                    if (imageView9 != null) {
                        imageView9.setScaleX(1.0f);
                    }
                    ImageView imageView10 = floatMultiTaskIndicatorView3.f141603d;
                    if (imageView10 != null) {
                        imageView10.setScaleY(1.0f);
                    }
                    ImageView imageView11 = floatMultiTaskIndicatorView3.indicatorImageView;
                    if (imageView11 != null) {
                        imageView11.setScaleX(1.0f);
                    }
                    ImageView imageView12 = floatMultiTaskIndicatorView3.indicatorImageView;
                    if (imageView12 != null) {
                        imageView12.setScaleY(1.0f);
                    }
                }
            }
        }
        eVar.f380236m = event.getRawX();
    }

    @Override // s83.a
    public void c(int i16, int i17) {
        c93.g gVar;
        e eVar = this.f380222a;
        if (eVar.f380224a.a() || i16 != 1 || (gVar = eVar.f380226c) == null) {
            return;
        }
        v vVar = ((l) gVar).f13412a;
        s83.c cVar = vVar.f13431d;
        if (cVar != null) {
            cVar.g();
        }
        s83.c cVar2 = vVar.f13431d;
        vVar.f13443p = cVar2 != null ? cVar2.getBitmap() : null;
    }

    @Override // s83.a
    public boolean d(MotionEvent ev5) {
        o.g(ev5, "ev");
        return false;
    }

    @Override // s83.a
    public int e() {
        return 0;
    }

    @Override // s83.a
    public boolean enableSwipeBack() {
        return true;
    }

    @Override // s83.a
    public void f(float f16) {
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView;
        e eVar = this.f380222a;
        if (eVar.f380224a.a() || eVar.f380234k) {
            return;
        }
        if (eVar.f380235l < 0) {
            boolean z16 = x8.f182599a;
            eVar.f380235l = System.currentTimeMillis();
        }
        boolean z17 = x8.f182599a;
        System.currentTimeMillis();
        long j16 = eVar.f380235l;
        boolean z18 = eVar.f380233j;
        if (!((eVar.f380232i || (f16 >= 0.1f && f16 < 0.9f)) && System.currentTimeMillis() - eVar.f380235l > 200)) {
            eVar.b();
            return;
        }
        if (!eVar.f380233j) {
            eVar.d();
        }
        if (!eVar.f380232i) {
            if (eVar.f380238o == -1) {
                eVar.f380238o = (long) eVar.f380237n;
            }
            ViewGroup viewGroupA = eVar.f380225b.a();
            int width = viewGroupA != null ? viewGroupA.getWidth() : is4.a.B(a3.f181960a);
            float f17 = width;
            float f18 = (eVar.f380237n - eVar.f380238o) / f17;
            int i16 = q0.f141678f;
            float f19 = ((width - i16) - r4) / f17;
            if (f19 < 0.0f) {
                f19 = f18;
            }
            float f26 = f18 / f19;
            float f27 = f26 >= 0.0f ? f26 : 0.0f;
            if (f27 > 1.0f) {
                f27 = 1.0f;
            }
            int i17 = (int) (f27 * i16);
            if (eVar.f380231h) {
                eVar.f380229f = (-i16) + i17;
                eVar.f380228e = (eVar.a() - i16) + i17;
            } else {
                eVar.f380228e = (-i16) + i17;
                eVar.f380229f = (eVar.a() - i16) + i17;
            }
            FrameLayout.LayoutParams layoutParams = eVar.f380230g;
            if (layoutParams != null) {
                layoutParams.bottomMargin = eVar.f380229f;
            }
            if (layoutParams != null) {
                layoutParams.rightMargin = eVar.f380228e;
            }
            FloatMultiTaskIndicatorView floatMultiTaskIndicatorView2 = eVar.f380227d;
            if (floatMultiTaskIndicatorView2 != null) {
                floatMultiTaskIndicatorView2.setLayoutParams(layoutParams);
            }
        }
        if (eVar.f380233j || (floatMultiTaskIndicatorView = eVar.f380227d) == null) {
            return;
        }
        floatMultiTaskIndicatorView.setVisibility(0);
        eVar.f380233j = true;
    }

    @Override // s83.a
    public boolean g() {
        return false;
    }

    @Override // s83.a
    public int h(boolean z16) {
        Point point;
        int i16;
        e eVar = this.f380222a;
        if (eVar.f380224a.a()) {
            return 1;
        }
        m2.j("MicroMsg.FloatMultiTaskIndicatorController", "onSwipeReleased, willSwipeBack:%s, isIndicatorHit:%s", Boolean.valueOf(z16), Boolean.valueOf(eVar.f380232i));
        eVar.f380237n = 0.0f;
        eVar.f380238o = -1L;
        eVar.f380235l = -1L;
        eVar.f380234k = z16;
        eVar.b();
        if (!z16) {
            eVar.f380232i = false;
            return 1;
        }
        if (!eVar.f380232i) {
            return 1;
        }
        eVar.f380232i = false;
        Integer numValueOf = null;
        m2.j("MicroMsg.FloatMultiTaskIndicatorController", "onSwipeReleased, swipe to float ball", null);
        c93.g gVar = eVar.f380226c;
        if (gVar != null) {
            float f16 = eVar.f380236m;
            v vVar = ((l) gVar).f13412a;
            if (vVar.a() && vVar.s()) {
                i16 = 1;
            } else {
                vVar.j();
                if (vVar.Z()) {
                    dg4 dg4Var = vVar.f13399c;
                    xf4 xf4Var = dg4Var != null ? (xf4) dg4Var.getCustom(6) : null;
                    if (xf4Var != null) {
                        xf4Var.set(0, 7L);
                    }
                    dg4 dg4Var2 = vVar.f13399c;
                    xf4 xf4Var2 = dg4Var2 != null ? (xf4) dg4Var2.getCustom(6) : null;
                    if (xf4Var2 != null) {
                        xf4Var2.set(1, Long.valueOf(vVar.s() ? 1L : 2L));
                    }
                    Point pointFa = ((p1) ((l0) n0.c(l0.class))).fa();
                    vVar.f13448u = true;
                    s83.c cVar = vVar.f13431d;
                    if (cVar != null) {
                        Bitmap bitmap = vVar.f13443p;
                        c93.d dVar = vVar.f13432e;
                        ((p1) ((l0) n0.c(l0.class))).getClass();
                        z5.b(a3.f181960a, R.string.l73);
                        if (cVar.c()) {
                            point = pointFa;
                            cVar.f(new u83.o(dVar, pointFa, cVar, bitmap, false, f16, true, false));
                        } else {
                            point = pointFa;
                            x3.h(new p(dVar));
                        }
                    } else {
                        point = pointFa;
                    }
                    v.N(vVar, 7);
                    m2.j("MicroMsg.PageMultiTaskHelper", "swipePageToMultiTask ballPosition: {" + Integer.valueOf(point.x) + ' ' + Integer.valueOf(point.y) + '}', null);
                    i16 = 3;
                } else {
                    i16 = 2;
                }
            }
            numValueOf = Integer.valueOf(i16);
        }
        if (numValueOf == null) {
            return 1;
        }
        int iIntValue = numValueOf.intValue();
        if (iIntValue != 2) {
            return iIntValue;
        }
        eVar.f380234k = false;
        return 2;
    }
}
