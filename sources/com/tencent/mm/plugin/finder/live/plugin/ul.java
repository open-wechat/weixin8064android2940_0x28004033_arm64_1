package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.jo1;
import wq4.kw1;
import wq4.uo1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class ul extends i {

    /* renamed from: p */
    public final com.tencent.mm.plugin.finder.live.widget.uj f108573p;

    /* renamed from: q */
    public final com.tencent.mm.plugin.finder.live.widget.ej f108574q;

    /* renamed from: r */
    public final com.tencent.mm.plugin.finder.live.widget.wj f108575r;

    /* renamed from: s */
    public String f108576s;

    /* renamed from: t */
    public z52.h f108577t;

    /* renamed from: u */
    public kotlinx.coroutines.q2 f108578u;

    /* renamed from: v */
    public final ConcurrentLinkedQueue f108579v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108579v = new ConcurrentLinkedQueue();
        View viewFindViewById = root.findViewById(R.id.f2t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.uj ujVar = new com.tencent.mm.plugin.finder.live.widget.uj((MMPAGView) viewFindViewById, this);
        this.f108573p = ujVar;
        com.tencent.mm.plugin.finder.live.widget.ej ejVar = new com.tencent.mm.plugin.finder.live.widget.ej(this);
        this.f108574q = ejVar;
        View viewFindViewById2 = root.findViewById(R.id.f0n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.wj wjVar = new com.tencent.mm.plugin.finder.live.widget.wj(viewFindViewById2, this);
        this.f108575r = wjVar;
        View view = wjVar.f113528a;
        view.getLayoutParams().height = ((int) (com.tencent.mm.ui.nk.b(view.getContext()).y * 0.16f)) + com.tencent.mm.ui.nk.c(view.getContext());
        view.setPadding(0, 0, 0, com.tencent.mm.ui.lk.a(view.getContext(), 48) + com.tencent.mm.ui.nk.c(view.getContext()));
        ul ulVar = ejVar.f111702a;
        MagicRewardView magicRewardViewB3 = h62.t.B3((h62.t) ulVar.P0(h62.t.class), "FinderLiveGiftPlayMagicRewardWidget_init", ulVar.f3734d, 0, null, 12, null);
        ejVar.f111703b = magicRewardViewB3;
        if (magicRewardViewB3 != null) {
            magicRewardViewB3.setVisibility(8);
        }
        if (md2.k4.f304092a.A1()) {
            MagicRewardView magicRewardView = ejVar.f111703b;
            if (magicRewardView != null) {
                magicRewardView.setOnClickListener(null);
            }
            MagicRewardView magicRewardView2 = ejVar.f111703b;
            if (magicRewardView2 != null) {
                magicRewardView2.setClickable(false);
            }
        } else {
            MagicRewardView magicRewardView3 = ejVar.f111703b;
            if (magicRewardView3 != null) {
                magicRewardView3.setWatchDispatchTouchEvent(new com.tencent.mm.plugin.finder.live.widget.zi(new WeakReference(ejVar)));
            }
        }
        boolean zA1 = md2.k4.f304092a.A1();
        MMPAGView mMPAGView = ujVar.f113318a;
        if (zA1) {
            mMPAGView.setOnClickListener(null);
            mMPAGView.setClickable(false);
        } else {
            mMPAGView.setOnTouchListener(new com.tencent.mm.plugin.finder.live.widget.gj(ujVar));
        }
        mMPAGView.a(new com.tencent.mm.plugin.finder.live.widget.hj(ujVar));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "setVisible visible:" + i16, null);
        }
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
        MMPAGView mMPAGView;
        LinkedList list;
        MMPAGView mMPAGView2;
        byte[] byteArray;
        String string;
        String string2;
        kotlinx.coroutines.q2 q2Var;
        kotlinx.coroutines.q2 q2Var2;
        uo1 uo1Var2;
        String string3;
        z52.h hVarE;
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
        com.tencent.mm.plugin.finder.live.widget.uj ujVar = this.f108573p;
        com.tencent.mm.plugin.finder.live.widget.ej ejVar = this.f108574q;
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
                    sb6.append(list3 != null ? ph5.n0.e0(list3, null, null, null, 0, null, sl.f108295d, 31, null) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", sb6.toString(), null);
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
                z52.h hVarB = jo1Var != null ? z52.h.J1.b(jo1Var) : qb2.w6.f335063a.e(str2);
                boolean z17 = hVarB != null && hVarB.c1();
                if (hVarB != null && (z17 || !com.tencent.mm.sdk.platformtools.x8.K0(hVarB.field_animationPagUrl))) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "show full screen gift,id:" + str2 + ", isRandomGift:" + z17 + ", info:" + hVarB + ",isForceReplace:" + z, null);
                    this.f108576s = str2;
                    this.f108577t = hVarB;
                    K0(0);
                    boolean z18 = ((zd2.v0) P0(zd2.v0.class)).f444170j5;
                    boolean zA1 = md2.k4.f304092a.A1();
                    StringBuilder sb7 = new StringBuilder("playGiftAnimation playViewIsPlaying:");
                    sb7.append((ujVar == null || (mMPAGView2 = ujVar.f113318a) == null) ? null : Boolean.valueOf(mMPAGView2.f()));
                    sb7.append(", randomItem:");
                    sb7.append((uo1Var == null || (list = uo1Var.getList(1)) == null) ? null : Integer.valueOf(list.size()));
                    sb7.append(", isForceReplace:");
                    sb7.append(z);
                    sb7.append(", isLandscape:");
                    sb7.append(v0());
                    sb7.append(", effectOff:");
                    sb7.append(z18);
                    sb7.append(", isAnchor:");
                    sb7.append(zA1);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", sb7.toString(), null);
                    if (!((ujVar == null || (mMPAGView = ujVar.f113318a) == null || !mMPAGView.f()) ? false : true) || z) {
                        if (zA1 || !z18 || z16) {
                            z52.h hVarE2 = this.f108577t;
                            if (hVarE2 == null) {
                                hVarE2 = qb2.w6.f335063a.e(this.f108576s);
                            }
                            z52.h hVar = hVarE2;
                            if (hVar != null) {
                                boolean zC1 = hVar.c1();
                                boolean zW0 = hVar.W0();
                                boolean z19 = hVar.field_use_rfx_pag;
                                StringBuilder sb8 = new StringBuilder("playGiftAnimation useRfx:");
                                sb8.append(z19);
                                sb8.append(" isRandomGift:");
                                sb8.append(zC1);
                                sb8.append(",isCustomGift:");
                                sb8.append(zW0);
                                sb8.append(",customGift:");
                                wq4.b70 b70VarJ0 = hVar.J0();
                                sb8.append(ah0.b0.g(b70VarJ0 != null ? b70VarJ0 : ""));
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", sb8.toString(), null);
                                ah0.v.V(new ol(this, i16, str));
                                if (!zC1) {
                                    ac2.l.f2427a.b(ac2.a.f2361h);
                                    String strP0 = v0() ? hVar.P0() : hVar.E0();
                                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                                    h0Var.f292782d = hVar.O0();
                                    if (!zW0) {
                                        if (ejVar != null) {
                                            ejVar.a("playGiftAnimation");
                                        }
                                        if (ujVar != null) {
                                            ujVar.b(z19, hVar, (String) h0Var.f292782d, strP0);
                                            break;
                                        }
                                    } else {
                                        ld2.u.n(this, null, null, new pl(this, hVar, z19, h0Var, strP0, null), 3, null);
                                        break;
                                    }
                                } else {
                                    LinkedList list4 = uo1Var != null ? uo1Var.getList(1) : null;
                                    if (list4 != null && (list4.isEmpty() ^ true)) {
                                        v1(list4, hVar);
                                        ac2.l.f2427a.b(ac2.a.f2362i);
                                        break;
                                    }
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "playGiftAnimation: giftInfo is null for id:" + this.f108576s, null);
                                break;
                            }
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "skip show full screen gift id:" + str2 + ", giftPath is null, isRandomGift:" + z17, null);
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
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "go to show fund anim, duration:" + aVar.f278517b, null);
                    if (ejVar != null) {
                        ejVar.a("playFundingTaskAnim");
                    }
                    if (ujVar != null) {
                        kw1 kw1Var = aVar.f278518c;
                        kw1 kw1Var2 = kw1Var instanceof kw1 ? kw1Var : null;
                        ul ulVar = ujVar.f113319b;
                        if (kw1Var2 == null) {
                            y62.r7 r7Var = (y62.r7) ulVar.T0(y62.r7.class);
                            if (r7Var != null && (q2Var = r7Var.f431614z) != null) {
                                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                                break;
                            }
                        } else {
                            y62.r7 r7Var2 = (y62.r7) ulVar.T0(y62.r7.class);
                            if (r7Var2 != null && (q2Var2 = r7Var2.f431614z) != null) {
                                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                            }
                            y62.r7 r7Var3 = (y62.r7) ulVar.T0(y62.r7.class);
                            if (r7Var3 != null) {
                                r7Var3.f431614z = ld2.u.n(ujVar.f113319b, null, null, new com.tencent.mm.plugin.finder.live.widget.oj(ujVar, false, kw1Var2, aVar, null), 3, null);
                                break;
                            }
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
                    hVarE = qb2.w6.f335063a.e(string3);
                } else {
                    z52.f fVar = z52.h.J1;
                    jo1 jo1Var2 = new jo1();
                    try {
                        jo1Var2.parseFrom(byteArray2);
                    } catch (Exception e26) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e26);
                    }
                    hVarE = fVar.b(jo1Var2);
                }
                if ((list5 != null && (list5.isEmpty() ^ true)) && hVarE != null) {
                    kotlinx.coroutines.q2 q2Var3 = this.f108578u;
                    if (q2Var3 != null && q2Var3.a()) {
                        z = true;
                    }
                    if (!z) {
                        kotlinx.coroutines.q2 q2Var4 = this.f108578u;
                        if (q2Var4 != null) {
                            kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "append random gift, restart", null);
                        v1(list5, hVarE);
                        break;
                    } else {
                        StringBuilder sb9 = new StringBuilder("append random gift, ");
                        LinkedList list6 = uo1Var2.getList(1);
                        sb9.append(list6 != null ? Integer.valueOf(list6.size()) : null);
                        sb9.append(", ");
                        LinkedList list7 = uo1Var2.getList(1);
                        sb9.append(list7 != null ? ph5.n0.e0(list7, null, null, null, 0, null, tl.f108433d, 31, null) : null);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", sb9.toString(), null);
                        this.f108579v.addAll(list5);
                        break;
                    }
                }
                break;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                s1("LIVE_EVENT_HIDE_FULL_SCREEN_GIFT");
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        kotlinx.coroutines.q2 q2Var;
        MagicRewardView magicRewardView;
        super.O0();
        kotlinx.coroutines.q2 q2Var2 = this.f108578u;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        com.tencent.mm.plugin.finder.live.widget.uj ujVar = this.f108573p;
        if (ujVar != null) {
            MMPAGView mMPAGView = ujVar.f113318a;
            mMPAGView.setAlpha(1.0f);
            if (!md2.k4.f304092a.A1()) {
                mMPAGView.setClickable(true);
            }
        }
        com.tencent.mm.plugin.finder.live.widget.ej ejVar = this.f108574q;
        if (ejVar != null) {
            if (!md2.k4.f304092a.A1() && (magicRewardView = ejVar.f111703b) != null) {
                magicRewardView.setClickable(true);
            }
            kk2.z zVar = ((h62.t) ejVar.f111702a.P0(h62.t.class)).f259304i;
            if (zVar != null) {
                zVar.b("FinderLiveGiftPlayMagicRewardWidget_unMount", mk2.c.f305684d);
            }
        }
        com.tencent.mm.plugin.finder.live.widget.wj wjVar = this.f108575r;
        if (wjVar != null) {
            View view = wjVar.f113528a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "unMount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "unMount", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = wjVar.f113528a;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "unMount", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "unMount", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ViewPropertyAnimator viewPropertyAnimator = wjVar.f113530c;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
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

    public final void s1(String source) {
        boolean z16;
        y62.k5 k5Var;
        kotlinx.coroutines.q2 q2Var;
        y62.j7 j7Var;
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", source + " hide full screen gift, id:" + this.f108576s, null);
        K0(8);
        kotlinx.coroutines.q2 q2Var2 = this.f108578u;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        com.tencent.mm.plugin.finder.live.widget.uj ujVar = this.f108573p;
        if (ujVar != null) {
            ujVar.a();
        }
        com.tencent.mm.plugin.finder.live.widget.ej ejVar = this.f108574q;
        if (ejVar != null) {
            ejVar.a(source);
        }
        com.tencent.mm.plugin.finder.live.widget.wj wjVar = this.f108575r;
        if (wjVar != null) {
            View view = wjVar.f113528a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = wjVar.f113528a;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ViewPropertyAnimator viewPropertyAnimator = wjVar.f113530c;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
        }
        y62.r7 r7Var = (y62.r7) T0(y62.r7.class);
        if (r7Var == null || (q2Var = r7Var.f431614z) == null) {
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "showFundingSucAnimJob isActive = " + q2Var.a(), null);
            if (q2Var.a() && (j7Var = (y62.j7) T0(y62.j7.class)) != null) {
                j7Var.P3();
            }
            z16 = true;
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        if (!(th0.q.Q1 != null ? z16 : false) || (k5Var = (y62.k5) T0(y62.k5.class)) == null) {
            return;
        }
        k5Var.S3();
    }

    public final void t1() {
        com.tencent.mm.plugin.finder.live.widget.wj wjVar;
        if (md2.k4.f304092a.A1() || (wjVar = this.f108575r) == null) {
            return;
        }
        boolean z16 = !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GIFT_HIDE_TIP_GUIDE_BOOLEAN_SYNC, false);
        if (z16) {
            ah0.v.T(1000L, new com.tencent.mm.plugin.finder.live.widget.vj(wjVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayTipsWidget", "tryShowHideTip showGiftTip:" + z16, null);
    }

    public final void u1() {
        com.tencent.mm.plugin.finder.live.widget.wj wjVar = this.f108575r;
        if (wjVar != null) {
            View view = wjVar.f113528a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideSingleGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideSingleGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = wjVar.f113528a;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideSingleGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGiftPlayTipsWidget", "hideSingleGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ViewPropertyAnimator viewPropertyAnimator = wjVar.f113530c;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GIFT_HIDE_TIP_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
        kn knVar = (kn) W0(kn.class);
        if (knVar != null) {
            knVar.P1(true);
        }
    }

    public final void v1(LinkedList linkedList, z52.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPluginV1", "start random gift animation, randomGifts:".concat(ph5.n0.e0(linkedList, null, null, null, 0, null, ql.f108000d, 31, null)), null);
        this.f108579v.addAll(linkedList);
        this.f108578u = ld2.u.n(this, kotlinx.coroutines.p1.f293216c, null, new rl(this, hVar, null), 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ld2.u.n(this, null, null, new nl(this, null), 3, null);
    }
}
