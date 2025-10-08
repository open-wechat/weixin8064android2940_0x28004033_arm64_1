package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class a9 extends RelativeLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final r8 f81345f = new r8(null);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f81346g = oh5.h.a(q8.f81935d);

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f81347h = oh5.h.a(o8.f81850d);

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f81348i = oh5.h.a(m8.f81783d);

    /* renamed from: m, reason: collision with root package name */
    public static final oh5.g f81349m = oh5.h.a(p8.f81894d);

    /* renamed from: n, reason: collision with root package name */
    public static final oh5.g f81350n = oh5.h.a(n8.f81817d);

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f81351d;

    /* renamed from: e, reason: collision with root package name */
    public final m21.b f81352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44190h3, (ViewGroup) this, false);
        addView(viewInflate);
        int i16 = R.id.myf;
        TextView textView = (TextView) q5.b.a(viewInflate, R.id.myf);
        if (textView != null) {
            i16 = R.id.myg;
            ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.myg);
            if (imageView != null) {
                i16 = R.id.myh;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.myh);
                if (linearLayout != null) {
                    i16 = R.id.myi;
                    TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.myi);
                    if (textView2 != null) {
                        i16 = R.id.myj;
                        TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.myj);
                        if (textView3 != null) {
                            i16 = R.id.myk;
                            ImageView imageView2 = (ImageView) q5.b.a(viewInflate, R.id.myk);
                            if (imageView2 != null) {
                                i16 = R.id.myl;
                                RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewInflate, R.id.myl);
                                if (relativeLayout != null) {
                                    i16 = R.id.mym;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewInflate, R.id.mym);
                                    if (constraintLayout != null) {
                                        i16 = R.id.myn;
                                        View viewA = q5.b.a(viewInflate, R.id.myn);
                                        if (viewA != null) {
                                            i16 = R.id.tvo;
                                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewInflate, R.id.tvo);
                                            if (linearLayout2 != null) {
                                                i16 = R.id.myo;
                                                TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.myo);
                                                if (textView4 != null) {
                                                    i16 = R.id.myp;
                                                    ImageView imageView3 = (ImageView) q5.b.a(viewInflate, R.id.myp);
                                                    if (imageView3 != null) {
                                                        i16 = R.id.myq;
                                                        TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.myq);
                                                        if (textView5 != null) {
                                                            i16 = R.id.myr;
                                                            TextView textView6 = (TextView) q5.b.a(viewInflate, R.id.myr);
                                                            if (textView6 != null) {
                                                                i16 = R.id.mys;
                                                                ImageView imageView4 = (ImageView) q5.b.a(viewInflate, R.id.mys);
                                                                if (imageView4 != null) {
                                                                    i16 = R.id.myt;
                                                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewInflate, R.id.myt);
                                                                    if (linearLayout3 != null) {
                                                                        i16 = R.id.myu;
                                                                        LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewInflate, R.id.myu);
                                                                        if (linearLayout4 != null) {
                                                                            i16 = R.id.tvp;
                                                                            LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewInflate, R.id.tvp);
                                                                            if (linearLayout5 != null) {
                                                                                this.f81352e = new m21.b((RelativeLayout) viewInflate, textView, imageView, linearLayout, textView2, textView3, imageView2, relativeLayout, constraintLayout, viewA, linearLayout2, textView4, imageView3, textView5, textView6, imageView4, linearLayout3, linearLayout4, linearLayout5);
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    public final void a(boolean z16, long j16, di5.a aVar) {
        r8 r8Var = f81345f;
        float fA = z16 ? r8.a(r8Var) : 0.0f;
        float fA2 = z16 ? 0.0f : r8.a(r8Var);
        Drawable background = this.f81352e.f302033e.getBackground();
        kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fA, fA2);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new v8(gradientDrawable, this));
        valueAnimatorOfFloat.addListener(new w8(gradientDrawable, this, aVar));
        valueAnimatorOfFloat.start();
    }

    public final void b(boolean z16, String str, String str2, String str3, AppBrandInitConfigWC appBrandInitConfigWC) throws JSONException {
        m21.b bVar = this.f81352e;
        boolean z17 = z16 && bVar.f302033e.getVisibility() == 0;
        boolean z18 = !z16;
        bVar.f302041m.setVisibility(z16 ? 0 : 8);
        int i16 = (!z16 || z17) ? 0 : 8;
        RelativeLayout relativeLayout = bVar.f302033e;
        relativeLayout.setVisibility(i16);
        ImageView imageView = z16 ? bVar.f302038j : bVar.f302031c;
        kotlin.jvm.internal.o.d(imageView);
        TextView textView = z16 ? bVar.f302040l : bVar.f302032d;
        kotlin.jvm.internal.o.d(textView);
        TextView textView2 = z16 ? bVar.f302037i : bVar.f302030b;
        kotlin.jvm.internal.o.d(textView2);
        LinearLayout linearLayout = z16 ? bVar.f302042n : bVar.f302036h;
        kotlin.jvm.internal.o.d(linearLayout);
        wt0.d0.f417016a.b(imageView, str, wt0.a.h(), wt0.q0.f417042d);
        boolean zF = appBrandInitConfigWC.f();
        if (!ym5.l.e(appBrandInitConfigWC.f72856o) && !appBrandInitConfigWC.f72856o.equals("[]")) {
            String gameIconFlagList = appBrandInitConfigWC.f72856o;
            kotlin.jvm.internal.o.f(gameIconFlagList, "gameIconFlagList");
            com.tencent.mm.plugin.appbrand.ui.rd.f84768a.a(linearLayout, gameIconFlagList, false);
        }
        textView.setText(str2);
        if (str3 == null || str3.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(str3);
            textView2.setVisibility(0);
        }
        if (z16) {
            y8 y8Var = new y8(this);
            TextView textView3 = bVar.f302039k;
            textView3.setOnClickListener(y8Var);
            textView3.setText(zF ? R.string.f46624a53 : R.string.f46623a52);
        } else {
            relativeLayout.setOnClickListener(new z8(this));
        }
        r8 r8Var = f81345f;
        oh5.g gVar = f81348i;
        ConstraintLayout constraintLayout = bVar.f302034f;
        LinearLayout linearLayout2 = bVar.f302041m;
        if (z18) {
            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (r8.b(r8Var) - r8.d(r8Var)) - r8.c(r8Var);
            linearLayout2.setVisibility(0);
            constraintLayout.setVisibility(4);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.0f, ((Number) ((oh5.n) gVar).getValue()).floatValue(), 1.0f, oj.o(0.5f), r8.b(r8Var));
            scaleAnimation.setDuration(150L);
            scaleAnimation.setInterpolator(new AccelerateInterpolator());
            relativeLayout.startAnimation(scaleAnimation);
            a(false, 150L, new s8(this));
            return;
        }
        if (z17) {
            ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (r8.b(r8Var) - r8.d(r8Var)) - r8.c(r8Var);
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = -(r8.b(r8Var) - r8.d(r8Var));
            constraintLayout.setVisibility(8);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 1.0f, 1.0f, ((Number) ((oh5.n) gVar).getValue()).floatValue(), oj.o(0.5f), r8.b(r8Var));
            scaleAnimation2.setDuration(200L);
            scaleAnimation2.setInterpolator(new DecelerateInterpolator());
            relativeLayout.startAnimation(scaleAnimation2);
            a(true, 200L, new u8(this));
        }
    }

    public final void c(String iconUrl, String name, String debugTypeDesc, AppBrandInitConfigWC initConfig) {
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(debugTypeDesc, "debugTypeDesc");
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        b(true, iconUrl, name, debugTypeDesc, initConfig);
    }

    public final void setJumpBtnOnClickListener(View.OnClickListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f81351d = listener;
    }

    public final void setLiteGameInfo(String liteGameInfo) {
        kotlin.jvm.internal.o.g(liteGameInfo, "liteGameInfo");
        m21.b bVar = this.f81352e;
        ImageView singlePageFooterNormalStateIconIv = bVar.f302038j;
        kotlin.jvm.internal.o.f(singlePageFooterNormalStateIconIv, "singlePageFooterNormalStateIconIv");
        TextView singlePageFooterNormalStateNameTv = bVar.f302040l;
        kotlin.jvm.internal.o.f(singlePageFooterNormalStateNameTv, "singlePageFooterNormalStateNameTv");
        vt0.h hVar = vt0.h.f385975a;
        Object objA = hVar.a(liteGameInfo, "icon");
        wt0.d0.f417016a.b(singlePageFooterNormalStateIconIv, objA != null ? objA.toString() : null, wt0.a.h(), wt0.q0.f417042d);
        Object objA2 = hVar.a(liteGameInfo, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        singlePageFooterNormalStateNameTv.setText(objA2 != null ? objA2.toString() : null);
        bVar.f302039k.setText(R.string.m7d);
    }
}
