package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.jo1;
import wq4.kw1;
import wq4.uo1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class ll extends i {

    /* renamed from: p, reason: collision with root package name */
    public final MMPAGView f107352p;

    /* renamed from: q, reason: collision with root package name */
    public final View f107353q;

    /* renamed from: r, reason: collision with root package name */
    public ViewPropertyAnimator f107354r;

    /* renamed from: s, reason: collision with root package name */
    public String f107355s;

    /* renamed from: t, reason: collision with root package name */
    public z52.h f107356t;

    /* renamed from: u, reason: collision with root package name */
    public kotlinx.coroutines.q2 f107357u;

    /* renamed from: v, reason: collision with root package name */
    public final ConcurrentLinkedQueue f107358v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        View viewFindViewById = root.findViewById(R.id.f2t);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        ((MMPAGView) viewFindViewById).o(x52.nl.f420402a.a(s65.x5.B));
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById;
        this.f107352p = mMPAGView;
        View viewFindViewById2 = root.findViewById(R.id.f0n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f107353q = viewFindViewById2;
        this.f107358v = new ConcurrentLinkedQueue();
        viewFindViewById2.getLayoutParams().height = ((int) (com.tencent.mm.ui.nk.b(root.getContext()).y * 0.16f)) + com.tencent.mm.ui.nk.c(root.getContext());
        viewFindViewById2.setPadding(0, 0, 0, com.tencent.mm.ui.lk.a(root.getContext(), 48) + com.tencent.mm.ui.nk.c(root.getContext()));
        if (md2.k4.f304092a.A1()) {
            mMPAGView.setOnClickListener(null);
            mMPAGView.setClickable(false);
        } else {
            mMPAGView.setOnTouchListener(new sk(this));
        }
        mMPAGView.a(new tk(this));
    }

    public static final void s1(ll llVar) {
        llVar.getClass();
        if (md2.k4.f304092a.A1()) {
            return;
        }
        boolean z16 = !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GIFT_HIDE_TIP_GUIDE_BOOLEAN_SYNC, false);
        if (z16) {
            ah0.v.T(1000L, new kl(llVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "tryShowHideTip showGiftTip:" + z16, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (((zd2.e0) P0(zd2.e0.class)).D3()) {
            super.K0(8);
        } else {
            super.K0(i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        uo1 uo1Var;
        jo1 jo1Var;
        z52.h hVarE;
        LinkedList list;
        byte[] byteArray;
        String string;
        String string2;
        kotlinx.coroutines.q2 q2Var;
        kotlinx.coroutines.q2 q2Var2;
        uo1 uo1Var2;
        String string3;
        z52.h hVarE2;
        byte[] byteArray2;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 237) {
            if (bundle != null && bundle.getBoolean("isShow")) {
                K0(8);
                return;
            } else {
                K0(0);
            }
        }
        switch (iOrdinal) {
            case 74:
                int i16 = bundle != null ? bundle.getInt("PARAM_LIVE_GIFT_GESTURE_ID") : 0;
                String str = (bundle == null || (string2 = bundle.getString("PARAM_LIVE_GIFT_COMBO_ID")) == null) ? "" : string2;
                boolean z16 = bundle != null ? bundle.getBoolean("PARAM_LIVE_GIFT_IS_FROM_SELF", false) : false;
                String str2 = (bundle == null || (string = bundle.getString("PARAM_LIVE_GIFT_INFO_Id")) == null) ? "" : string;
                z = bundle != null ? bundle.getBoolean("PARAM_LIVE_GIFT_IS_FORCE_REPLACE", false) : false;
                uo1 uo1Var3 = new uo1();
                byte[] byteArray3 = bundle != null ? bundle.getByteArray("PARAM_LIVE_GIFT_RANDOM_ITEM") : null;
                if (byteArray3 == null) {
                    uo1Var = null;
                } else {
                    try {
                        uo1Var3.parseFrom(byteArray3);
                        uo1Var = uo1Var3;
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                if (uo1Var != null) {
                    StringBuilder sb6 = new StringBuilder("show random gift, ");
                    LinkedList list2 = uo1Var.getList(1);
                    sb6.append(list2 != null ? Integer.valueOf(list2.size()) : null);
                    sb6.append(", ");
                    LinkedList list3 = uo1Var.getList(1);
                    sb6.append(list3 != null ? ph5.n0.e0(list3, null, null, null, 0, null, il.f107015d, 31, null) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", sb6.toString(), null);
                }
                if (bundle == null || (byteArray = bundle.getByteArray("PARAM_LIVE_GIFT_INFO")) == null) {
                    jo1Var = null;
                } else {
                    jo1Var = new jo1();
                    try {
                        jo1Var.parseFrom(byteArray);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                    }
                }
                if (jo1Var != null) {
                    hVarE = z52.h.J1.b(jo1Var);
                } else {
                    hVarE = qb2.w6.f335063a.e(str2);
                    StringBuilder sb7 = new StringBuilder("showGift FinderLiveGiftLoader giftInfo is null:");
                    sb7.append(hVarE == null);
                    sb7.append(' ');
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", sb7.toString(), null);
                }
                boolean z17 = hVarE != null && hVarE.c1();
                if (hVarE != null && (z17 || !com.tencent.mm.sdk.platformtools.x8.K0(hVarE.field_animationPagUrl))) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "show full screen gift,id:" + str2 + ", isRandomGift:" + z17 + ", info:" + hVarE + ",isForceReplace:" + z, null);
                    this.f107355s = str2;
                    this.f107356t = hVarE;
                    K0(0);
                    boolean z18 = ((zd2.v0) P0(zd2.v0.class)).f444170j5;
                    boolean zA1 = md2.k4.f304092a.A1();
                    StringBuilder sb8 = new StringBuilder("playGiftAnimation playViewIsPlaying:");
                    MMPAGView mMPAGView = this.f107352p;
                    sb8.append(mMPAGView.f());
                    sb8.append(", randomItem:");
                    sb8.append((uo1Var == null || (list = uo1Var.getList(1)) == null) ? null : Integer.valueOf(list.size()));
                    sb8.append(", isForceReplace:");
                    sb8.append(z);
                    sb8.append(", isLandscape:");
                    sb8.append(v0());
                    sb8.append(", effectOff:");
                    sb8.append(z18);
                    sb8.append(", isAnchor:");
                    sb8.append(zA1);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", sb8.toString(), null);
                    if (!mMPAGView.f() || z) {
                        if (zA1 || !z18 || z16) {
                            z52.h hVarE3 = this.f107356t;
                            if (hVarE3 == null) {
                                hVarE3 = qb2.w6.f335063a.e(this.f107355s);
                            }
                            if (hVarE3 != null) {
                                boolean zC1 = hVarE3.c1();
                                ah0.v.V(new cl(this, i16, str));
                                if (!zC1) {
                                    String strP0 = v0() ? hVarE3.P0() : hVarE3.E0();
                                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                                    h0Var.f292782d = hVarE3.O0();
                                    mMPAGView.post(new dl(this, hVarE3, h0Var, strP0));
                                    break;
                                } else {
                                    LinkedList list4 = uo1Var != null ? uo1Var.getList(1) : null;
                                    if (list4 != null && (list4.isEmpty() ^ true)) {
                                        u1(list4, hVarE3);
                                        break;
                                    }
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "playGiftAnimation: giftInfo is null for id:" + this.f107355s, null);
                                break;
                            }
                        }
                    }
                } else {
                    StringBuilder sb9 = new StringBuilder("skip show full screen gift id:");
                    sb9.append(str2);
                    sb9.append(", giftPath is ");
                    sb9.append(hVarE != null ? hVarE.field_animationPagUrl : null);
                    sb9.append(", isRandomGift:");
                    sb9.append(z17);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", sb9.toString(), null);
                    break;
                }
                break;
            case 75:
                byte[] byteArray4 = bundle != null ? bundle.getByteArray("PARAM_LIVE_GIFT_FUNDING_SUC_MSG") : null;
                if (byteArray4 != null) {
                    xa1 xa1Var = new xa1();
                    try {
                        xa1Var.parseFrom(byteArray4);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e18);
                    }
                    j82.a aVar = new j82.a(xa1Var);
                    if (bundle.containsKey("PARAM_LIVE_GIFT_FUNDING_ANIM_DURATION")) {
                        aVar.f278517b = Long.valueOf(bundle.getLong("PARAM_LIVE_GIFT_FUNDING_ANIM_DURATION"));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "go to show fund anim, duration:" + aVar.f278517b, null);
                    kw1 kw1Var = aVar.f278518c;
                    if (!(kw1Var instanceof kw1)) {
                        kw1Var = null;
                    }
                    if (kw1Var == null) {
                        y62.r7 r7Var = (y62.r7) T0(y62.r7.class);
                        if (r7Var != null && (q2Var = r7Var.f431614z) != null) {
                            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                            break;
                        }
                    } else {
                        y62.r7 r7Var2 = (y62.r7) T0(y62.r7.class);
                        if (r7Var2 != null && (q2Var2 = r7Var2.f431614z) != null) {
                            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                        }
                        y62.r7 r7Var3 = (y62.r7) T0(y62.r7.class);
                        if (r7Var3 != null) {
                            r7Var3.f431614z = ld2.u.n(this, null, null, new bl(this, kw1Var, aVar, null), 3, null);
                            break;
                        }
                    }
                }
                break;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                uo1 uo1Var4 = new uo1();
                byte[] byteArray5 = bundle != null ? bundle.getByteArray("PARAM_LIVE_GIFT_RANDOM_ITEM") : null;
                if (byteArray5 == null) {
                    uo1Var2 = null;
                } else {
                    try {
                        uo1Var4.parseFrom(byteArray5);
                        uo1Var2 = uo1Var4;
                    } catch (Exception e19) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e19);
                    }
                }
                if (bundle == null || (string3 = bundle.getString("PARAM_LIVE_GIFT_INFO_Id")) == null) {
                    string3 = "";
                }
                LinkedList list5 = uo1Var2 != null ? uo1Var2.getList(1) : null;
                if (bundle == null || (byteArray2 = bundle.getByteArray("PARAM_LIVE_GIFT_INFO")) == null) {
                    hVarE2 = qb2.w6.f335063a.e(string3);
                } else {
                    z52.f fVar = z52.h.J1;
                    jo1 jo1Var2 = new jo1();
                    try {
                        jo1Var2.parseFrom(byteArray2);
                    } catch (Exception e26) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e26);
                    }
                    hVarE2 = fVar.b(jo1Var2);
                }
                if ((list5 != null && (list5.isEmpty() ^ true)) && hVarE2 != null) {
                    kotlinx.coroutines.q2 q2Var3 = this.f107357u;
                    if (q2Var3 != null && q2Var3.a()) {
                        z = true;
                    }
                    if (!z) {
                        kotlinx.coroutines.q2 q2Var4 = this.f107357u;
                        if (q2Var4 != null) {
                            kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "append random gift, restart", null);
                        u1(list5, hVarE2);
                        break;
                    } else {
                        StringBuilder sb10 = new StringBuilder("append random gift, ");
                        LinkedList list6 = uo1Var2.getList(1);
                        sb10.append(list6 != null ? Integer.valueOf(list6.size()) : null);
                        sb10.append(", ");
                        LinkedList list7 = uo1Var2.getList(1);
                        sb10.append(list7 != null ? ph5.n0.e0(list7, null, null, null, 0, null, jl.f107095d, 31, null) : null);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", sb10.toString(), null);
                        this.f107358v.addAll(list5);
                        break;
                    }
                }
                break;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                t1();
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        kotlinx.coroutines.q2 q2Var;
        super.O0();
        kotlinx.coroutines.q2 q2Var2 = this.f107357u;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        MMPAGView mMPAGView = this.f107352p;
        mMPAGView.setAlpha(1.0f);
        if (!md2.k4.f304092a.A1()) {
            mMPAGView.setClickable(true);
        }
        View view = this.f107353q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "unMount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "unMount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f107353q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "unMount", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "unMount", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ViewPropertyAnimator viewPropertyAnimator = this.f107354r;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        y62.r7 r7Var = (y62.r7) T0(y62.r7.class);
        if (r7Var == null || (q2Var = r7Var.f431614z) == null) {
            return;
        }
        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1() {
        y62.k5 k5Var;
        kotlinx.coroutines.q2 q2Var;
        y62.j7 j7Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "hide full screen gift, id:" + this.f107355s, null);
        K0(8);
        kotlinx.coroutines.q2 q2Var2 = this.f107357u;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        MMPAGView mMPAGView = this.f107352p;
        mMPAGView.setVisibility(8);
        mMPAGView.n();
        mMPAGView.setAlpha(1.0f);
        if (!md2.k4.f304092a.A1()) {
            mMPAGView.setClickable(true);
        }
        View view = this.f107353q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f107353q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ViewPropertyAnimator viewPropertyAnimator = this.f107354r;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        y62.r7 r7Var = (y62.r7) T0(y62.r7.class);
        if (r7Var != null && (q2Var = r7Var.f431614z) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "showFundingSucAnimJob isActive = " + q2Var.a(), null);
            if (q2Var.a() && (j7Var = (y62.j7) T0(y62.j7.class)) != null) {
                j7Var.P3();
            }
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        if (!(th0.q.Q1 != null) || (k5Var = (y62.k5) T0(y62.k5.class)) == null) {
            return;
        }
        k5Var.S3();
    }

    public final void u1(LinkedList linkedList, z52.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "start random gift animation, randomGifts:".concat(ph5.n0.e0(linkedList, null, null, null, 0, null, el.f106538d, 31, null)), null);
        this.f107358v.addAll(linkedList);
        this.f107357u = ld2.u.n(this, kotlinx.coroutines.p1.f293216c, null, new hl(this, hVar, null), 2, null);
    }
}
