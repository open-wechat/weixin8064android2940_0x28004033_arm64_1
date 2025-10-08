package gb2;

import ah0.b0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.widget.VisibilityTextView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.k4;
import oh5.f0;
import org.json.JSONException;
import qb2.h4;
import s65.i2;
import s65.k2;
import s65.x5;
import v72.g1;
import v72.h1;
import v72.s0;
import v72.u0;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import wq4.iz3;
import x52.nl;

/* loaded from: classes14.dex */
public class s extends za2.o {
    public ImageView C;
    public ViewGroup D;
    public MMPAGView E;
    public wa2.w F;
    public wa2.j G;
    public ViewGroup H;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f237117J;
    public TextView K;
    public ImageView L;
    public ViewGroup M;
    public TextView N;
    public ImageView P;
    public ImageView Q;
    public Space R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    private final int getAvatarSize() {
        return p.f237113a[getCurWidgetMode().ordinal()] == 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs) : getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
    }

    private final int getMuteIconCircleSize() {
        return p.f237113a[getCurWidgetMode().ordinal()] == 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9) : getContext().getResources().getDimensionPixelSize(R.dimen.f36491ca);
    }

    private final int getMuteIconSize() {
        return p.f237113a[getCurWidgetMode().ordinal()] == 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn) : getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    @Override // gb2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K() throws org.json.JSONException {
        /*
            r5 = this;
            super.K()
            xd2.p r0 = r5.getBindLinkMicUser()
            r1 = 0
            if (r0 == 0) goto L10
            r2 = 1
            boolean r0 = r0.f422726h
            if (r0 != r2) goto L10
            goto L11
        L10:
            r2 = r1
        L11:
            if (r2 == 0) goto L45
            md2.k4 r0 = md2.k4.f304092a
            boolean r0 = r0.B1()
            if (r0 == 0) goto L45
            wa2.m0 r0 = r5.getPluginAbility()
            aj0.c r0 = r0.n()
            if (r0 == 0) goto L45
            aj0.b r2 = aj0.b.N4
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = "PARAM_FINDER_LIVE_PK_ANCHOR_IS_MUTE"
            r3.putBoolean(r4, r1)
            xd2.p r1 = r5.getBindLinkMicUser()
            if (r1 == 0) goto L3b
            java.lang.String r1 = r1.f422721c
            if (r1 != 0) goto L3d
        L3b:
            java.lang.String r1 = ""
        L3d:
            java.lang.String r4 = "PARAM_FINDER_LIVE_MIC_USER_NAME"
            r3.putString(r4, r1)
            r0.statusChange(r2, r3)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.s.K():void");
    }

    @Override // za2.o, gb2.m
    public void L() {
        String str;
        String str2;
        super.L();
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            t(getFinderLiveVideoLinkBottomBarAvatar());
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
        ah0.v.V(new r(this));
        e();
    }

    @Override // za2.o
    public void U() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.av6, (ViewGroup) this, false);
        int i16 = R.id.afh;
        if (((Space) q5.b.a(viewInflate, R.id.afh)) != null) {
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
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                                        int i17 = R.id.f41365fo2;
                                                        if (((TextView) q5.b.a(viewInflate, R.id.f41365fo2)) != null) {
                                                            i17 = R.id.f41366fo3;
                                                            if (((ImageView) q5.b.a(viewInflate, R.id.f41366fo3)) != null) {
                                                                i17 = R.id.f41367fo4;
                                                                if (((FrameLayout) q5.b.a(viewInflate, R.id.f41367fo4)) != null) {
                                                                    i17 = R.id.f42953m42;
                                                                    if (((FrameLayout) q5.b.a(viewInflate, R.id.f42953m42)) != null) {
                                                                        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
                                                                        Z(constraintLayout);
                                                                        return;
                                                                    }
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    public void W() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        ViewGroup root = getRoot();
        kotlin.jvm.internal.o.e(root, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        cVar.c((ConstraintLayout) root);
        if (m()) {
            cVar.b(getPkHearLayout().getId(), 1);
            cVar.b(getPkHearLayout().getId(), 2);
            cVar.b(getFinderLivePkAnchorAudioTipsLayout().getId(), 1);
            cVar.b(getFinderLivePkAnchorAudioTipsLayout().getId(), 2);
            cVar.d(getPkHearLayout().getId(), 3, getBattleBarSpace().getId(), 4);
            cVar.e(getPkHearLayout().getId(), 1, 0, 1, is4.a.b(getRoot().getContext(), 8));
            cVar.d(getPkHearLayout().getId(), 2, getFinderLivePkAnchorAudioTipsLayout().getId(), 1);
            cVar.d(getFinderLivePkAnchorAudioTipsLayout().getId(), 1, getPkHearLayout().getId(), 2);
            cVar.d(getFinderLivePkAnchorAudioTipsLayout().getId(), 3, getBattleBarSpace().getId(), 4);
        } else {
            cVar.b(getPkHearLayout().getId(), 1);
            cVar.b(getPkHearLayout().getId(), 2);
            cVar.b(getFinderLivePkAnchorAudioTipsLayout().getId(), 1);
            cVar.b(getFinderLivePkAnchorAudioTipsLayout().getId(), 2);
            cVar.e(getPkHearLayout().getId(), 2, 0, 2, is4.a.b(getRoot().getContext(), 8));
            cVar.d(getPkHearLayout().getId(), 3, getBattleBarSpace().getId(), 4);
            cVar.d(getFinderLivePkAnchorAudioTipsLayout().getId(), 3, getBattleBarSpace().getId(), 4);
            cVar.d(getFinderLivePkAnchorAudioTipsLayout().getId(), 1, 0, 1);
        }
        ViewGroup root2 = getRoot();
        kotlin.jvm.internal.o.e(root2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) root2;
        cVar.a(constraintLayout);
        constraintLayout.setConstraintSet(null);
    }

    public final void X(boolean z16) {
        if (z16) {
            getPkAudioModeIcon().setVisibility(4);
            getPkAudioModeIcon().n();
        } else {
            getPkAudioModeIcon().setVisibility(0);
            getPkAudioModeIcon().g();
        }
    }

    public final void Y() {
        f0 f0Var;
        if (getPluginAbility().Y().G() != null) {
            getSingleHeartLayout().setOnClickListener(this);
            getTeamHeartLayout().setOnClickListener(this);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            getSingleHeartLayout().setOnClickListener(null);
            getTeamHeartLayout().setOnClickListener(null);
        }
    }

    public final void Z(ViewGroup rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        setRoot(rootView);
        View viewFindViewById = getRoot().findViewById(R.id.fag);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setFinderLiveMicMuteIcon((FrameLayout) viewFindViewById);
        View viewFindViewById2 = getRoot().findViewById(R.id.fah);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setFinderLiveMicMuteIconWe((WeImageView) viewFindViewById2);
        View viewFindViewById3 = getRoot().findViewById(R.id.fak);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout((ViewGroup) viewFindViewById3);
        View viewFindViewById4 = getRoot().findViewById(R.id.fnz);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        setFinderLiveVideoLinkBottomBarAvatar((ImageView) viewFindViewById4);
        View viewFindViewById5 = getRoot().findViewById(R.id.f41363fo0);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        setFinderLiveVideoLinkBottomBarName((TextView) viewFindViewById5);
        setFinderLiveVideoLinkBottomBarUserLevel((TextView) getRoot().findViewById(R.id.f41365fo2));
        View viewFindViewById6 = getRoot().findViewById(R.id.f41366fo3);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        setFinderLiveVideoLinkCoverBg((ImageView) viewFindViewById6);
        View viewFindViewById7 = getRoot().findViewById(R.id.evg);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        setFinderLivePkAnchorAudioTipsLayout((ViewGroup) viewFindViewById7);
        View viewFindViewById8 = getRoot().findViewById(R.id.fal);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        setPkHearLayout((ViewGroup) viewFindViewById8);
        View viewFindViewById9 = getRoot().findViewById(R.id.fa7);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        setSingleHeartLayout((ViewGroup) viewFindViewById9);
        View viewFindViewById10 = getRoot().findViewById(R.id.fa8);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        setSingleRangeText((TextView) viewFindViewById10);
        View viewFindViewById11 = getRoot().findViewById(R.id.fap);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        setSingleHeartText((TextView) viewFindViewById11);
        setFinderLiveMicHeartText((TextView) getRoot().findViewById(R.id.fa_));
        View viewFindViewById12 = getRoot().findViewById(R.id.qag);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        setSoloGiftIcon((ImageView) viewFindViewById12);
        View viewFindViewById13 = getRoot().findViewById(R.id.qam);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        setTeamGiftIcon((ImageView) viewFindViewById13);
        View viewFindViewById14 = getRoot().findViewById(R.id.fa9);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        setTeamHeartLayout((ViewGroup) viewFindViewById14);
        View viewFindViewById15 = getRoot().findViewById(R.id.qrm);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        setTeamHeartText((TextView) viewFindViewById15);
        View viewFindViewById16 = getRoot().findViewById(R.id.afh);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        setBattleBarSpace((Space) viewFindViewById16);
        View viewFindViewById17 = getFinderLivePkAnchorAudioTipsLayout().findViewById(R.id.evh);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        setPkAudioModeIcon((MMPAGView) viewFindViewById17);
        k2 k2Var = k2.f352543a;
        getPkAudioModeIcon();
        i2[] i2VarArr = i2.f352507d;
        getPkAudioModeIcon().o(nl.f420402a.a(x5.f352707x0));
        MMPAGView pkAudioModeIcon = getPkAudioModeIcon();
        AssetManager assets = getRoot().getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        pkAudioModeIcon.k(assets, "finder_live_link_mic_wave.pag");
        getPkAudioModeIcon().setRepeatCount(-1);
        View viewFindViewById18 = getRoot().findViewById(R.id.f41123ep0);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        setAnchorBattleTipWidget(new wa2.w(viewFindViewById18, getPluginAbility()));
        View viewFindViewById19 = getRoot().findViewById(R.id.eop);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        setAnchorBattleResultWidget(new wa2.j((ViewGroup) viewFindViewById19));
        k4.f304092a.a3(getSingleRangeText());
        getFinderLiveVideoLinkBottomBarAvatar().setOnClickListener(this);
    }

    @Override // za2.o, cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    public final void a0(h4 battleData) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        W();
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
        if (battleData.f334441h != 1) {
            getSingleRangeText().setVisibility(0);
            Q(getSingleHeartText());
        } else {
            if (battleData.j()) {
                getSingleRangeText().setVisibility(0);
            }
            P(getSingleHeartText(), getSoloGiftIcon());
        }
    }

    public final void b0(h4 battleData) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        W();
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

    public final void c0() {
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("updateCoverBg isPk:");
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        sb6.append(bindLinkMicUser != null ? Boolean.valueOf(bindLinkMicUser.f422726h) : null);
        sb6.append(" audioMode:");
        xd2.p bindLinkMicUser2 = getBindLinkMicUser();
        sb6.append(bindLinkMicUser2 != null ? Boolean.valueOf(bindLinkMicUser2.f422734p) : null);
        sb6.append(" bgUrl:");
        xd2.p bindLinkMicUser3 = getBindLinkMicUser();
        sb6.append(bindLinkMicUser3 != null ? bindLinkMicUser3.f422733o : null);
        m2.j(tag, sb6.toString(), null);
        xd2.p bindLinkMicUser4 = getBindLinkMicUser();
        if (bindLinkMicUser4 != null) {
            if (bindLinkMicUser4.f422734p) {
                getFinderLivePkAnchorAudioTipsLayout().setVisibility(0);
                xd2.p bindLinkMicUser5 = getBindLinkMicUser();
                if (bindLinkMicUser5 != null) {
                    X(bindLinkMicUser5.f422732n);
                }
            } else {
                getPkAudioModeIcon().n();
                getFinderLivePkAnchorAudioTipsLayout().setVisibility(4);
            }
            if (!bindLinkMicUser4.f422734p) {
                getFinderLiveVideoLinkCoverBg().setVisibility(8);
                return;
            }
            String tag2 = getTAG();
            StringBuilder sb7 = new StringBuilder("[loadMicUserBg] liveRoomImg = ");
            iz3 iz3Var = bindLinkMicUser4.f422739u;
            sb7.append(iz3Var != null ? b0.g(iz3Var) : null);
            m2.j(tag2, sb7.toString(), null);
            getRoot().post(new q(bindLinkMicUser4, this));
        }
    }

    @Override // za2.o, cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    @Override // za2.o, wa2.l0
    public void e() {
        f0 f0Var;
        Y();
        h4 h4VarG = getPluginAbility().Y().G();
        if (h4VarG != null) {
            if (h4VarG.h() || h4VarG.i()) {
                ViewGroup pkHearLayout = getPkHearLayout();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(pkHearLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                pkHearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(pkHearLayout, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderLiveMicHeartText, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderLiveMicHeartText.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(finderLiveMicHeartText, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                List listG = getPluginAbility().Y().g();
                if (listG.size() > 1) {
                    if (h4VarG.f334440g == 2) {
                        b0(h4VarG);
                    } else {
                        a0(h4VarG);
                    }
                } else if (listG.size() == 1 && (!getPluginAbility().Y().j().isEmpty())) {
                    b0(h4VarG);
                } else {
                    super.e();
                    ViewGroup pkHearLayout2 = getPkHearLayout();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(pkHearLayout2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    pkHearLayout2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(pkHearLayout2, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                super.e();
                getPkHearLayout().setVisibility(8);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            super.e();
            getPkHearLayout().setVisibility(8);
        }
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    public final wa2.j getAnchorBattleResultWidget() {
        wa2.j jVar = this.G;
        if (jVar != null) {
            return jVar;
        }
        kotlin.jvm.internal.o.o("anchorBattleResultWidget");
        throw null;
    }

    public final wa2.w getAnchorBattleTipWidget() {
        wa2.w wVar = this.F;
        if (wVar != null) {
            return wVar;
        }
        kotlin.jvm.internal.o.o("anchorBattleTipWidget");
        throw null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    public final Space getBattleBarSpace() {
        Space space = this.R;
        if (space != null) {
            return space;
        }
        kotlin.jvm.internal.o.o("battleBarSpace");
        throw null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public o92.a getBattleResultWidget() {
        return getAnchorBattleResultWidget();
    }

    @Override // za2.o, gb2.m, wa2.l0
    public s1 getBattleTipsWidget() {
        return getAnchorBattleTipWidget();
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final ViewGroup getFinderLivePkAnchorAudioTipsLayout() {
        ViewGroup viewGroup = this.D;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLivePkAnchorAudioTipsLayout");
        throw null;
    }

    public final ImageView getFinderLiveVideoLinkBottomBarAvatar() {
        ImageView imageView = this.L;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("finderLiveVideoLinkBottomBarAvatar");
        throw null;
    }

    public final ImageView getFinderLiveVideoLinkCoverBg() {
        ImageView imageView = this.C;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("finderLiveVideoLinkCoverBg");
        throw null;
    }

    @Override // za2.o, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.o, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        return getFinderLiveMicNewNormalMicGiftItemLayout();
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        m2.j(getTAG(), "getLuckyMoneyRootView", null);
        return new RelativeLayout(getRoot().getContext());
    }

    @Override // za2.o, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public final MMPAGView getPkAudioModeIcon() {
        MMPAGView mMPAGView = this.E;
        if (mMPAGView != null) {
            return mMPAGView;
        }
        kotlin.jvm.internal.o.o("pkAudioModeIcon");
        throw null;
    }

    public final ViewGroup getPkHearLayout() {
        ViewGroup viewGroup = this.H;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("pkHearLayout");
        throw null;
    }

    public final ViewGroup getSingleHeartLayout() {
        ViewGroup viewGroup = this.I;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("singleHeartLayout");
        throw null;
    }

    public final TextView getSingleHeartText() {
        TextView textView = this.K;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("singleHeartText");
        throw null;
    }

    public final TextView getSingleRangeText() {
        TextView textView = this.f237117J;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("singleRangeText");
        throw null;
    }

    public final ImageView getSoloGiftIcon() {
        ImageView imageView = this.Q;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("soloGiftIcon");
        throw null;
    }

    @Override // wa2.i
    public String getTagString() {
        return "PkAnchorWidget";
    }

    public final ImageView getTeamGiftIcon() {
        ImageView imageView = this.P;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("teamGiftIcon");
        throw null;
    }

    public final ViewGroup getTeamHeartLayout() {
        ViewGroup viewGroup = this.M;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("teamHeartLayout");
        throw null;
    }

    public final TextView getTeamHeartText() {
        TextView textView = this.N;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("teamHeartText");
        throw null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // za2.o, cb2.m
    public void h() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView == null) {
            return;
        }
        giftRootView.setVisibility(8);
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
            ie0.a.d(battleBarSpace, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            battleBarSpace.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(battleBarSpace, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
            ie0.a.d(battleBarSpace2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            battleBarSpace2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(battleBarSpace2, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "onBattleBarVisibilityChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams = getFinderLivePkAnchorAudioTipsLayout().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = z16 ? is4.a.b(getContext(), 24) : is4.a.b(getContext(), 8);
            }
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

    @Override // za2.o, android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = getFinderLiveVideoLinkBottomBarAvatar().getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            V();
        } else {
            int id7 = getSingleHeartLayout().getId();
            boolean z16 = true;
            if (numValueOf == null || numValueOf.intValue() != id7) {
                int id8 = getTeamHeartLayout().getId();
                if (numValueOf == null || numValueOf.intValue() != id8) {
                    z16 = false;
                }
            }
            if (z16) {
                F();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverPkAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setAnchorBattleResultWidget(wa2.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<set-?>");
        this.G = jVar;
    }

    public final void setAnchorBattleTipWidget(wa2.w wVar) {
        kotlin.jvm.internal.o.g(wVar, "<set-?>");
        this.F = wVar;
    }

    public final void setBattleBarSpace(Space space) {
        kotlin.jvm.internal.o.g(space, "<set-?>");
        this.R = space;
    }

    public final void setFinderLivePkAnchorAudioTipsLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.D = viewGroup;
    }

    public final void setFinderLiveVideoLinkBottomBarAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.L = imageView;
    }

    public final void setFinderLiveVideoLinkCoverBg(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.C = imageView;
    }

    public final void setPkAudioModeIcon(MMPAGView mMPAGView) {
        kotlin.jvm.internal.o.g(mMPAGView, "<set-?>");
        this.E = mMPAGView;
    }

    public final void setPkHearLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.H = viewGroup;
    }

    public final void setSingleHeartLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.I = viewGroup;
    }

    public final void setSingleHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.K = textView;
    }

    public final void setSingleRangeText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f237117J = textView;
    }

    public final void setSoloGiftIcon(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.Q = imageView;
    }

    public final void setTeamGiftIcon(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.P = imageView;
    }

    public final void setTeamHeartLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.M = viewGroup;
    }

    public final void setTeamHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.N = textView;
    }

    @Override // gb2.m
    public void x() {
        ViewGroup.LayoutParams layoutParams = getFinderLiveVideoLinkBottomBarAvatar().getLayoutParams();
        if (layoutParams != null) {
            int avatarSize = getAvatarSize();
            layoutParams.width = avatarSize;
            layoutParams.height = avatarSize;
        }
        ViewGroup.LayoutParams layoutParams2 = getFinderLiveMicMuteIcon().getLayoutParams();
        if (layoutParams2 != null) {
            int muteIconSize = getMuteIconSize();
            layoutParams2.width = muteIconSize;
            layoutParams2.height = muteIconSize;
        }
        ViewGroup.LayoutParams layoutParams3 = getFinderLiveMicMuteIconWe().getLayoutParams();
        if (layoutParams3 != null) {
            int muteIconCircleSize = getMuteIconCircleSize();
            layoutParams3.width = muteIconCircleSize;
            layoutParams3.height = muteIconCircleSize;
        }
    }
}
