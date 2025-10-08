package com.tencent.mm.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChangeTabbarToEvent;
import com.tencent.mm.autogen.events.EnableMainBottomTabSwitchEvent;
import com.tencent.mm.autogen.events.GetMainTabUnReadCountEvent;
import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.autogen.events.MultiTaskTabChangedEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.ob0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.AbstractTabChildActivity;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.contact.address.BaseAddressUIFragment;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.conversation.ConversationListView;
import com.tencent.mm.ui.conversation.MainUI;
import com.tencent.mm.ui.mogic.WxViewPager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import wq4.hh0;

/* loaded from: classes9.dex */
public class MainTabUI {

    /* renamed from: p */
    public static final HashMap f185347p;

    /* renamed from: a */
    public MMFragmentActivity f185348a;

    /* renamed from: b */
    public final yd f185349b = new yd();

    /* renamed from: c */
    public f8 f185350c;

    /* renamed from: d */
    public boolean f185351d;

    /* renamed from: e */
    public int f185352e;

    /* renamed from: f */
    public int f185353f;

    /* renamed from: g */
    public wd f185354g;

    /* renamed from: h */
    public y34.a f185355h;

    /* renamed from: i */
    public Boolean f185356i;

    /* renamed from: j */
    public final IListener f185357j;

    /* renamed from: k */
    public boolean f185358k;

    /* renamed from: l */
    public final IListener f185359l;

    /* renamed from: m */
    public final IListener f185360m;
    private TabsAdapter mTabsAdapter;
    private CustomViewPager mViewPager;

    /* renamed from: n */
    public boolean f185361n;

    /* renamed from: o */
    public final HashMap f185362o;

    /* renamed from: com.tencent.mm.ui.MainTabUI$1 */
    public class AnonymousClass1 extends IListener<ChangeTabbarToEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 277569697;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((ChangeTabbarToEvent) iEvent).f51381g.f214692a;
            if (i16 < 0 || i16 > 3) {
                return false;
            }
            MainTabUI mainTabUI = MainTabUI.this;
            if (i16 == 0) {
                mainTabUI.o("tab_main");
                return false;
            }
            if (i16 == 1) {
                mainTabUI.o("tab_address");
                return false;
            }
            if (i16 == 2) {
                mainTabUI.o("tab_find_friend");
                return false;
            }
            if (i16 != 3) {
                return false;
            }
            mainTabUI.o("tab_settings");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.MainTabUI$2 */
    public class AnonymousClass2 extends IListener<EnableMainBottomTabSwitchEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1510309336;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            EnableMainBottomTabSwitchEvent enableMainBottomTabSwitchEvent = (EnableMainBottomTabSwitchEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "EnableMainBottomTabSwitchEvent enable: %b", Boolean.valueOf(enableMainBottomTabSwitchEvent.f51455g.f214332a));
            boolean z16 = enableMainBottomTabSwitchEvent.f51455g.f214332a;
            MainTabUI mainTabUI = MainTabUI.this;
            mainTabUI.f185358k = z16;
            mainTabUI.m(z16);
            return true;
        }
    }

    /* renamed from: com.tencent.mm.ui.MainTabUI$3 */
    public class AnonymousClass3 extends IListener<GetMainTabUnReadCountEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1812910384;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            GetMainTabUnReadCountEvent getMainTabUnReadCountEvent = (GetMainTabUnReadCountEvent) iEvent;
            getMainTabUnReadCountEvent.f51751g.f212924a = MainTabUI.this.i();
            int i16 = getMainTabUnReadCountEvent.f51751g.f212924a;
            return true;
        }
    }

    public class TabsAdapter extends androidx.fragment.app.e2 implements ViewPager.OnPageChangeListener, u1 {
        private byte _hellAccFlag_;
        private BaseAddressUIFragment addressFragment;
        private int clickCount;
        private boolean isTabClicked;
        boolean[] mFragmentResumedFlags;
        private final WxViewPager mViewPager;

        public TabsAdapter(FragmentActivity fragmentActivity, WxViewPager wxViewPager) throws Resources.NotFoundException {
            super(fragmentActivity.getSupportFragmentManager(), 0);
            this.isTabClicked = false;
            this.clickCount = 0;
            this.mFragmentResumedFlags = new boolean[]{true, false, false, false};
            this.mViewPager = wxViewPager;
            wxViewPager.setAdapter(this);
            wxViewPager.setOnPageChangeListener(this);
        }

        private void fixAndroidOProgressBarOutScreenFlashProblem(int i16, float f16, int i17) {
            if (i17 != 0) {
                for (Integer num : MainTabUI.f185347p.values()) {
                    if (num.intValue() != i16 && !this.mFragmentResumedFlags[num.intValue()]) {
                        setFragmentLoadingIconVisibility(num.intValue(), 0);
                    }
                }
                return;
            }
            for (Integer num2 : MainTabUI.f185347p.values()) {
                if (num2.intValue() != i16) {
                    setFragmentLoadingIconVisibility(num2.intValue(), 8);
                } else if (!this.mFragmentResumedFlags[num2.intValue()]) {
                    setFragmentLoadingIconVisibility(num2.intValue(), 0);
                }
            }
        }

        private void reportSwitch(int i16) {
            int i17 = this.clickCount;
            if (i17 > 0) {
                this.clickCount = i17 - 1;
                if (i16 == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "1");
                } else if (i16 == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "2");
                } else if (i16 == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "3");
                } else if (i16 == 3) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "4");
                }
            } else if (i16 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "5");
            } else if (i16 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "6");
            } else if (i16 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10957, "7");
            }
            this.isTabClicked = false;
        }

        private void setFragmentLoadingIconVisibility(int i16, int i17) {
            View viewFindViewById;
            if (MainTabUI.this.h(i16) == null || MainTabUI.this.h(i16).getActivity() == null || (viewFindViewById = MainTabUI.this.h(i16).findViewById(R.id.imd)) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/MainTabUI$TabsAdapter", "setFragmentLoadingIconVisibility", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/MainTabUI$TabsAdapter", "setFragmentLoadingIconVisibility", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }

        @Override // androidx.viewpager.widget.a
        public int getCount() {
            return 4;
        }

        @Override // androidx.fragment.app.e2
        public Fragment getItem(int i16) {
            return MainTabUI.this.h(i16);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i16) {
            BaseAddressUIFragment baseAddressUIFragment;
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i16));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MainTabUI$TabsAdapter", "com/tencent/mm/ui/MainTabUI$TabsAdapterandroidx/viewpager/widget/ViewPager$OnPageChangeListener", "onPageScrollStateChanged", "(I)V", this, array);
            if (i16 == 0 && (baseAddressUIFragment = this.addressFragment) != null) {
                baseAddressUIFragment.b0(true);
                this.addressFragment = null;
            }
            wd wdVar = MainTabUI.this.f185354g;
            if (wdVar != null) {
                HomeUI homeUI = HomeUI.this;
                int i17 = homeUI.f185166o;
                MainTabUI mainTabUI = homeUI.f185171t;
                if (i17 == 0 && i16 == 1) {
                    homeUI.f185164m = mainTabUI.f185352e;
                } else if (i16 == 2) {
                    homeUI.f185165n = mainTabUI.f185352e;
                } else if (i16 == 0) {
                    homeUI.f185164m = 0;
                    homeUI.f185165n = 0;
                }
                homeUI.f185166o = i16;
            }
            ie0.a.h(this, "com/tencent/mm/ui/MainTabUI$TabsAdapter", "com/tencent/mm/ui/MainTabUI$TabsAdapterandroidx/viewpager/widget/ViewPager$OnPageChangeListener", "onPageScrollStateChanged", "(I)V");
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i16, float f16, int i17) throws Resources.NotFoundException {
            v1 v1Var = MainTabUI.this.f185349b.f199280g;
            if (v1Var != null) {
                LauncherUIBottomTabView launcherUIBottomTabView = (LauncherUIBottomTabView) v1Var;
                int i18 = (int) (255.0f * f16);
                int i19 = 255 - i18;
                float f17 = launcherUIBottomTabView.f185264u;
                float f18 = launcherUIBottomTabView.f185261r;
                float f19 = launcherUIBottomTabView.f185265v;
                float f26 = launcherUIBottomTabView.f185262s;
                float f27 = launcherUIBottomTabView.f185266w;
                float f28 = launcherUIBottomTabView.f185263t;
                int i26 = launcherUIBottomTabView.f185260q & (-16777216);
                int i27 = (((int) ((f17 * f16) + f18)) << 16) + (((int) ((f19 * f16) + f26)) << 8) + ((int) ((f27 * f16) + f28)) + i26;
                float f29 = 1.0f - f16;
                int i28 = (((int) ((f17 * f29) + f18)) << 16) + (((int) ((f19 * f29) + f26)) << 8) + ((int) ((f27 * f29) + f28)) + i26;
                if (i16 == 0) {
                    launcherUIBottomTabView.f185252f.f195740e.setFocusAlpha(i19);
                    launcherUIBottomTabView.f185254h.f195740e.setFocusAlpha(i18);
                    launcherUIBottomTabView.f185252f.f195741f.setTextColor(i28);
                    launcherUIBottomTabView.f185254h.f195741f.setTextColor(i27);
                } else if (i16 == 1) {
                    launcherUIBottomTabView.f185254h.f195740e.setFocusAlpha(i19);
                    launcherUIBottomTabView.f185253g.f195740e.setFocusAlpha(i18);
                    launcherUIBottomTabView.f185254h.f195741f.setTextColor(i28);
                    launcherUIBottomTabView.f185253g.f195741f.setTextColor(i27);
                } else if (i16 == 2) {
                    launcherUIBottomTabView.f185253g.f195740e.setFocusAlpha(i19);
                    launcherUIBottomTabView.f185255i.f195740e.setFocusAlpha(i18);
                    launcherUIBottomTabView.f185253g.f195741f.setTextColor(i28);
                    launcherUIBottomTabView.f185255i.f195741f.setTextColor(i27);
                }
                if (f16 == 0.0f) {
                    launcherUIBottomTabView.setTo(i16);
                }
            }
            wd wdVar = MainTabUI.this.f185354g;
            if (wdVar != null) {
                HomeUI homeUI = HomeUI.this;
                if ((!r7.q()) & (homeUI.f185154c != null)) {
                    homeUI.f185154c.L();
                }
                homeUI.f185163l = false;
                int i29 = homeUI.f185171t.f185352e;
                if (!(i29 == 3 && i16 == 2)) {
                    if (i29 == 2 && i16 == 2 && f16 > 0.0f) {
                        homeUI.p(homeUI.f185168q.getResources().getColor(R.color.a9e));
                        MenuItem menuItem = homeUI.F;
                        if (menuItem != null) {
                            menuItem.setVisible(false);
                        }
                        MenuItem menuItem2 = homeUI.G;
                        if (menuItem2 != null) {
                            menuItem2.setVisible(false);
                        }
                        TextView textView = homeUI.f185156e;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                    } else {
                        if (i29 == 3 && i16 == 3 && f16 == 0.0f) {
                            homeUI.f185163l = true;
                            homeUI.v(true);
                        } else {
                            if (i29 == 2 && i16 == 2 && f16 == 0.0f) {
                                homeUI.f185163l = true;
                                homeUI.v(true);
                            } else {
                                homeUI.f185163l = true;
                            }
                        }
                    }
                }
            }
            if (0.0f != f16) {
                if (this.addressFragment == null) {
                    this.addressFragment = (BaseAddressUIFragment) MainTabUI.this.h(1);
                }
                this.addressFragment.b0(false);
            } else {
                int i36 = MainTabUI.this.f185353f;
                MainTabUI mainTabUI = MainTabUI.this;
                int i37 = mainTabUI.f185353f;
                if (-1 == i37) {
                    mainTabUI.b(i37, mainTabUI.f185352e);
                    MainTabUI.this.c(i16);
                } else {
                    com.tencent.mm.sdk.platformtools.x3.h(new xd(this, i16));
                }
            }
            fixAndroidOProgressBarOutScreenFlashProblem(i16, f16, i17);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i16) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i16));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/ui/MainTabUI$TabsAdapter", "com/tencent/mm/ui/MainTabUI$TabsAdapterandroidx/viewpager/widget/ViewPager$OnPageChangeListener", "onPageSelected", "(I)V", this, array);
            if (!rg0.j1.b().m()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "on page position %d selected, but account not initialized.", Integer.valueOf(i16));
                ie0.a.h(this, "com/tencent/mm/ui/MainTabUI$TabsAdapter", "com/tencent/mm/ui/MainTabUI$TabsAdapterandroidx/viewpager/widget/ViewPager$OnPageChangeListener", "onPageSelected", "(I)V");
                return;
            }
            m42.g1 g1VarX0 = ((com.tencent.mm.plugin.finder.extension.reddot.f2) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke()).X0();
            if (g1VarX0 != null) {
                g1VarX0.k().post(new m42.w0(g1VarX0, i16));
            }
            if (i16 == 2) {
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                com.tencent.mm.plugin.finder.extension.reddot.i2 i2Var = com.tencent.mm.plugin.finder.extension.reddot.i2.f99788d;
                dz0.w6 w6Var = (dz0.w6) f5Var;
                w6Var.getClass();
                w6Var.ke().u(i2Var, null);
            } else {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Jb(com.tencent.mm.plugin.finder.extension.reddot.i2.f99788d);
            }
            pp2.d8 d8Var = (pp2.d8) bv4.n0.c(pp2.d8.class);
            boolean z16 = true;
            boolean z17 = i16 == 2;
            com.tencent.mm.plugin.finder.extension.reddot.s1 s1Var = (com.tencent.mm.plugin.finder.extension.reddot.s1) d8Var;
            s1Var.f100104f = z17;
            if (z17) {
                boolean z18 = (oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u662f\u5426\u5141\u8bb8\u64a4\u56de\u53d1\u73b0\u9875\u5e95\u90e8tab\u7ea2\u70b9", iw1.c0.clicfg_enable_revoke_finder_discovery_reddot, 0, false, ob0.f120143d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120164o).getValue()).p()).intValue()) == 1;
                if (z18 != s1Var.f100108m) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.NewDiscoveryRedDotHandler", "modify enableRevokeReddot from " + s1Var.f100108m + " to " + z18, null);
                }
                s1Var.f100108m = z18;
            }
            if (z17) {
                s1Var.ga(false);
            } else {
                hh0 hh0VarIa = s1Var.Ia();
                if (hh0VarIa.getBoolean(26)) {
                    s1Var.f100103e = 105;
                    com.tencent.mm.sdk.platformtools.q3 q3Var = s1Var.f100105g;
                    q3Var.removeCallbacksAndMessages(null);
                    q3Var.post(new com.tencent.mm.plugin.finder.extension.reddot.i1(s1Var, false, "4Tab", hh0VarIa));
                }
            }
            bv4.n0.c(vt2.q1.class);
            sb0.w1 w1Var = (sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class));
            w1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onPageSelected, " + i16, null);
            if (i16 == 0) {
                w1Var.Ba("chats");
                w1Var.Ka(3, 0);
            } else if (i16 == 1) {
                w1Var.Ba("contacts");
                w1Var.Ka(3, 0);
            } else if (i16 == 2) {
                w1Var.Ba("discover");
            } else if (i16 == 3) {
                w1Var.Ba("me");
            }
            if (i16 == 2) {
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().a(2);
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().Q("Discovery");
            } else if (i16 == 3) {
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().a(1);
            }
            reportSwitch(i16);
            MainTabUI mainTabUI = MainTabUI.this;
            mainTabUI.f185353f = mainTabUI.f185352e;
            mainTabUI.f185352e = i16;
            mainTabUI.f185349b.a(i16);
            MainTabUI.this.f185348a.supportInvalidateOptionsMenu();
            MainTabUI mainTabUI2 = MainTabUI.this;
            MMFragment mMFragmentH = mainTabUI2.h(mainTabUI2.f185352e);
            MainTabUI mainTabUI3 = MainTabUI.this;
            if (mainTabUI3.f185353f == 1 && mainTabUI3.f185352e != 1) {
                nt0.n8.b().q().w(340226, Long.valueOf(System.currentTimeMillis()));
            }
            if (MainTabUI.this.f185352e == 1 && System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.x8.k1((Long) nt0.n8.b().q().l(340226, null), 0L) >= 180000) {
                ((BaseAddressUIFragment) mMFragmentH).Z();
            }
            if (MainTabUI.this.f185352e == 0) {
                ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(true);
            } else {
                ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
            }
            if (mMFragmentH != null) {
                String name = MainTabUI.this.f185348a.getClass().getName();
                com.tencent.matrix.lifecycle.owners.f0.f34155x.g(name + "#" + mMFragmentH.getClass().getSimpleName());
            }
            MainTabUI mainTabUI4 = MainTabUI.this;
            wd wdVar = mainTabUI4.f185354g;
            if (wdVar != null) {
                int i17 = mainTabUI4.f185352e;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "tabChange %s", Integer.valueOf(i17));
                HomeUI homeUI = HomeUI.this;
                if (i17 == 3) {
                    homeUI.f185163l = true;
                }
                if (i17 != 0) {
                    homeUI.getClass();
                    int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getColor(R.color.a07);
                    if (homeUI.K != null) {
                        homeUI.K.setBackgroundColor(color);
                    }
                } else if (homeUI.K != null) {
                    homeUI.K.setBackground(null);
                }
                Boolean bool = HomeUI.Z;
                homeUI.v(true);
                int color2 = homeUI.f185168q.getResources().getColor(R.color.a07);
                int color3 = homeUI.f185168q.getResources().getColor(R.color.bx);
                int color4 = homeUI.f185168q.getResources().getColor(R.color.FG_0);
                homeUI.a(1.0f, color2, 0);
                homeUI.c(1.0f, color3, color4);
                MMFragment mMFragmentH2 = homeUI.f185171t.h(0);
                if (mMFragmentH2 instanceof MainUI) {
                    boolean z19 = i17 == 0;
                    ConversationListView conversationListView = ((MainUI) mMFragmentH2).f194433o;
                    if (conversationListView != null) {
                        conversationListView.setIsCurrentMainUI(z19);
                    }
                    if (z19) {
                        qo4.o oVar = qo4.o.f338546a;
                        if (oVar.d()) {
                            if (!oVar.e() ? false : oVar.c().getBoolean("biz_time_preload_at_chat_list", false)) {
                                oVar.g();
                            }
                        }
                    }
                }
                homeUI.f();
            }
            HomeUITabChangeEvent homeUITabChangeEvent = new HomeUITabChangeEvent();
            homeUITabChangeEvent.f51785g.f213766a = MainTabUI.this.f185352e;
            homeUITabChangeEvent.e();
            boolean z26 = oj.s0() && oj.N(MainTabUI.this.f185348a.getTaskId());
            if (oj.t0() && oj.O(MainTabUI.this.f185348a.getContentResolver()) && oj.A()) {
                int i18 = MainTabUI.this.f185348a.getResources().getConfiguration().orientation;
            }
            if (z26) {
                MMFragmentActivity mMFragmentActivity = MainTabUI.this.f185348a;
                if (qk.a(qk.f196400a, mMFragmentActivity.getTaskId()) != 1 && m7.a(m7.f195949a, mMFragmentActivity.getTaskId()) != 1 && o9.a(o9.f196274a, mMFragmentActivity.getTaskId()) != 1 && dk.a(mMFragmentActivity.getTaskId()) != 1 && uf.a(mMFragmentActivity.getTaskId()) != 1) {
                    z16 = false;
                }
                if (!z16) {
                    MainTabUI mainTabUI5 = MainTabUI.this;
                    if (mainTabUI5.f185352e == 0 && mainTabUI5.f185356i.booleanValue()) {
                        ie0.a.h(this, "com/tencent/mm/ui/MainTabUI$TabsAdapter", "com/tencent/mm/ui/MainTabUI$TabsAdapterandroidx/viewpager/widget/ViewPager$OnPageChangeListener", "onPageSelected", "(I)V");
                        return;
                    }
                    Intent intent = new Intent(MainTabUI.this.f185348a, (Class<?>) EmptyActivity.class);
                    intent.addFlags(67108864);
                    MMFragmentActivity mMFragmentActivity2 = MainTabUI.this.f185348a;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(mMFragmentActivity2, arrayList2.toArray(), "com/tencent/mm/ui/MainTabUI$TabsAdapter", "onPageSelected", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMFragmentActivity2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(mMFragmentActivity2, "com/tencent/mm/ui/MainTabUI$TabsAdapter", "onPageSelected", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "start empty activity", null);
                }
            }
            ie0.a.h(this, "com/tencent/mm/ui/MainTabUI$TabsAdapter", "com/tencent/mm/ui/MainTabUI$TabsAdapterandroidx/viewpager/widget/ViewPager$OnPageChangeListener", "onPageSelected", "(I)V");
        }

        @Override // com.tencent.mm.ui.u1
        public void onTabClick(int i16) throws Resources.NotFoundException {
            yd ydVar;
            pp2.e9 e9Var;
            com.tencent.mm.plugin.finder.extension.reddot.f fVar;
            com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var;
            MainTabUI mainTabUI = MainTabUI.this;
            if (!mainTabUI.f185358k) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "now cannot change tab", null);
                return;
            }
            if (i16 == mainTabUI.f185352e) {
                MMFragment mMFragmentH = mainTabUI.h(i16);
                if (mMFragmentH instanceof AbstractTabChildActivity.AbStractTabFragment) {
                    ((AbstractTabChildActivity.AbStractTabFragment) mMFragmentH).W();
                    return;
                }
                return;
            }
            this.isTabClicked = true;
            this.clickCount++;
            this.mViewPager.setCurrentItem(i16, false);
            if (i16 != 3) {
                if (i16 != 2 || (ydVar = MainTabUI.this.f185349b) == null || (e9Var = ydVar.f199279f) == null || (j9Var = (fVar = (com.tencent.mm.plugin.finder.extension.reddot.f) e9Var).f99684c) == null) {
                    return;
                }
                fVar.b(2, j9Var.f99559c, j9Var.f99558b);
                return;
            }
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262145, 266241);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262156, 266241);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262147, 266241);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262149, 266241);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262152, 266241);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().i(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, 266241);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC, com.tencent.mm.storage.y2.USERINFO_NEW_BANDAGE_WATCHER_ME_TAB_STRING_SYNC);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zL = ke0.a.g().l(352280);
            if (zL) {
                ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                ke0.a.g().p(352280, false);
            }
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14872, 6, Integer.valueOf(ke0.a.g().b(262156, 266241) ? 1 : 0), "", "", 0);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_MY_ENTRY_TAB_REDDOT_BOOLEAN_SYNC, Boolean.FALSE);
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ia(zL ? 7L : 8L, "");
            com.tencent.mm.plugin.setting.ui.setting.g gVar = com.tencent.mm.plugin.setting.ui.setting.g.f151584a;
            com.tencent.mm.plugin.setting.ui.setting.g.f151586c = false;
        }
    }

    static {
        HashMap map = new HashMap();
        f185347p = map;
        map.put("tab_main", 0);
        map.put("tab_address", 1);
        map.put("tab_find_friend", 2);
        map.put("tab_settings", 3);
    }

    public MainTabUI() {
        new HashSet();
        this.f185352e = -1;
        this.f185353f = -1;
        this.f185356i = Boolean.FALSE;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f185357j = new IListener<ChangeTabbarToEvent>(b0Var) { // from class: com.tencent.mm.ui.MainTabUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 277569697;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((ChangeTabbarToEvent) iEvent).f51381g.f214692a;
                if (i16 < 0 || i16 > 3) {
                    return false;
                }
                MainTabUI mainTabUI = MainTabUI.this;
                if (i16 == 0) {
                    mainTabUI.o("tab_main");
                    return false;
                }
                if (i16 == 1) {
                    mainTabUI.o("tab_address");
                    return false;
                }
                if (i16 == 2) {
                    mainTabUI.o("tab_find_friend");
                    return false;
                }
                if (i16 != 3) {
                    return false;
                }
                mainTabUI.o("tab_settings");
                return false;
            }
        };
        this.f185358k = true;
        this.f185359l = new IListener<EnableMainBottomTabSwitchEvent>(b0Var2) { // from class: com.tencent.mm.ui.MainTabUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1510309336;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EnableMainBottomTabSwitchEvent enableMainBottomTabSwitchEvent = (EnableMainBottomTabSwitchEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "EnableMainBottomTabSwitchEvent enable: %b", Boolean.valueOf(enableMainBottomTabSwitchEvent.f51455g.f214332a));
                boolean z16 = enableMainBottomTabSwitchEvent.f51455g.f214332a;
                MainTabUI mainTabUI = MainTabUI.this;
                mainTabUI.f185358k = z16;
                mainTabUI.m(z16);
                return true;
            }
        };
        this.f185360m = new IListener<GetMainTabUnReadCountEvent>(b0Var2) { // from class: com.tencent.mm.ui.MainTabUI.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1812910384;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetMainTabUnReadCountEvent getMainTabUnReadCountEvent = (GetMainTabUnReadCountEvent) iEvent;
                getMainTabUnReadCountEvent.f51751g.f212924a = MainTabUI.this.i();
                int i16 = getMainTabUnReadCountEvent.f51751g.f212924a;
                return true;
            }
        };
        this.f185361n = false;
        this.f185362o = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r7) {
        /*
            r6 = this;
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r2 = 0
            r0[r2] = r1
            int r1 = r6.f185352e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3 = 1
            r0[r3] = r1
            com.tencent.mm.ui.base.CustomViewPager r1 = r6.mViewPager
            if (r1 == 0) goto L19
            r1 = r3
            goto L1a
        L19:
            r1 = r2
        L1a:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r4 = 2
            r0[r4] = r1
            java.util.HashMap r1 = r6.f185362o
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4 = 3
            r0[r4] = r1
            java.lang.String r1 = "MicroMsg.LauncherUI.MainTabUI"
            java.lang.String r4 = "change tab to %d, cur tab %d, has init tab %B, tab cache size %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
            com.tencent.mm.ui.base.CustomViewPager r0 = r6.mViewPager
            if (r0 == 0) goto Lbe
            if (r7 < 0) goto Lbe
            com.tencent.mm.ui.MainTabUI$TabsAdapter r0 = r6.mTabsAdapter
            if (r0 == 0) goto L48
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r7 <= r0) goto L48
            goto Lbe
        L48:
            int r0 = r6.f185352e
            if (r0 != r7) goto L55
            java.util.HashMap r0 = r6.f185362o
            int r0 = r0.size()
            if (r0 == 0) goto L55
            return
        L55:
            int r0 = r6.f185352e
            r6.f185352e = r7
            com.tencent.mm.ui.yd r1 = r6.f185349b
            r1.a(r7)
            com.tencent.mm.ui.base.CustomViewPager r7 = r6.mViewPager
            if (r7 == 0) goto L75
            r1 = -1
            if (r0 != r1) goto L6b
            int r0 = r6.f185352e
            r7.setCurrentItemNotify(r0, r2)
            goto L70
        L6b:
            int r0 = r6.f185352e
            r7.setCurrentItem(r0, r2)
        L70:
            int r7 = r6.f185352e
            r6.c(r7)
        L75:
            int r7 = r6.f185352e
            if (r7 != 0) goto L89
            java.lang.String r7 = com.tencent.matrix.lifecycle.owners.f0.f34132a
            boolean r7 = com.tencent.matrix.lifecycle.owners.f0.f34152u
            if (r7 == 0) goto L89
            nt0.w7 r7 = nt0.n8.f()
            com.tencent.mm.booter.notification.x r7 = (com.tencent.mm.booter.notification.x) r7
            r7.j(r3)
            goto L92
        L89:
            nt0.w7 r7 = nt0.n8.f()
            com.tencent.mm.booter.notification.x r7 = (com.tencent.mm.booter.notification.x) r7
            r7.j(r2)
        L92:
            int r7 = r6.f185352e
            if (r7 == 0) goto Lbe
            com.tencent.mm.ui.MMFragment r7 = r6.h(r2)
            boolean r0 = r7 instanceof com.tencent.mm.ui.conversation.MainUI
            if (r0 == 0) goto Lbe
            com.tencent.mm.ui.conversation.MainUI r7 = (com.tencent.mm.ui.conversation.MainUI) r7
            com.tencent.mm.ui.conversation.ConversationListView r0 = r7.f194433o
            if (r0 == 0) goto Lbe
            boolean r0 = r0.p()
            if (r0 == 0) goto Lbe
            com.tencent.mm.ui.conversation.ConversationListView r7 = r7.f194433o
            boolean r0 = r7.f194374g
            if (r0 == 0) goto Lbb
            com.tencent.mm.plugin.taskbar.ui.r r0 = r7.f194377m
            if (r0 == 0) goto Lbb
            com.tencent.mm.plugin.taskbar.ui.z r0 = (com.tencent.mm.plugin.taskbar.ui.z) r0
            r4 = 0
            r0.b(r4, r2, r3)
        Lbb:
            r7.s()
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MainTabUI.a(int):void");
    }

    public void b(int i16, int i17) {
        if (i16 == i17) {
            return;
        }
        androidx.lifecycle.m1 m1VarH = h(i16);
        if (m1VarH != null && (m1VarH instanceof p7)) {
            ((p7) m1VarH).t();
        }
        androidx.lifecycle.m1 m1VarH2 = h(i17);
        if (m1VarH2 != null && (m1VarH2 instanceof p7)) {
            ((p7) m1VarH2).m();
        }
        ca4.i0 i0Var = (ca4.i0) ((ab0.u) bv4.n0.c(ab0.u.class));
        i0Var.getClass();
        String str = null;
        String str2 = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? null : "MoreTabUI" : "FindMoreFriendUI" : "AddressUI" : "MainUI";
        if (str2 != null) {
            i0Var.da(str2, 4);
        }
        if (i17 == 0) {
            str = "MainUI";
        } else if (i17 == 1) {
            str = "AddressUI";
        } else if (i17 == 2) {
            str = "FindMoreFriendUI";
        } else if (i17 == 3) {
            str = "MoreTabUI";
        }
        if (str == null) {
            return;
        }
        i0Var.da(str, 3);
    }

    public void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "deliverOnTabResume %s", Integer.valueOf(i16));
        androidx.lifecycle.m1 m1VarH = h(i16);
        if (m1VarH == null) {
            return;
        }
        if (m1VarH instanceof p7) {
            ((p7) m1VarH).n();
            this.f185350c.getClass();
        }
        this.mTabsAdapter.mFragmentResumedFlags[i16] = true;
    }

    public void d() {
        v1 v1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "doOnCreate", null);
        CustomViewPager customViewPager = (CustomViewPager) this.f185348a.findViewById(R.id.kod);
        this.mViewPager = customViewPager;
        customViewPager.setOffscreenPageLimit(4);
        m(true);
        this.mViewPager.setCanSlideBySide(false);
        this.mTabsAdapter = new TabsAdapter(this.f185348a, this.mViewPager);
        yd ydVar = this.f185349b;
        v1 v1Var2 = ydVar.f199280g;
        if (v1Var2 != null) {
            ((LauncherUIBottomTabView) v1Var2).a();
        }
        if (LauncherUI.getInstance() != null) {
            a(LauncherUI.getInstance().f185246x);
        } else {
            a(0);
        }
        ViewGroup viewGroup = (ViewGroup) this.mViewPager.getParent();
        TabsAdapter tabsAdapter = this.mTabsAdapter;
        v1 v1Var3 = ydVar.f199280g;
        if (v1Var3 != null) {
            v1Var3.setOnTabClickListener(null);
            View view = (View) ydVar.f199280g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MainTabUnreadMgr", "resetNavBarPos", "(Landroid/view/ViewGroup;Lcom/tencent/mm/ui/BaseLauncherUITabView$IOnTabClick;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MainTabUnreadMgr", "resetNavBarPos", "(Landroid/view/ViewGroup;Lcom/tencent/mm/ui/BaseLauncherUITabView$IOnTabClick;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (viewGroup != null) {
                viewGroup.removeView((View) ydVar.f199280g);
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        LauncherUIBottomTabView launcherUIBottomTabView = new LauncherUIBottomTabView(ydVar.f199277d);
        launcherUIBottomTabView.setId(R.id.huj);
        if (viewGroup != null) {
            layoutParams.gravity = 80;
            viewGroup.addView(launcherUIBottomTabView, layoutParams);
        }
        ydVar.f199280g = launcherUIBottomTabView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(launcherUIBottomTabView, arrayList2.toArray(), "com/tencent/mm/ui/MainTabUnreadMgr", "resetNavBarPos", "(Landroid/view/ViewGroup;Lcom/tencent/mm/ui/BaseLauncherUITabView$IOnTabClick;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        launcherUIBottomTabView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(launcherUIBottomTabView, "com/tencent/mm/ui/MainTabUnreadMgr", "resetNavBarPos", "(Landroid/view/ViewGroup;Lcom/tencent/mm/ui/BaseLauncherUITabView$IOnTabClick;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ydVar.f199280g.setOnTabClickListener(tabsAdapter);
        if (v1Var3 != null && v1Var3 != (v1Var = ydVar.f199280g)) {
            ((LauncherUIBottomTabView) v1Var).g(v1Var3.getShowFriendPoint());
            ((LauncherUIBottomTabView) ydVar.f199280g).b(v1Var3.getSettingsPoint());
            ((LauncherUIBottomTabView) ydVar.f199280g).k(v1Var3.getMainTabUnread());
            ((LauncherUIBottomTabView) ydVar.f199280g).i(v1Var3.getContactTabUnread());
            ((LauncherUIBottomTabView) ydVar.f199280g).j(v1Var3.getFriendTabUnread());
            ((LauncherUIBottomTabView) ydVar.f199280g).l(v1Var3.getSettingsTabUnread());
            ydVar.f199280g.setTo(v1Var3.getCurIdx());
        }
        pp2.e9 e9Var = ydVar.f199279f;
        if (e9Var != null) {
            MMFragmentActivity activity = ydVar.f199277d;
            com.tencent.mm.plugin.finder.extension.reddot.f fVar = (com.tencent.mm.plugin.finder.extension.reddot.f) e9Var;
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.sdk.platformtools.m2.j("DiscoveryFinderRedDotMgr", "registerDiscoveryObserver...", null);
            androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99848b;
            androidx.lifecycle.k0 k0Var = fVar.f99685d;
            ah0.v.x(j0Var, activity, k0Var);
            ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.f99852d, activity, fVar.f99686e);
            ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.Q, activity, k0Var);
            ((com.tencent.mm.plugin.finder.extension.reddot.f) ydVar.f199279f).f99682a = ydVar.f199291u;
            v1 v1Var4 = ydVar.f199280g;
            if (v1Var4 instanceof LauncherUIBottomTabView) {
                TextView friendUnreadCountView = ((LauncherUIBottomTabView) v1Var4).getFriendUnreadCountView();
                if (friendUnreadCountView != null) {
                    com.tencent.mm.plugin.finder.extension.reddot.f fVar2 = (com.tencent.mm.plugin.finder.extension.reddot.f) ydVar.f199279f;
                    fVar2.getClass();
                    s65.a1.h(friendUnreadCountView, new com.tencent.mm.plugin.finder.extension.reddot.e(fVar2));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.MainTabUnreadMgr", "registerFinderRedDotObserve unReadView is null!", null);
                }
                ImageView imageView = ((LauncherUIBottomTabView) ydVar.f199280g).f185253g.f195743h;
                if (imageView != null) {
                    com.tencent.mm.plugin.finder.extension.reddot.f fVar3 = (com.tencent.mm.plugin.finder.extension.reddot.f) ydVar.f199279f;
                    fVar3.getClass();
                    s65.a1.h(imageView, new com.tencent.mm.plugin.finder.extension.reddot.d(fVar3));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.MainTabUnreadMgr", "registerFinderRedDotObserve unReadView is null!", null);
                }
            }
        }
        pp2.w8 w8Var = (pp2.w8) bv4.n0.c(pp2.w8.class);
        MMFragmentActivity owner = ydVar.f199277d;
        he heVar = new he(ydVar);
        ((dz0.x7) w8Var).getClass();
        kotlin.jvm.internal.o.g(owner, "owner");
        ah0.v.V(new dz0.v7(owner, heVar));
        com.tencent.mm.ui.tools.mb.b(new com.tencent.mm.ui.tools.lb() { // from class: com.tencent.mm.ui.MainTabUI$$a
            @Override // com.tencent.mm.ui.tools.lb
            public final void a() {
                this.f185363a.f185349b.f199280g.a();
            }
        }, this.f185348a);
    }

    public void e() {
        this.f185357j.dead();
        this.f185359l.dead();
        this.f185360m.dead();
        this.f185362o.clear();
        CustomViewPager customViewPager = this.mViewPager;
        if (customViewPager != null) {
            customViewPager.setCanSlide(false);
            this.mViewPager.setCanSlideBySide(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(boolean z16) {
        pp2.b8 b8Var;
        MainUI mainUI;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "onResume start :%d, chattingShow:%s", Integer.valueOf(this.f185352e), Boolean.valueOf(z16));
        HashMap map = this.f185362o;
        if (map.size() != 0) {
            MMFragment mMFragmentH = h(this.f185352e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "notifyCurrentTabResumeUI, mCurIndex:%s", Integer.valueOf(this.f185352e));
            if (mMFragmentH != 0) {
                ((p7) mMFragmentH).F();
            }
            if (mMFragmentH != 0 && pg.d.c() && mMFragmentH.getActivity() != null) {
                com.tencent.matrix.lifecycle.owners.f0.f34155x.g(mMFragmentH.getActivity().getClass().getName() + "#" + mMFragmentH.getClass().getSimpleName());
            }
        }
        if (this.f185351d && this.f185348a.getIntent().hasExtra("isScrollFirst") && this.f185348a.getIntent().hasExtra("isShowHeader") && (mainUI = (MainUI) map.get(0)) != null) {
            mainUI.b0(this.f185348a.getIntent().getBooleanExtra("isShowHeader", false), this.f185348a.getIntent().getBooleanExtra("isShowHeaderWithAnim", false), this.f185348a.getIntent().getBooleanExtra("isScrollFirst", true));
        }
        if (this.f185351d) {
            this.f185351d = false;
            o("tab_main");
        }
        MainUI mainUI2 = (MainUI) map.get(0);
        if (mainUI2 != null) {
            mainUI2.Y();
        }
        if (this.f185352e != 0 || z16) {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(false);
        } else {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(true);
        }
        p7 p7Var = (p7) h(this.f185352e);
        if (p7Var != null) {
            p7Var.G();
        }
        this.f185351d = false;
        int iG = com.tencent.mm.sdk.platformtools.c2.g(this.f185348a.getIntent(), "preferred_tab", 0);
        if (iG != 0) {
            a(iG);
            this.f185348a.getIntent().putExtra("preferred_tab", 0);
        }
        this.f185357j.alive();
        this.f185359l.alive();
        this.f185360m.alive();
        final yd ydVar = this.f185349b;
        v1 v1Var = ydVar.f199280g;
        if (rg0.j1.a()) {
            nt0.n8.b().q().a(ydVar.f199288r);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().a(ydVar.f199287q);
            ((ht4.y0) nt0.n8.b().s()).a(ydVar);
            ydVar.f199284n.alive();
            ydVar.f199290t.alive();
            ydVar.f199285o.alive();
        }
        pp2.e9 e9Var = ydVar.f199279f;
        if (e9Var != null) {
            ((com.tencent.mm.plugin.finder.extension.reddot.f) e9Var).f99687f.alive();
            pp2.c9.X(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "Discovery", null, 2, null);
        }
        ol.j.f320412g.a(new le(ydVar, new Runnable() { // from class: com.tencent.mm.ui.yd$$b
            @Override // java.lang.Runnable
            public final void run() {
                ((g63.i) ((d50.k) bv4.n0.c(d50.k.class))).aa(1, ydVar.f199280g.getSettingsPoint());
            }
        }));
        tt.z zVar = (tt.z) bv4.n0.c(tt.z.class);
        tt.y listener = ydVar.f199289s;
        ut.o1 o1Var = (ut.o1) zVar;
        synchronized (o1Var) {
            kotlin.jvm.internal.o.g(listener, "listener");
            o1Var.f375511e.add(listener);
        }
        if (!this.f185361n && (b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class)) != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).fa(this.f185348a, 1);
        }
        this.f185361n = false;
    }

    public MMFragment g() {
        return (MMFragment) this.f185362o.get(Integer.valueOf(this.f185352e));
    }

    public MMFragment h(int i16) {
        MMFragment mMFragment = null;
        if (i16 < 0) {
            return null;
        }
        HashMap map = this.f185362o;
        if (map.containsKey(Integer.valueOf(i16))) {
            return (MMFragment) map.get(Integer.valueOf(i16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "create tab %d", Integer.valueOf(i16));
        Bundle bundle = new Bundle();
        if (i16 == 0) {
            bundle.putInt(MainUI.class.getName(), 0);
            mMFragment = (MMFragment) Fragment.instantiate(this.f185348a, MainUI.class.getName(), bundle);
            if (mMFragment instanceof MainUI) {
                MainUI mainUI = (MainUI) mMFragment;
                MMFragmentActivity mMFragmentActivity = this.f185348a;
                mainUI.f194432n = mMFragmentActivity;
                ConversationListView conversationListView = mainUI.f194433o;
                if (conversationListView != null) {
                    conversationListView.setActivity(mMFragmentActivity);
                }
                y34.a aVar = this.f185355h;
                mainUI.C = aVar;
                ConversationListView conversationListView2 = mainUI.f194433o;
                if (conversationListView2 != null) {
                    conversationListView2.setActionBarUpdateCallback(aVar);
                }
            }
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).j(true);
            kq1.a aVar2 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(mMFragment, qq1.c.MainUI);
            aVar2.sd(mMFragment, qq1.a.Main);
            aVar2.xd(mMFragment, 4, 16, false);
        } else if (i16 == 1) {
            mMFragment = (MMFragment) Fragment.instantiate(this.f185348a, MvvmAddressUIFragment.class.getName(), bundle);
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(mMFragment, qq1.c.MvvmAddressUIFragment)).sd(mMFragment, qq1.a.Contacts);
        } else if (i16 == 2) {
            bundle.putInt(FindMoreFriendsUI.class.getName(), 2);
            mMFragment = (MMFragment) Fragment.instantiate(this.f185348a, FindMoreFriendsUI.class.getName(), bundle);
            kq1.a aVar3 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(mMFragment, qq1.c.FindMoreFriendsUI);
            aVar3.sd(mMFragment, qq1.a.Discover);
            aVar3.xd(mMFragment, 4, 16, false);
            aVar3.Cd(mMFragment, 4, new MainTabUI$$b());
        } else if (i16 == 3) {
            bundle.putInt(MoreTabUI.class.getName(), 3);
            mMFragment = (MMFragment) Fragment.instantiate(this.f185348a, MoreTabUI.class.getName(), bundle);
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(mMFragment, qq1.c.MoreTabUI)).sd(mMFragment, qq1.a.More);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUI", "createFragment index:%d", Integer.valueOf(i16));
        if (mMFragment != null) {
            mMFragment.setParent(this.f185348a);
        }
        map.put(Integer.valueOf(i16), mMFragment);
        return mMFragment;
    }

    public int i() {
        yd ydVar = this.f185349b;
        v1 v1Var = ydVar.f199280g;
        if (v1Var == null || v1Var.getMainTabUnread() <= 0) {
            return 0;
        }
        return ydVar.f199280g.getMainTabUnread();
    }

    public boolean j() {
        ConversationListView conversationListView;
        MainUI mainUI = (MainUI) this.f185362o.get(0);
        if (mainUI == null || (conversationListView = mainUI.f194433o) == null) {
            return false;
        }
        return conversationListView.p();
    }

    public void k(int i16, int i17) throws Resources.NotFoundException {
        wd wdVar = this.f185354g;
        if (wdVar != null) {
            HomeUI.AnonymousClass1 anonymousClass1 = (HomeUI.AnonymousClass1) wdVar;
            if (i16 != 1) {
                anonymousClass1.getClass();
                return;
            }
            HomeUI homeUI = HomeUI.this;
            if (i17 == 0) {
                homeUI.u(homeUI.f185168q.getResources().getColor(R.color.a9e));
            } else if (homeUI.f185171t.f185352e == 0) {
                homeUI.u(homeUI.f185168q.getResources().getColor(R.color.a9e));
            }
        }
    }

    public void l(int i16) throws Resources.NotFoundException {
        wd wdVar = this.f185354g;
        if (wdVar != null) {
            HomeUI homeUI = HomeUI.this;
            if (i16 == 0) {
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                int iHashCode = homeUI.hashCode();
                qq1.c cVar = qq1.c.MainUI;
                ((kq1.a) vVar).Db("MainUI_LeftScreen", iHashCode, 1006, 0);
                lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
                MainTabUI mainTabUI = homeUI.f185171t;
                ((kq1.a) vVar2).Md(mainTabUI.h(mainTabUI.f185352e), true);
                homeUI.f185172u = true;
                homeUI.u(homeUI.f185168q.getResources().getColor(R.color.a9e));
            } else {
                lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
                MainTabUI mainTabUI2 = homeUI.f185171t;
                ((kq1.a) vVar3).Md(mainTabUI2.h(mainTabUI2.f185352e), false);
                lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
                int iHashCode2 = homeUI.hashCode();
                qq1.c cVar2 = qq1.c.MainUI;
                ((kq1.a) vVar4).Hb("MainUI_LeftScreen", iHashCode2, 1006, 0);
                homeUI.f185172u = false;
                if (homeUI.f185171t.f185352e == 3) {
                    homeUI.u(homeUI.f185168q.getResources().getColor(R.color.a9e));
                } else {
                    homeUI.u(homeUI.f185168q.getResources().getColor(R.color.a07));
                }
            }
            MultiTaskTabChangedEvent multiTaskTabChangedEvent = new MultiTaskTabChangedEvent();
            multiTaskTabChangedEvent.f51852g.f212608a = i16;
            multiTaskTabChangedEvent.e();
        }
    }

    public final void m(boolean z16) {
        this.mViewPager.setCanSlide(z16);
    }

    public void n() {
        yd ydVar = this.f185349b;
        ydVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).q(new ee(ydVar), "setConversationTagUnread");
    }

    public void o(String str) {
        if (str == null || str.equals("")) {
            return;
        }
        a(((Integer) f185347p.get(str)).intValue());
    }
}
