package com.tencent.mm.plugin.luckymoney.story;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.d7;
import com.tencent.mm.plugin.luckymoney.ui.l3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dz0.a8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i9;
import rg0.j1;
import wq4.la5;

/* loaded from: classes10.dex */
public class x implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public int f137236a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f137237b = 0;

    /* renamed from: c, reason: collision with root package name */
    public float f137238c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137239d;

    public x(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137239d = envelopeAppBarLayout;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout appBarLayout, int i16) throws JSONException {
        int i17;
        c75.s0 s0Var;
        EnvelopeStoryViewPager envelopeStoryViewPager;
        TextView textView;
        LinearLayout linearLayout;
        EnvelopeStoryViewPager envelopeStoryViewPager2;
        View view;
        int i18;
        int iAbs = Math.abs(i16);
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137239d;
        int i19 = (totalScrollRange - envelopeAppBarLayout.f137091s1) - iAbs;
        int totalScrollRange2 = appBarLayout.getTotalScrollRange();
        int i26 = envelopeAppBarLayout.f137091s1;
        float f16 = i19 / ((totalScrollRange2 - i26) * 1.0f);
        float f17 = 1.0f - f16;
        boolean z16 = envelopeAppBarLayout.E1;
        Float fValueOf = Float.valueOf(0.0f);
        if (!z16) {
            float f18 = 1.0f - f17;
            envelopeAppBarLayout.f137106z.setAlpha(f18);
            if (iAbs <= envelopeAppBarLayout.f137086p1 || envelopeAppBarLayout.f137101x0 || envelopeAppBarLayout.D1 == 2) {
                envelopeAppBarLayout.f137090s.setAlpha(0.0f);
                envelopeAppBarLayout.f137092t.setAlpha(0.0f);
            } else {
                int totalScrollRange3 = appBarLayout.getTotalScrollRange() - i26;
                int i27 = envelopeAppBarLayout.f137086p1;
                float f19 = (iAbs - i27) / ((totalScrollRange3 - i27) * 1.0f);
                envelopeAppBarLayout.f137090s.setAlpha(f19);
                envelopeAppBarLayout.f137092t.setAlpha(f19);
            }
            envelopeAppBarLayout.N.setAlpha(f18);
        }
        if (envelopeAppBarLayout.f137101x0 && i19 >= 0 && i19 != (i18 = this.f137237b)) {
            Math.max(0, i18);
            envelopeAppBarLayout.f137098w.setTranslationY((-i16) / 2.0f);
            envelopeAppBarLayout.f137098w.getTranslationY();
        }
        if (envelopeAppBarLayout.f137103y != null) {
            int i28 = envelopeAppBarLayout.D1;
            if (i28 == 2) {
                if (appBarLayout.getTotalScrollRange() - iAbs == 0 && this.f137236a != iAbs) {
                    envelopeAppBarLayout.f137103y.setAlpha(0.0f);
                    if (envelopeAppBarLayout.i()) {
                        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = envelopeAppBarLayout.U;
                        View view2 = luckyMoneyNewDetailUI.mToplinkArea;
                        if (view2 != null && luckyMoneyNewDetailUI.f137527t2 != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(fValueOf);
                            Collections.reverse(arrayList);
                            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            envelopeAppBarLayout.U.f137527t2.setVisibility(8);
                        }
                    } else {
                        LuckyMoneyDetailUI luckyMoneyDetailUI = envelopeAppBarLayout.V;
                        if (luckyMoneyDetailUI != null && (view = luckyMoneyDetailUI.f137400s2) != null && luckyMoneyDetailUI.f137403t2 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(fValueOf);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            envelopeAppBarLayout.V.f137403t2.setVisibility(8);
                        }
                    }
                } else if (this.f137238c != f17) {
                    envelopeAppBarLayout.f137103y.setAlpha(f17);
                    if (envelopeAppBarLayout.i()) {
                        LinearLayout linearLayout2 = envelopeAppBarLayout.U.Y;
                        if (linearLayout2 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal3 = je0.c.f279565a;
                            arrayList3.add(Float.valueOf(f17));
                            Collections.reverse(arrayList3);
                            ie0.a.d(linearLayout2, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            linearLayout2.setAlpha(((Float) arrayList3.get(0)).floatValue());
                            ie0.a.f(linearLayout2, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        }
                        View view3 = envelopeAppBarLayout.U.mToplinkArea;
                        if (view3 != null) {
                            ArrayList arrayList4 = new ArrayList();
                            ThreadLocal threadLocal4 = je0.c.f279565a;
                            arrayList4.add(Float.valueOf(f17));
                            Collections.reverse(arrayList4);
                            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            view3.setAlpha(((Float) arrayList4.get(0)).floatValue());
                            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        }
                        LinearLayout linearLayout3 = envelopeAppBarLayout.U.f137538x0;
                        if (linearLayout3 != null) {
                            linearLayout3.setAlpha(1.0f - f17);
                            if (f17 == 0.0f && (envelopeStoryViewPager2 = envelopeAppBarLayout.f137098w) != null && envelopeStoryViewPager2.g1(envelopeAppBarLayout.f137093t1)) {
                                LinearLayout linearLayout4 = envelopeAppBarLayout.U.f137538x0;
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout4.getLayoutParams();
                                marginLayoutParams.rightMargin = is4.a.b(a3.f181960a, 40);
                                linearLayout4.setLayoutParams(marginLayoutParams);
                            }
                        }
                        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI2 = envelopeAppBarLayout.U;
                        if (luckyMoneyNewDetailUI2 != null && (linearLayout = luckyMoneyNewDetailUI2.f137514p1) != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal5 = je0.c.f279565a;
                            arrayList5.add(Float.valueOf(f17));
                            Collections.reverse(arrayList5);
                            ie0.a.d(linearLayout, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            linearLayout.setAlpha(((Float) arrayList5.get(0)).floatValue());
                            ie0.a.f(linearLayout, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        }
                        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI3 = envelopeAppBarLayout.U;
                        if (luckyMoneyNewDetailUI3 != null && (textView = luckyMoneyNewDetailUI3.f137527t2) != null) {
                            if (f17 == 0.0f) {
                                textView.setVisibility(8);
                            } else {
                                textView.setVisibility(0);
                            }
                        }
                    } else {
                        LuckyMoneyDetailUI luckyMoneyDetailUI2 = envelopeAppBarLayout.V;
                        if (luckyMoneyDetailUI2 != null) {
                            LinearLayout linearLayout5 = luckyMoneyDetailUI2.Y;
                            if (linearLayout5 != null) {
                                ArrayList arrayList6 = new ArrayList();
                                ThreadLocal threadLocal6 = je0.c.f279565a;
                                arrayList6.add(Float.valueOf(f17));
                                Collections.reverse(arrayList6);
                                ie0.a.d(linearLayout5, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                linearLayout5.setAlpha(((Float) arrayList6.get(0)).floatValue());
                                ie0.a.f(linearLayout5, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            }
                            View view4 = envelopeAppBarLayout.V.f137400s2;
                            if (view4 != null) {
                                ArrayList arrayList7 = new ArrayList();
                                ThreadLocal threadLocal7 = je0.c.f279565a;
                                arrayList7.add(Float.valueOf(f17));
                                Collections.reverse(arrayList7);
                                ie0.a.d(view4, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                view4.setAlpha(((Float) arrayList7.get(0)).floatValue());
                                ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            }
                            LinearLayout linearLayout6 = envelopeAppBarLayout.V.f137414x0;
                            if (linearLayout6 != null) {
                                linearLayout6.setAlpha(1.0f - f17);
                                if (f17 == 0.0f && (envelopeStoryViewPager = envelopeAppBarLayout.f137098w) != null && envelopeStoryViewPager.g1(envelopeAppBarLayout.f137093t1)) {
                                    LinearLayout linearLayout7 = envelopeAppBarLayout.V.f137414x0;
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) linearLayout7.getLayoutParams();
                                    marginLayoutParams2.rightMargin = is4.a.b(a3.f181960a, 40);
                                    linearLayout7.setLayoutParams(marginLayoutParams2);
                                }
                            }
                            LinearLayout linearLayout8 = envelopeAppBarLayout.V.f137390p1;
                            if (linearLayout8 != null) {
                                ArrayList arrayList8 = new ArrayList();
                                ThreadLocal threadLocal8 = je0.c.f279565a;
                                arrayList8.add(Float.valueOf(f17));
                                Collections.reverse(arrayList8);
                                ie0.a.d(linearLayout8, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                linearLayout8.setAlpha(((Float) arrayList8.get(0)).floatValue());
                                ie0.a.f(linearLayout8, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            }
                            TextView textView2 = envelopeAppBarLayout.V.f137403t2;
                            if (textView2 != null) {
                                if (f17 == 0.0f) {
                                    textView2.setVisibility(8);
                                } else {
                                    textView2.setVisibility(0);
                                }
                            }
                        }
                    }
                }
                this.f137238c = f17;
            } else if (i28 == 1) {
                int totalScrollRange4 = appBarLayout.getTotalScrollRange() - iAbs;
                if (totalScrollRange4 <= i26) {
                    envelopeAppBarLayout.f137103y.setAlpha(totalScrollRange4 / (i26 * 1.0f));
                } else {
                    envelopeAppBarLayout.f137103y.setAlpha(1.0f);
                }
            }
        }
        if (appBarLayout.getTotalScrollRange() - iAbs == 0 && this.f137236a != iAbs) {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "story view collapse", null);
            envelopeAppBarLayout.P.setClickable(false);
            if (envelopeAppBarLayout.H1 || envelopeAppBarLayout.G1) {
                envelopeAppBarLayout.G1 = false;
                envelopeAppBarLayout.H1 = false;
                envelopeAppBarLayout.f137099w1.f137116g = false;
                EnvelopeStoryViewPager envelopeStoryViewPager3 = envelopeAppBarLayout.f137098w;
                envelopeStoryViewPager3.needLoopPlay = false;
                envelopeStoryViewPager3.f137127h2.removeMessages(1);
                EnvelopeStoryVideoManager envelopeStoryVideoManager = envelopeStoryViewPager3.storyVideoManager;
                if (envelopeStoryVideoManager != null) {
                    envelopeStoryVideoManager.f137120n = null;
                }
                envelopeAppBarLayout.j(true);
                if (envelopeAppBarLayout.i()) {
                    ((d7) envelopeAppBarLayout.U.component(d7.class)).B3(false);
                } else {
                    LuckyMoneyDetailUI luckyMoneyDetailUI3 = envelopeAppBarLayout.V;
                    if (luckyMoneyDetailUI3 != null) {
                        ((l3) luckyMoneyDetailUI3.component(l3.class)).B3(false);
                    }
                }
                if (envelopeAppBarLayout.D1 == 2) {
                    if (envelopeAppBarLayout.i()) {
                        envelopeAppBarLayout.U.f7(true);
                    } else {
                        LuckyMoneyDetailUI luckyMoneyDetailUI4 = envelopeAppBarLayout.V;
                        if (luckyMoneyDetailUI4 != null) {
                            luckyMoneyDetailUI4.a7(true);
                        }
                    }
                    envelopeAppBarLayout.f137099w1.d(envelopeAppBarLayout.f137093t1);
                }
                envelopeAppBarLayout.m();
                if (envelopeAppBarLayout.O1) {
                    envelopeAppBarLayout.O1 = false;
                    int i29 = envelopeAppBarLayout.D1;
                    if (i29 == 1 || i29 == 2) {
                        g1.a(2);
                    }
                    i13.i.a(10);
                } else {
                    int i36 = envelopeAppBarLayout.D1;
                    if (i36 == 1 || i36 == 2) {
                        g1.a(1);
                    }
                    i13.i.a(9);
                }
            }
        } else if (iAbs == 0 && this.f137236a != iAbs) {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "story view expand", null);
            envelopeAppBarLayout.P.setClickable(true);
            if (!envelopeAppBarLayout.G1) {
                envelopeAppBarLayout.G1 = true;
                envelopeAppBarLayout.H1 = false;
                envelopeAppBarLayout.f137099w1.f137116g = true;
                EnvelopeStoryViewPager envelopeStoryViewPager4 = envelopeAppBarLayout.f137098w;
                envelopeStoryViewPager4.needLoopPlay = false;
                envelopeStoryViewPager4.f137127h2.removeMessages(1);
                EnvelopeStoryVideoManager envelopeStoryVideoManager2 = envelopeStoryViewPager4.storyVideoManager;
                if (envelopeStoryVideoManager2 != null) {
                    envelopeStoryVideoManager2.f137120n = null;
                }
                if (envelopeAppBarLayout.i()) {
                    ((d7) envelopeAppBarLayout.U.component(d7.class)).B3(true);
                } else {
                    LuckyMoneyDetailUI luckyMoneyDetailUI5 = envelopeAppBarLayout.V;
                    if (luckyMoneyDetailUI5 != null) {
                        ((l3) luckyMoneyDetailUI5.component(l3.class)).B3(true);
                    }
                }
                if (envelopeAppBarLayout.f137098w.g1(envelopeAppBarLayout.f137093t1) && (s0Var = (c75.s0) envelopeAppBarLayout.f137098w.o0(envelopeAppBarLayout.f137093t1)) != null) {
                    envelopeAppBarLayout.p(s0Var, envelopeAppBarLayout.f137093t1, false);
                }
                i13.i.f266222d = true;
                if (envelopeAppBarLayout.N1) {
                    envelopeAppBarLayout.N1 = false;
                    g1.f137181k = 1;
                    i17 = 2;
                } else {
                    i13.i.a(4);
                    i13.h.a(7, envelopeAppBarLayout.f137107z1);
                    i17 = 2;
                    g1.f137181k = 2;
                }
                int i37 = envelopeAppBarLayout.D1;
                if (i37 == i17 || i37 == 1) {
                    String str = i13.h.f266208a;
                    String str2 = envelopeAppBarLayout.f137105y1;
                    int i38 = envelopeAppBarLayout.P1;
                    int i39 = envelopeAppBarLayout.Q1;
                    g1.f137179i = str;
                    g1.f137171a = str2;
                    g1.f137176f = i38;
                    g1.f137177g = i39;
                    g1.f137178h = UUID.randomUUID().toString();
                    g1.f137180j = SystemClock.elapsedRealtime() / 1000;
                    if (envelopeAppBarLayout.D1 == 2) {
                        if (envelopeAppBarLayout.i()) {
                            envelopeAppBarLayout.U.f7(false);
                        } else {
                            LuckyMoneyDetailUI luckyMoneyDetailUI6 = envelopeAppBarLayout.V;
                            if (luckyMoneyDetailUI6 != null) {
                                luckyMoneyDetailUI6.a7(false);
                            }
                        }
                        envelopeAppBarLayout.f137099w1.d(envelopeAppBarLayout.f137093t1);
                        i13.h.a(5, envelopeAppBarLayout.f137107z1);
                        f1.a(2);
                    }
                }
                envelopeAppBarLayout.f137103y.setOnClickListener(null);
                envelopeAppBarLayout.f137103y.setClickable(false);
                envelopeAppBarLayout.f137090s.setOnClickListener(null);
                envelopeAppBarLayout.f137090s.setClickable(false);
                envelopeAppBarLayout.f137092t.setOnClickListener(null);
                envelopeAppBarLayout.f137092t.setClickable(false);
                la5 la5Var = envelopeAppBarLayout.f137102x1;
                if (la5Var != null && la5Var.f403896m == 4 && !envelopeAppBarLayout.R1) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("red_cover_id", envelopeAppBarLayout.f137102x1.f403900q);
                        jSONObject.put("finderusername", envelopeAppBarLayout.f137102x1.f403898o);
                        jSONObject.put("red_cover_type", 1);
                    } catch (Throwable th6) {
                        m2.e("MicroMsg.EnvelopeAppBarLayout", "jump finder error, ", th6);
                    }
                    ((a8) ((i9) bv4.n0.c(i9.class))).Ia("red_cover_link_unfold", 0, jSONObject, null);
                    envelopeAppBarLayout.R1 = true;
                }
                la5 la5Var2 = envelopeAppBarLayout.f137102x1;
                if (la5Var2 != null) {
                    if (la5Var2.f403896m == 1) {
                        i13.h.a(95, envelopeAppBarLayout.f137107z1);
                    }
                    if (envelopeAppBarLayout.f137102x1.f403896m == 2) {
                        i13.h.a(87, envelopeAppBarLayout.f137107z1);
                    }
                    if (envelopeAppBarLayout.f137102x1.f403896m == 3) {
                        i13.h.a(89, envelopeAppBarLayout.f137107z1);
                    }
                    if (envelopeAppBarLayout.f137102x1.f403896m == 4) {
                        i13.h.a(83, envelopeAppBarLayout.f137107z1);
                    }
                    if (envelopeAppBarLayout.f137102x1.f403896m == 5) {
                        i13.h.a(93, envelopeAppBarLayout.f137107z1);
                    }
                    if (envelopeAppBarLayout.f137102x1.f403896m == 6) {
                        i13.h.a(91, envelopeAppBarLayout.f137107z1);
                    }
                    if (envelopeAppBarLayout.f137102x1.f403896m == 7) {
                        i13.h.a(97, envelopeAppBarLayout.f137107z1);
                    }
                }
                if (envelopeAppBarLayout.S1) {
                    if (envelopeAppBarLayout.T1) {
                        j1.u().d().x(y2.USERINFO_LUCKY_MONEY_STORY_PREVIEW_GUIDE_TIME_INT_SYNC, 3);
                    } else {
                        j1.u().d().x(y2.USERINFO_LUCKY_MONEY_STORY_GUIDE_TIME_INT_SYNC, 3);
                    }
                }
            }
        } else if (appBarLayout.getTotalScrollRange() - iAbs == is4.a.b(a3.f181960a, 300) && this.f137236a != iAbs) {
            EnvelopeAppBarLayout.e(envelopeAppBarLayout);
        }
        if (envelopeAppBarLayout.K != null) {
            if (f16 > 1.0f) {
                m2.j("MicroMsg.EnvelopeAppBarLayout", "mOffsetChangedListener warning\uff01need reset currentPer\uff1a%s", Float.valueOf(f16));
                f16 = 0.0f;
            }
            View view5 = envelopeAppBarLayout.K;
            float f26 = (float) (f16 * 0.7d);
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(Float.valueOf(f26));
            Collections.reverse(arrayList9);
            ie0.a.d(view5, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList9.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$3", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f137236a = iAbs;
        this.f137237b = i19;
    }
}
