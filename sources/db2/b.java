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
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import gb2.s;
import kotlin.jvm.internal.o;
import md2.k4;
import v72.g1;
import v72.h1;
import v72.s0;
import v72.u0;
import wa2.m0;
import wa2.o0;
import y62.at;

/* loaded from: classes14.dex */
public final class b extends s {
    public ViewGroup S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // gb2.s, za2.o, gb2.m
    public void L() {
        super.L();
        ViewGroup viewGroup = this.S;
        if (viewGroup == null) {
            o.o("clickContainView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int iF0 = k4.F0(k4.f304092a, 0, 0, 3, null);
            at atVar = (at) getPluginAbility().l(at.class);
            marginLayoutParams.topMargin = iF0 + (atVar != null ? atVar.f430256q : 0);
        }
    }

    @Override // gb2.s, za2.o
    public void U() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.df6, (ViewGroup) this, false);
        int i16 = R.id.afh;
        if (((Space) q5.b.a(viewInflate, R.id.afh)) != null) {
            i16 = R.id.fxv;
            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewInflate, R.id.fxv);
            if (constraintLayout != null) {
                i16 = R.id.che;
                if (((ConstraintLayout) q5.b.a(viewInflate, R.id.che)) != null) {
                    i16 = R.id.eop;
                    View viewA = q5.b.a(viewInflate, R.id.eop);
                    if (viewA != null) {
                        g1.a(viewA);
                        i16 = R.id.f41123ep0;
                        View viewA2 = q5.b.a(viewInflate, R.id.f41123ep0);
                        if (viewA2 != null) {
                            h1.a(viewA2);
                            i16 = R.id.evg;
                            View viewA3 = q5.b.a(viewInflate, R.id.evg);
                            if (viewA3 != null) {
                                s0.a(viewA3);
                                i16 = R.id.fa_;
                                if (((VisibilityTextView) q5.b.a(viewInflate, R.id.fa_)) != null) {
                                    i16 = R.id.fag;
                                    if (((FrameLayout) q5.b.a(viewInflate, R.id.fag)) != null) {
                                        i16 = R.id.fah;
                                        if (((WeImageView) q5.b.a(viewInflate, R.id.fah)) != null) {
                                            i16 = R.id.fak;
                                            View viewA4 = q5.b.a(viewInflate, R.id.fak);
                                            if (viewA4 != null) {
                                                v72.o0.a(viewA4);
                                                i16 = R.id.fal;
                                                View viewA5 = q5.b.a(viewInflate, R.id.fal);
                                                if (viewA5 != null) {
                                                    u0.a(viewA5);
                                                    i16 = R.id.fnz;
                                                    if (((ImageView) q5.b.a(viewInflate, R.id.fnz)) != null) {
                                                        i16 = R.id.f41363fo0;
                                                        if (((FinderFixedTextView) q5.b.a(viewInflate, R.id.f41363fo0)) != null) {
                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate;
                                                            int i17 = R.id.f41365fo2;
                                                            if (((TextView) q5.b.a(viewInflate, R.id.f41365fo2)) != null) {
                                                                i17 = R.id.f41366fo3;
                                                                if (((ImageView) q5.b.a(viewInflate, R.id.f41366fo3)) != null) {
                                                                    i17 = R.id.f42953m42;
                                                                    if (((FrameLayout) q5.b.a(viewInflate, R.id.f42953m42)) != null) {
                                                                        o.f(constraintLayout2, "getRoot(...)");
                                                                        Z(constraintLayout2);
                                                                        this.S = constraintLayout;
                                                                        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                                                                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                                                                        if (marginLayoutParams != null) {
                                                                            marginLayoutParams.topMargin = k4.F0(k4.f304092a, 0, 0, 3, null);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.o
    public ViewGroup getClickRoot() {
        ViewGroup viewGroup = this.S;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("clickContainView");
        throw null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // gb2.s, wa2.i
    public String getTagString() {
        return "FullCoverPkOtherAnchorWidget";
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // gb2.s, gb2.m
    public void x() {
    }
}
