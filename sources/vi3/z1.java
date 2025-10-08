package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.lk;

/* loaded from: classes3.dex */
public final class z1 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f382801d;

    /* renamed from: e, reason: collision with root package name */
    public final li3.a f382802e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382803f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382804g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382805h;

    /* renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f382806i;

    /* renamed from: m, reason: collision with root package name */
    public ei3.q f382807m;

    /* renamed from: n, reason: collision with root package name */
    public int f382808n;

    /* renamed from: o, reason: collision with root package name */
    public int f382809o;

    /* renamed from: p, reason: collision with root package name */
    public int f382810p;

    public z1(ViewGroup parent, ui3.z status, li3.a kitContext) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        this.f382801d = parent;
        this.f382802e = kitContext;
        this.f382803f = oh5.h.a(new s1(this));
        this.f382804g = oh5.h.a(new v1(this));
        this.f382805h = oh5.h.a(new q1(this));
        this.f382806i = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
    }

    public static final void a(z1 z1Var, em0.f ratioType, float f16) {
        oh5.l lVar;
        oh5.l lVar2;
        z1Var.getClass();
        kotlin.jvm.internal.o.g(ratioType, "ratioType");
        ei3.q qVar = z1Var.f382807m;
        int i16 = qVar == null ? -1 : p1.f382667a[qVar.ordinal()];
        if (i16 != 1) {
            if (i16 != 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInBottomCase >> " + ratioType, null);
                int iOrdinal = ratioType.ordinal();
                if (iOrdinal != 0) {
                    ViewGroup viewGroup = z1Var.f382801d;
                    if (iOrdinal != 1) {
                        int i17 = ei3.p.f221658g;
                        int i18 = ei3.p.f221653b;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInBottomCase >> " + i17 + ", " + i18, null);
                        if (i18 <= i17) {
                            int iA = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 30);
                            z1Var.f382809o = 4;
                            z1Var.f382810p = iA;
                            lVar2 = new oh5.l(Integer.valueOf(iA - z1Var.f382808n), Integer.valueOf(iA));
                        } else {
                            int i19 = (ei3.p.f221657f - i17) - ei3.p.f221654c;
                            lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 136);
                            is4.a.b(viewGroup.getContext(), 4);
                            z1Var.f382809o = 4;
                            z1Var.f382810p = i19;
                            lVar = new oh5.l(Integer.valueOf(i19 - z1Var.f382808n), Integer.valueOf(i19));
                        }
                    } else {
                        int i26 = (int) ((ei3.p.f221658g * 4) / 3.0f);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInBottomCase >> " + i26, null);
                        int i27 = (ei3.p.f221657f - i26) - ei3.p.f221654c;
                        lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 136);
                        is4.a.b(viewGroup.getContext(), 4);
                        z1Var.f382809o = 4;
                        z1Var.f382810p = i27;
                        lVar = new oh5.l(Integer.valueOf(i27 - z1Var.f382808n), Integer.valueOf(i27));
                    }
                } else {
                    z1Var.f382809o = 3;
                    z1Var.f382810p = z1Var.f382808n;
                    lVar2 = new oh5.l(0, Integer.valueOf(z1Var.f382808n));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInCenterCase >> " + ratioType, null);
                int iOrdinal2 = ratioType.ordinal();
                if (iOrdinal2 == 0) {
                    z1Var.f382809o = 2;
                    z1Var.f382810p = z1Var.f382808n;
                    lVar = new oh5.l(0, Integer.valueOf(z1Var.f382808n));
                } else if (iOrdinal2 != 1) {
                    int i28 = ei3.p.f221658g;
                    int i29 = ei3.p.f221653b;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInCenterCase >> " + i28 + ", " + i29, null);
                    if (i29 <= i28) {
                        z1Var.f382809o = 4;
                        z1Var.f382810p = z1Var.f382808n;
                        lVar = new oh5.l(0, Integer.valueOf(z1Var.f382808n));
                    } else {
                        int iA2 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 88) + ((i29 - i28) / 2);
                        z1Var.f382809o = 4;
                        z1Var.f382810p = iA2;
                        lVar = new oh5.l(Integer.valueOf(iA2 - z1Var.f382808n), Integer.valueOf(iA2));
                    }
                } else {
                    z1Var.f382809o = 4;
                    z1Var.f382810p = z1Var.f382808n;
                    lVar = new oh5.l(0, Integer.valueOf(z1Var.f382808n));
                }
            }
            lVar2 = lVar;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInTopCase >> " + ratioType, null);
            int iOrdinal3 = ratioType.ordinal();
            if (iOrdinal3 == 0) {
                z1Var.f382809o = 1;
                z1Var.f382810p = z1Var.f382808n;
                lVar = new oh5.l(0, Integer.valueOf(z1Var.f382808n));
            } else if (iOrdinal3 != 1) {
                int i36 = ei3.p.f221658g;
                int i37 = ei3.p.f221653b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInTopCase >> " + i36 + ", " + i37, null);
                if (i37 <= i36) {
                    int iA3 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 30);
                    z1Var.f382809o = 4;
                    z1Var.f382810p = iA3;
                    lVar2 = new oh5.l(Integer.valueOf(iA3), Integer.valueOf(iA3));
                } else {
                    int iA4 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 88) + ((i37 - i36) / 2);
                    z1Var.f382809o = 4;
                    z1Var.f382810p = iA4;
                    lVar = new oh5.l(Integer.valueOf(iA4), Integer.valueOf(iA4));
                }
            } else {
                float f17 = (ei3.p.f221658g * 4) / 3.0f;
                int i38 = ei3.p.f221653b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "getLayoutTopMarginAndShaderTranslationInTopCase >> " + f17 + ", " + i38, null);
                if (i38 <= f17) {
                    z1Var.f382809o = 1;
                    z1Var.f382810p = z1Var.f382808n;
                    lVar = new oh5.l(0, Integer.valueOf(z1Var.f382808n));
                } else {
                    int iA5 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 30);
                    z1Var.f382809o = 4;
                    z1Var.f382810p = iA5;
                    lVar2 = new oh5.l(Integer.valueOf(iA5), Integer.valueOf(iA5));
                }
            }
            lVar2 = lVar;
        }
        int iIntValue = ((Number) lVar2.f319907d).intValue();
        int iIntValue2 = ((Number) lVar2.f319908e).intValue();
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(z1Var.c(), "scaleY", f16);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(z1Var.c(), "translationY", iIntValue);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "doFrameAni >> " + f16 + ' ' + iIntValue + ' ' + iIntValue2, null);
        z1Var.c().setPivotY(0.0f);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new r1(z1Var, iIntValue2));
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public static final float b(z1 z1Var, int i16) {
        z1Var.getClass();
        return (i16 != 2 ? i16 != 3 ? 1.0f : 1.7777778f : 1.3333334f) / 1.7777778f;
    }

    public final ImageView c() {
        Object value = ((oh5.n) this.f382803f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.y0.e(this.f382806i, null, 1, null);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f382802e.E3(new u1(this));
    }
}
