package gb2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.widget.VisibilityTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import oh5.f0;
import qb2.h4;
import v72.g1;
import v72.h1;
import v72.p1;
import v72.u0;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import wq4.cg1;
import wq4.nj0;

/* loaded from: classes14.dex */
public class o extends za2.l {
    public wa2.w C;
    public wa2.j D;
    public ConstraintLayout E;
    public ViewGroup F;
    public ViewGroup G;
    public TextView H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f237112J;
    public ImageView K;
    public ViewGroup L;
    public TextView M;
    public Space N;
    public ViewGroup P;
    public FrameLayout Q;
    public FrameLayout R;
    public TextView S;
    public Animator T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    private final void setPkExtraValue(long j16) {
        TextView pkExtraView = getPkExtraView();
        pkExtraView.setText(pkExtraView.getContext().getString(R.string.lvh, Long.valueOf(j16)));
    }

    @Override // za2.l, gb2.m
    public void L() {
        TextView micHeartText;
        String str;
        String str2;
        M(getMicHeartText());
        S(this.f390133h);
        e();
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            wa2.j anchorBattleResultWidget = getAnchorBattleResultWidget();
            xd2.p pVar = bindMicData.f296806a;
            String str3 = "";
            if (pVar == null || (str = pVar.f422721c) == null) {
                str = "";
            }
            if (pVar != null && (str2 = pVar.f422719a) != null) {
                str3 = str2;
            }
            anchorBattleResultWidget.c(str, str3);
            getAnchorBattleTipWidget().f(bindMicData.f296807b.f13002a < 0.5f);
        }
        if (getPluginAbility().Y().g().size() <= 2) {
            setBubbleLayoutScale(1.0f);
        } else {
            setBubbleLayoutScale(0.6f);
        }
        if (!z() || (micHeartText = getMicHeartText()) == null) {
            return;
        }
        setTouchDelegate(micHeartText);
        micHeartText.setOnClickListener(this);
    }

    @Override // za2.l
    public void T() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.av8, (ViewGroup) this, false);
        int i16 = R.id.g9c;
        if (((ImageView) q5.b.a(viewInflate, R.id.g9c)) != null) {
            i16 = R.id.f1j;
            if (((ConstraintLayout) q5.b.a(viewInflate, R.id.f1j)) != null) {
                i16 = R.id.afh;
                if (((Space) q5.b.a(viewInflate, R.id.afh)) != null) {
                    i16 = R.id.ejn;
                    if (((FrameLayout) q5.b.a(viewInflate, R.id.ejn)) != null) {
                        i16 = R.id.eop;
                        View viewA = q5.b.a(viewInflate, R.id.eop);
                        if (viewA != null) {
                            g1.a(viewA);
                            i16 = R.id.f41123ep0;
                            View viewA2 = q5.b.a(viewInflate, R.id.f41123ep0);
                            if (viewA2 != null) {
                                h1.a(viewA2);
                                i16 = R.id.f41133er0;
                                if (((ConstraintLayout) q5.b.a(viewInflate, R.id.f41133er0)) != null) {
                                    i16 = R.id.ewh;
                                    if (((FrameLayout) q5.b.a(viewInflate, R.id.ewh)) != null) {
                                        i16 = R.id.f41245f85;
                                        View viewA3 = q5.b.a(viewInflate, R.id.f41245f85);
                                        if (viewA3 != null) {
                                            v72.q.a(viewA3);
                                            i16 = R.id.f8q;
                                            View viewA4 = q5.b.a(viewInflate, R.id.f8q);
                                            if (viewA4 != null) {
                                                v72.u.a(viewA4);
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
                                                                    i17 = R.id.f42642qn3;
                                                                    if (((TextView) q5.b.a(viewInflate, R.id.f42642qn3)) != null) {
                                                                        kotlin.jvm.internal.o.f(roundCornerConstraintLayout, "getRoot(...)");
                                                                        W(roundCornerConstraintLayout);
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    public void U() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(getAudioPkLayout());
        if (m()) {
            cVar.d(getPkHearLayout().getId(), 3, getBattleBarSpace().getId(), 4);
            cVar.e(getPkHearLayout().getId(), 1, 0, 1, is4.a.b(getRoot().getContext(), 8));
            cVar.d(getPkHearLayout().getId(), 2, getFinderLiveMicAnchorAudioLayout().getId(), 1);
            cVar.d(getFinderLiveMicAnchorAudioLayout().getId(), 1, getPkHearLayout().getId(), 2);
            cVar.d(getFinderLiveMicAnchorAudioLayout().getId(), 3, getBattleBarSpace().getId(), 4);
        } else {
            cVar.e(getPkHearLayout().getId(), 2, 0, 2, is4.a.b(getRoot().getContext(), 8));
            cVar.d(getPkHearLayout().getId(), 3, getBattleBarSpace().getId(), 4);
            cVar.d(getFinderLiveMicAnchorAudioLayout().getId(), 3, getBattleBarSpace().getId(), 4);
            cVar.d(getFinderLiveMicAnchorAudioLayout().getId(), 1, 0, 1);
        }
        ViewGroup root = getRoot();
        kotlin.jvm.internal.o.e(root, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) root;
        cVar.a(constraintLayout);
        constraintLayout.setConstraintSet(null);
    }

    public final void V() {
        f0 f0Var;
        k0 k0VarY = getPluginAbility().Y();
        if (k0VarY == null || k0VarY.G() == null) {
            f0Var = null;
        } else {
            getSingleHeartLayout().setOnClickListener(this);
            getTeamHeartLayout().setOnClickListener(this);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            getSingleHeartLayout().setOnClickListener(null);
            getTeamHeartLayout().setOnClickListener(null);
        }
    }

    public final void W(ViewGroup rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        setRoot(rootView);
        View viewFindViewById = getRoot().findViewById(R.id.f1j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setAudioPkLayout((ConstraintLayout) viewFindViewById);
        View viewFindViewById2 = getRoot().findViewById(R.id.f_i);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setFinderLiveMicAnchorAudioLayout((ViewGroup) viewFindViewById2);
        View viewFindViewById3 = getRoot().findViewById(R.id.fqg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        setFinderLiveVoteBubbleRoot((ViewGroup) viewFindViewById3);
        View viewFindViewById4 = getRoot().findViewById(R.id.f8q);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        setFinderLiveLuckyMoneyBubbleUiRoot((ViewGroup) viewFindViewById4);
        View viewFindViewById5 = getRoot().findViewById(R.id.fak);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout((ViewGroup) viewFindViewById5);
        View viewFindViewById6 = getRoot().findViewById(R.id.f41245f85);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        setFinderLiveLotteryBubbleRoot((ViewGroup) viewFindViewById6);
        View viewFindViewById7 = getRoot().findViewById(R.id.fa_);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        setFinderLiveMicHeartText((TextView) viewFindViewById7);
        View viewFindViewById8 = getRoot().findViewById(R.id.f41123ep0);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        setAnchorBattleTipWidget(new wa2.w(viewFindViewById8, getPluginAbility()));
        View viewFindViewById9 = getRoot().findViewById(R.id.eop);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        setAnchorBattleResultWidget(new wa2.j((ViewGroup) viewFindViewById9));
        View viewFindViewById10 = getRoot().findViewById(R.id.fal);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        setPkHearLayout((ViewGroup) viewFindViewById10);
        View viewFindViewById11 = getRoot().findViewById(R.id.fa7);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        setSingleHeartLayout((ViewGroup) viewFindViewById11);
        View viewFindViewById12 = getRoot().findViewById(R.id.fa8);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        setSingleRangeText((TextView) viewFindViewById12);
        View viewFindViewById13 = getRoot().findViewById(R.id.fap);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        setSingleHeartText((TextView) viewFindViewById13);
        View viewFindViewById14 = getRoot().findViewById(R.id.qag);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        setSoloGiftIcon((ImageView) viewFindViewById14);
        View viewFindViewById15 = getRoot().findViewById(R.id.qam);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        setTeamGiftIcon((ImageView) viewFindViewById15);
        k4.f304092a.a3(getSingleRangeText());
        View viewFindViewById16 = getRoot().findViewById(R.id.fa9);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        setTeamHeartLayout((ViewGroup) viewFindViewById16);
        View viewFindViewById17 = getRoot().findViewById(R.id.qrm);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        setTeamHeartText((TextView) viewFindViewById17);
        View viewFindViewById18 = getRoot().findViewById(R.id.afh);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        setBattleBarSpace((Space) viewFindViewById18);
        View viewFindViewById19 = getRoot().findViewById(R.id.f41133er0);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        setBubbleLayout((ViewGroup) viewFindViewById19);
        View viewFindViewById20 = getRoot().findViewById(R.id.ejn);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        setAnchorCriticalLayoutView((FrameLayout) viewFindViewById20);
        View viewFindViewById21 = getRoot().findViewById(R.id.ewh);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        setAnchorCriticalGiftLayout((FrameLayout) viewFindViewById21);
        setAnchorAudioCoverView((ImageView) getRoot().findViewById(R.id.g9c));
        View viewFindViewById22 = getRoot().findViewById(R.id.f42642qn3);
        TextView textView = (TextView) viewFindViewById22;
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        kotlin.jvm.internal.o.f(viewFindViewById22, "also(...)");
        setPkExtraView((TextView) viewFindViewById22);
    }

    public final void X(h4 finderLiveBattleData) {
        kotlin.jvm.internal.o.g(finderLiveBattleData, "finderLiveBattleData");
        U();
        getTeamHeartLayout().setVisibility(8);
        getTeamHeartText().setText("0");
        getSingleHeartLayout().setVisibility(0);
        getSoloGiftIcon().setVisibility(8);
        getSingleHeartText().setTypeface(Typeface.defaultFromStyle(0));
        getSingleHeartText().setVisibility(8);
        getSingleRangeText().setVisibility(8);
        int iL = getPluginAbility().Y().l(getBindLinkMicUser());
        getSingleRangeText().setText(String.valueOf(iL));
        if (iL == 1) {
            getSingleRangeText().setTextColor(getContext().getResources().getColor(R.color.f35911pg));
            getSingleRangeText().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.ck_));
            getSingleHeartLayout().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8v));
        } else if (iL == 2) {
            getSingleRangeText().setTextColor(getContext().getResources().getColor(R.color.f35939q5));
            getSingleRangeText().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cnp));
            getSingleHeartLayout().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
        } else if (iL != 3) {
            getSingleRangeText().setTextColor(getContext().getResources().getColor(R.color.f35938q4));
            getSingleRangeText().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cl6));
            getSingleHeartLayout().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
        } else {
            getSingleRangeText().setTextColor(getContext().getResources().getColor(R.color.f35938q4));
            getSingleRangeText().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cnq));
            getSingleHeartLayout().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
        }
        if (finderLiveBattleData.f334441h != 1) {
            getSingleRangeText().setVisibility(0);
            Q(getSingleHeartText());
        } else {
            if (finderLiveBattleData.j()) {
                getSingleRangeText().setVisibility(0);
            }
            P(getSingleHeartText(), getSoloGiftIcon());
        }
    }

    public final void Y(h4 battleData) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        U();
        getSingleHeartLayout().setVisibility(8);
        getSingleRangeText().setText("0");
        getSingleHeartText().setText("0");
        getTeamHeartLayout().setVisibility(0);
        getTeamGiftIcon().setVisibility(8);
        getTeamHeartText().setTypeface(Typeface.defaultFromStyle(0));
        getTeamHeartText().setVisibility(8);
        if (battleData.f334441h == 1) {
            P(getTeamHeartText(), getTeamGiftIcon());
        } else {
            Q(getTeamHeartText());
        }
        if (n()) {
            getTeamHeartLayout().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.f38578a93));
        } else {
            getTeamHeartLayout().setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.f38577a92));
        }
    }

    @Override // wa2.l0
    public void c(h4 battleInfo) {
        LinkedList<nj0> list;
        kotlin.jvm.internal.o.g(battleInfo, "battleInfo");
        cg1 cg1Var = battleInfo.f334445l;
        if (cg1Var == null || (list = cg1Var.getList(1)) == null) {
            return;
        }
        for (nj0 nj0Var : list) {
            kotlin.jvm.internal.o.d(nj0Var);
            m2.j(getTAG(), "on battle extra type = " + nj0Var.getInteger(2) + " total = " + nj0Var.getLong(1) + ", diff = " + nj0Var.getLong(0), null);
            if (nj0Var.getInteger(2) == 1 && nj0Var.getLong(0) > 0) {
                setPkExtraValue(nj0Var.getLong(0));
                Animator animator = this.T;
                if (animator != null) {
                    animator.cancel();
                }
                boolean z16 = getFinderLiveMicAnchorAudioLayout().getVisibility() == 0;
                if (z16) {
                    getFinderLiveMicAnchorAudioLayout().setVisibility(8);
                }
                getPkExtraView().setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getPkExtraView(), "alpha", 0.5f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getPkExtraView(), "scaleX", 1.25f, 1.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getPkExtraView(), "scaleY", 1.25f, 1.0f);
                objectAnimatorOfFloat3.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getPkExtraView(), "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.setStartDelay(3000L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                animatorSet.addListener(new n(this, z16));
                this.T = animatorSet;
                animatorSet.start();
            }
        }
    }

    @Override // za2.l, wa2.l0
    public void e() {
        f0 f0Var;
        h4 h4VarG;
        V();
        k0 k0VarY = getPluginAbility().Y();
        if (k0VarY == null || (h4VarG = k0VarY.G()) == null) {
            f0Var = null;
        } else {
            if (h4VarG.h() || h4VarG.i()) {
                ViewGroup pkHearLayout = getPkHearLayout();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(pkHearLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                pkHearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(pkHearLayout, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderLiveMicHeartText, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderLiveMicHeartText.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(finderLiveMicHeartText, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                List listG = getPluginAbility().Y().g();
                if (listG.size() > 1) {
                    if (h4VarG.f334440g == 2) {
                        Y(h4VarG);
                    } else {
                        X(h4VarG);
                    }
                } else if (listG.size() == 1 && (!getPluginAbility().Y().j().isEmpty())) {
                    Y(h4VarG);
                } else {
                    super.e();
                    ViewGroup pkHearLayout2 = getPkHearLayout();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(pkHearLayout2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    pkHearLayout2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(pkHearLayout2, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                super.e();
                ViewGroup pkHearLayout3 = getPkHearLayout();
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(pkHearLayout3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                pkHearLayout3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(pkHearLayout3, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            super.e();
            getPkHearLayout().setVisibility(8);
        }
    }

    public final wa2.j getAnchorBattleResultWidget() {
        wa2.j jVar = this.D;
        if (jVar != null) {
            return jVar;
        }
        kotlin.jvm.internal.o.o("anchorBattleResultWidget");
        throw null;
    }

    public final wa2.w getAnchorBattleTipWidget() {
        wa2.w wVar = this.C;
        if (wVar != null) {
            return wVar;
        }
        kotlin.jvm.internal.o.o("anchorBattleTipWidget");
        throw null;
    }

    public final FrameLayout getAnchorCriticalGiftLayout() {
        FrameLayout frameLayout = this.R;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("anchorCriticalGiftLayout");
        throw null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public FrameLayout getAnchorCriticalLayout() {
        return getAnchorCriticalLayoutView();
    }

    public final FrameLayout getAnchorCriticalLayoutView() {
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("anchorCriticalLayoutView");
        throw null;
    }

    public final ConstraintLayout getAudioPkLayout() {
        ConstraintLayout constraintLayout = this.E;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        kotlin.jvm.internal.o.o("audioPkLayout");
        throw null;
    }

    public final Space getBattleBarSpace() {
        Space space = this.N;
        if (space != null) {
            return space;
        }
        kotlin.jvm.internal.o.o("battleBarSpace");
        throw null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public o92.a getBattleResultWidget() {
        return getAnchorBattleResultWidget();
    }

    @Override // za2.l, gb2.m, wa2.l0
    public s1 getBattleTipsWidget() {
        return getAnchorBattleTipWidget();
    }

    public final ViewGroup getBubbleLayout() {
        ViewGroup viewGroup = this.P;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("bubbleLayout");
        throw null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public FrameLayout getCriticalGiftLayout() {
        return getAnchorCriticalGiftLayout();
    }

    @Override // za2.l, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public final TextView getPkExtraView() {
        TextView textView = this.S;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("pkExtraView");
        throw null;
    }

    public final ViewGroup getPkHearLayout() {
        ViewGroup viewGroup = this.F;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("pkHearLayout");
        throw null;
    }

    public final ViewGroup getSingleHeartLayout() {
        ViewGroup viewGroup = this.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("singleHeartLayout");
        throw null;
    }

    public final TextView getSingleHeartText() {
        TextView textView = this.I;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("singleHeartText");
        throw null;
    }

    public final TextView getSingleRangeText() {
        TextView textView = this.H;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("singleRangeText");
        throw null;
    }

    public final ImageView getSoloGiftIcon() {
        ImageView imageView = this.K;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("soloGiftIcon");
        throw null;
    }

    @Override // wa2.i
    public String getTagString() {
        return "PkAnchorSelfWidget";
    }

    public final ImageView getTeamGiftIcon() {
        ImageView imageView = this.f237112J;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("teamGiftIcon");
        throw null;
    }

    public final ViewGroup getTeamHeartLayout() {
        ViewGroup viewGroup = this.L;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("teamHeartLayout");
        throw null;
    }

    public final TextView getTeamHeartText() {
        TextView textView = this.M;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("teamHeartText");
        throw null;
    }

    @Override // za2.l, cb2.m
    public void h() {
        super.h();
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setVisibility(8);
        }
        FrameLayout criticalGiftLayout = getCriticalGiftLayout();
        if (criticalGiftLayout == null) {
            return;
        }
        criticalGiftLayout.setVisibility(8);
    }

    @Override // wa2.l0
    public void i(boolean z16) {
        l92.h hVar;
        m2.j(getTAG(), "onBattleBarVisibilityChange " + z16, null);
        l92.a aVar = this.f390132g;
        if (!(((aVar == null || (hVar = aVar.f296807b) == null) ? 0.0f : hVar.f13003b) <= 0.1f)) {
            Space battleBarSpace = getBattleBarSpace();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(battleBarSpace, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            battleBarSpace.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(battleBarSpace, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (z16 != (getBattleBarSpace().getVisibility() == 0)) {
            n5.g1.a(getRoot(), null);
            Space battleBarSpace2 = getBattleBarSpace();
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(battleBarSpace2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            battleBarSpace2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(battleBarSpace2, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // wa2.i
    public boolean n() {
        String str;
        k0 k0VarY = getPluginAbility().Y();
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser == null || (str = bindLinkMicUser.f422719a) == null) {
            str = "";
        }
        return k0VarY.k(str) == qa2.k.f334070d;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    @Override // za2.l, android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r0 = 0
            if (r7 == 0) goto L27
            int r7 = r7.getId()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L28
        L27:
            r7 = r0
        L28:
            android.view.ViewGroup r1 = r6.getSingleHeartLayout()
            int r1 = r1.getId()
            r2 = 0
            r3 = 1
            if (r7 != 0) goto L35
            goto L3d
        L35:
            int r4 = r7.intValue()
            if (r4 != r1) goto L3d
        L3b:
            r1 = r3
            goto L50
        L3d:
            android.view.ViewGroup r1 = r6.getTeamHeartLayout()
            int r1 = r1.getId()
            if (r7 != 0) goto L48
            goto L4f
        L48:
            int r4 = r7.intValue()
            if (r4 != r1) goto L4f
            goto L3b
        L4f:
            r1 = r2
        L50:
            if (r1 == 0) goto L56
            r6.F()
            goto L81
        L56:
            android.widget.TextView r1 = r6.getMicHeartText()
            if (r1 == 0) goto L64
            int r0 = r1.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L64:
            boolean r7 = kotlin.jvm.internal.o.b(r7, r0)
            if (r7 == 0) goto L81
            android.widget.TextView r7 = r6.getMicHeartText()
            if (r7 == 0) goto L7c
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L78
            r7 = r3
            goto L79
        L78:
            r7 = r2
        L79:
            if (r7 != r3) goto L7c
            r2 = r3
        L7c:
            if (r2 == 0) goto L81
            r6.F()
        L81:
            java.lang.String r7 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorSelfWidget"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r6, r1, r2, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.o.onClick(android.view.View):void");
    }

    public final void setAnchorBattleResultWidget(wa2.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<set-?>");
        this.D = jVar;
    }

    public final void setAnchorBattleTipWidget(wa2.w wVar) {
        kotlin.jvm.internal.o.g(wVar, "<set-?>");
        this.C = wVar;
    }

    public final void setAnchorCriticalGiftLayout(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.R = frameLayout;
    }

    public final void setAnchorCriticalLayoutView(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.Q = frameLayout;
    }

    public final void setAudioPkLayout(ConstraintLayout constraintLayout) {
        kotlin.jvm.internal.o.g(constraintLayout, "<set-?>");
        this.E = constraintLayout;
    }

    public final void setBattleBarSpace(Space space) {
        kotlin.jvm.internal.o.g(space, "<set-?>");
        this.N = space;
    }

    public final void setBubbleLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.P = viewGroup;
    }

    public final void setBubbleLayoutScale(float f16) {
        getBubbleLayout().setScaleX(f16);
        getBubbleLayout().setScaleY(f16);
    }

    public final void setPkExtraView(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.S = textView;
    }

    public final void setPkHearLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.F = viewGroup;
    }

    public final void setSingleHeartLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.G = viewGroup;
    }

    public final void setSingleHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.I = textView;
    }

    public final void setSingleRangeText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.H = textView;
    }

    public final void setSoloGiftIcon(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.K = imageView;
    }

    public final void setTeamGiftIcon(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.f237112J = imageView;
    }

    public final void setTeamHeartLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.L = viewGroup;
    }

    public final void setTeamHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.M = textView;
    }
}
