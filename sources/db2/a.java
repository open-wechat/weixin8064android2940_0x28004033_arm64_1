package db2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cb2.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.widget.VisibilityTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import com.tencent.mm.ui.widget.RoundCornerFrameLayout;
import gb2.o;
import md2.k4;
import v72.g1;
import v72.h1;
import v72.p1;
import v72.q;
import v72.u;
import v72.u0;
import wa2.m0;
import wa2.o0;
import y62.at;

/* loaded from: classes14.dex */
public final class a extends o {
    public View U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // gb2.o, za2.l, gb2.m
    public void L() {
        super.L();
        View view = this.U;
        if (view == null) {
            kotlin.jvm.internal.o.o("clickContainView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int iF0 = k4.F0(k4.f304092a, 0, 0, 3, null);
            at atVar = (at) getPluginAbility().l(at.class);
            marginLayoutParams.topMargin = iF0 + (atVar != null ? atVar.f430256q : 0);
        }
    }

    @Override // gb2.o, za2.l
    public void T() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.dnl, (ViewGroup) this, false);
        int i16 = R.id.g9c;
        if (((ImageView) q5.b.a(viewInflate, R.id.g9c)) != null) {
            i16 = R.id.f1j;
            if (((ConstraintLayout) q5.b.a(viewInflate, R.id.f1j)) != null) {
                i16 = R.id.afh;
                if (((Space) q5.b.a(viewInflate, R.id.afh)) != null) {
                    i16 = R.id.fxv;
                    ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewInflate, R.id.fxv);
                    if (constraintLayout != null) {
                        i16 = R.id.ejn;
                        if (((RoundCornerFrameLayout) q5.b.a(viewInflate, R.id.ejn)) != null) {
                            i16 = R.id.eop;
                            View viewA = q5.b.a(viewInflate, R.id.eop);
                            if (viewA != null) {
                                g1.a(viewA);
                                i16 = R.id.ep0;
                                View viewA2 = q5.b.a(viewInflate, R.id.ep0);
                                if (viewA2 != null) {
                                    h1.a(viewA2);
                                    i16 = R.id.er0;
                                    if (((ConstraintLayout) q5.b.a(viewInflate, R.id.er0)) != null) {
                                        i16 = R.id.ewh;
                                        if (((FrameLayout) q5.b.a(viewInflate, R.id.ewh)) != null) {
                                            i16 = R.id.f85;
                                            View viewA3 = q5.b.a(viewInflate, R.id.f85);
                                            if (viewA3 != null) {
                                                q.a(viewA3);
                                                i16 = R.id.f8q;
                                                View viewA4 = q5.b.a(viewInflate, R.id.f8q);
                                                if (viewA4 != null) {
                                                    u.a(viewA4);
                                                    i16 = R.id.f_i;
                                                    if (((FrameLayout) q5.b.a(viewInflate, R.id.f_i)) != null) {
                                                        i16 = R.id.fa_;
                                                        if (((VisibilityTextView) q5.b.a(viewInflate, R.id.fa_)) != null) {
                                                            i16 = R.id.fak;
                                                            View viewA5 = q5.b.a(viewInflate, R.id.fak);
                                                            if (viewA5 != null) {
                                                                v72.o0.a(viewA5);
                                                                i16 = R.id.fal;
                                                                View viewA6 = q5.b.a(viewInflate, R.id.fal);
                                                                if (viewA6 != null) {
                                                                    u0.a(viewA6);
                                                                    RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate;
                                                                    int i17 = R.id.fqg;
                                                                    View viewA7 = q5.b.a(viewInflate, R.id.fqg);
                                                                    if (viewA7 != null) {
                                                                        p1.a(viewA7);
                                                                        i17 = R.id.qn3;
                                                                        if (((TextView) q5.b.a(viewInflate, R.id.qn3)) != null) {
                                                                            kotlin.jvm.internal.o.f(roundCornerConstraintLayout, "getRoot(...)");
                                                                            W(roundCornerConstraintLayout);
                                                                            this.U = constraintLayout;
                                                                            return;
                                                                        }
                                                                    }
                                                                    i16 = i17;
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

    @Override // za2.l
    public View getClickView() {
        View view = this.U;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("clickContainView");
        throw null;
    }

    @Override // gb2.o, za2.l, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.o, za2.l, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // gb2.o, wa2.i
    public String getTagString() {
        return "FullCoverPkAnchorSelfWidget";
    }
}
