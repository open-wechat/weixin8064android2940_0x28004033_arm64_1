package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChattingUIExitBeginForPayEvent;
import com.tencent.mm.autogen.events.ChattingUIExitForFinderEvent;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.events.PatTipNeedDismissEvent;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.repairer.config.chatting.RepairerConfigChatListLoadCountRptEnable;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMsgListTopPreLoadCount;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import com.tencent.mm.ui.chatting.component.pi;
import com.tencent.mm.ui.chatting.component.qf;
import com.tencent.mm.ui.chatting.component.qi;
import com.tencent.mm.ui.chatting.component.tg;
import com.tencent.mm.ui.chatting.component.ud;
import com.tencent.mm.ui.chatting.component.wi;
import com.tencent.mm.ui.chatting.mvvm.MvvmChatList;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import com.tencent.mm.ui.report.KV17560Reporter;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class ChattingUIFragment extends BaseChattingUIFragment {
    public static String L;
    public MMChattingListView A;
    public boolean B;
    public boolean C;
    public long D;
    public hz4.z E;
    public final androidx.recyclerview.widget.t2 F;
    public final View.OnLayoutChangeListener G;
    public nz.v H;
    public final rx1.e I;

    /* renamed from: J */
    public final IListener f186638J;
    public final IListener K;

    /* renamed from: s */
    public hx4.w f186639s;

    /* renamed from: t */
    public com.tencent.mm.pluginsdk.ui.tools.m3 f186640t;

    /* renamed from: u */
    public com.tencent.mm.ui.widget.dialog.r3 f186641u;

    /* renamed from: v */
    public View f186642v;

    /* renamed from: w */
    public int f186643w;

    /* renamed from: x */
    public com.tencent.mm.sdk.platformtools.i7 f186644x;

    /* renamed from: y */
    public Runnable f186645y;

    /* renamed from: z */
    public View f186646z;

    /* renamed from: com.tencent.mm.ui.chatting.ChattingUIFragment$19 */
    /* loaded from: classes4.dex */
    public class AnonymousClass19 extends IListener<MusicPlayerEvent> {
        public AnonymousClass19(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((MusicPlayerEvent) iEvent).f51857g.f213155a != 4) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "musicPlayerListener error", null);
            String str = ChattingUIFragment.L;
            ChattingUIFragment.this.getClass();
            x74.l lVar = x74.l.f421331a;
            return false;
        }
    }

    /* renamed from: com.tencent.mm.ui.chatting.ChattingUIFragment$20 */
    /* loaded from: classes4.dex */
    public class AnonymousClass20 extends IListener<MusicCheckErrorEvent> {
        public AnonymousClass20(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1443570203;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "musicCheckErrorListener check error", null);
            if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIFragment", "musicCheckErrorListener, must has error.", null);
                return false;
            }
            String str = ChattingUIFragment.L;
            ChattingUIFragment.this.getClass();
            x74.l lVar = x74.l.f421331a;
            return false;
        }
    }

    public ChattingUIFragment() {
        this.f186641u = null;
        this.f186644x = null;
        this.f186646z = null;
        this.B = true;
        this.C = true;
        this.D = -1L;
        this.F = new e8(this);
        this.G = new f8(this);
        this.I = new h8(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f186638J = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.ChattingUIFragment.19
            public AnonymousClass19(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((MusicPlayerEvent) iEvent).f51857g.f213155a != 4) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "musicPlayerListener error", null);
                String str = ChattingUIFragment.L;
                ChattingUIFragment.this.getClass();
                x74.l lVar = x74.l.f421331a;
                return false;
            }
        };
        this.K = new IListener<MusicCheckErrorEvent>(b0Var2) { // from class: com.tencent.mm.ui.chatting.ChattingUIFragment.20
            public AnonymousClass20(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "musicCheckErrorListener check error", null);
                if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIFragment", "musicCheckErrorListener, must has error.", null);
                    return false;
                }
                String str = ChattingUIFragment.L;
                ChattingUIFragment.this.getClass();
                x74.l lVar = x74.l.f421331a;
                return false;
            }
        };
    }

    public static int B0(ChattingUIFragment chattingUIFragment) {
        chattingUIFragment.getClass();
        try {
            chattingUIFragment.f186643w = Integer.parseInt(qy1.d.g().f(new RepairerConfigMsgListTopPreLoadCount()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUIFragment", e16, "", new Object[0]);
            chattingUIFragment.f186643w = 0;
        }
        return chattingUIFragment.f186643w;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public boolean A0() {
        if (!isScreenEnable()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUIFragment", "Actionbar customView onclick screen not enable", null);
            return true;
        }
        hideVKB();
        if (l0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "Still entering, ignore this go back", null);
            return true;
        }
        if (n0() && SystemClock.elapsedRealtime() - this.D <= 500) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "Already exiting, ignore this go back", null);
            return true;
        }
        this.D = SystemClock.elapsedRealtime();
        if (getActivity() != null) {
            View viewFindViewById = getActivity().findViewById(R.id.huh);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingUIFragment", "triggerGoBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/ChattingUIFragment", "triggerGoBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.post(new p8(this));
            } else {
                G0();
            }
        }
        return true;
    }

    public void D0() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        try {
            Activity context = getContext();
            if (context == null || context.isFinishing() || context.isDestroyed() || (r3Var = this.f186641u) == null) {
                return;
            }
            if (r3Var != null && r3Var.isShowing()) {
                this.f186641u.dismiss();
                this.f186641u = null;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIFragment", "dismissDialog error", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public void F0(Bundle bundle) {
        MMChattingListView mMChattingListView = this.A;
        mMChattingListView.getClass();
        StringBuilder sb6 = new StringBuilder("[forceTopLoadData] sourceArgs:");
        sb6.append(bundle == null ? "" : bundle.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMChattingListView", sb6.toString(), null);
        mMChattingListView.f190301r1 = bundle;
        mMChattingListView.c(true);
    }

    public void G0() {
        hx4.x1 x1Var = (hx4.x1) this.f186525f.f315255c.a(hx4.x1.class);
        z7 z7Var = new z7(this);
        wi wiVar = (wi) x1Var;
        wiVar.getClass();
        if (xv0.d.a() != null) {
            xv0.a aVarA = xv0.d.a();
            String strH1 = wiVar.f186947d.s().h1();
            if (((x03.x0) aVarA).b(strH1).contains(wiVar.f186947d.r())) {
                tw4.e1.G(wiVar.f186947d.f315264l.getContext(), wiVar.f186947d.q().getString(R.string.k1j), wiVar.f186947d.q().getString(R.string.yv), true, new pi(wiVar, z7Var), new qi(wiVar));
                return;
            }
        }
        TalkRoomPopupNav talkRoomPopupNav = wiVar.f188312f;
        if (talkRoomPopupNav != null && talkRoomPopupNav.f186094g.getVisibility() == 0) {
            talkRoomPopupNav.e(false);
            talkRoomPopupNav.f186094g.setVisibility(8);
        }
        z7Var.run();
    }

    public void H0() throws Resources.NotFoundException {
        if (getBooleanExtra("MainUI_FromFinderNotification", false).booleanValue()) {
            pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
            if (b8Var != null && (thisActivity() instanceof LauncherUI)) {
                ((com.tencent.mm.plugin.finder.service.l3) b8Var).fa(thisActivity(), 2);
            }
            if (getArguments() != null) {
                getArguments().remove("MainUI_FromFinderNotification");
            }
        }
        nx4.c cVar = this.f186525f;
        hx4.x xVar = (hx4.x) cVar.f315255c.a(hx4.x.class);
        hx4.l1 l1Var = (hx4.l1) cVar.f315255c.a(hx4.l1.class);
        com.tencent.mm.ui.chatting.component.e5 e5Var = (com.tencent.mm.ui.chatting.component.e5) xVar;
        if (e5Var.f187307g) {
            tg tgVar = (tg) l1Var;
            if (tgVar.f188154t) {
                tgVar.k0();
                e5Var.l0();
            } else {
                e5Var.j0();
            }
        }
        hx4.g gVar = (hx4.g) cVar.f315255c.a(hx4.g.class);
        if (com.tencent.mm.storage.d3.w4(cVar.v())) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            oq4.l.j(getContext(), "tmessage", ".ui.TConversationUI", intent, null);
        } else {
            if (getIntExtra("chat_from_scene", 0) == 4) {
                finish();
                return;
            }
            if ((getIntExtra("chat_from_scene", 0) == 1 || getIntExtra("chat_from_scene", 0) == 3) && cVar.s() != null && cVar.s().o2()) {
                com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) gVar;
                if (aVar.p0() != null && aVar.p0().O0() && aVar.p0().K0(false) != null && aVar.p0().K0(false).d() != null && !com.tencent.mm.sdk.platformtools.x8.K0(aVar.p0().G0())) {
                    finish();
                    return;
                }
            }
            if (((com.tencent.mm.ui.chatting.component.jd) ((hx4.t0) cVar.f315255c.a(hx4.t0.class))).f187607e) {
                finish();
            } else if (!getBooleanExtra("finish_direct", false).booleanValue()) {
                if (!this.isCurrentActivity) {
                    finish();
                    return;
                }
                Intent intent2 = new Intent(getContext(), (Class<?>) LauncherUI.class);
                intent2.addFlags(67108864);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingUIFragment", "goBackImpl", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "goBackImpl", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196248d);
                finish();
                return;
            }
        }
        finish();
    }

    public void I0() {
        com.tencent.mm.storage.d3 d3VarS;
        nz.t tVar = (nz.t) bv4.n0.c(nz.t.class);
        rx1.e eVar = this.I;
        nz.u uVar = nz.u.f315526e;
        ((mz.q) tVar).getClass();
        this.H = new rx1.d(eVar, "ChattingUIFragment", uVar);
        MMChattingListView mMChattingListView = (MMChattingListView) findViewById(R.id.bm6);
        this.A = mMChattingListView;
        mMChattingListView.setIsReturnSuperDispatchWhenCancel(true);
        this.f186642v = findViewById(R.id.bp3);
        com.tencent.mm.pluginsdk.ui.tools.m3 listView = this.A.getListView();
        this.f186640t = listView;
        listView.setVisibility(0);
        nx4.c cVar = this.f186525f;
        com.tencent.mm.ui.chatting.component.tb tbVar = (com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) cVar.f315255c.a(hx4.r0.class));
        Bundle bundle = null;
        if (tbVar.f186947d.m() > 0) {
            tbVar.f188106e = (LinearLayout) tbVar.f186947d.o().p(R.id.i3f);
        } else {
            LinearLayout linearLayout = (LinearLayout) tbVar.f186947d.g().getLayoutInflater().inflate(R.layout.xs, (ViewGroup) null);
            tbVar.f188106e = linearLayout;
            ((BaseChattingUIFragment) tbVar.f186947d.f315265m).j0().addHeaderView(linearLayout);
        }
        if (((qf) ((hx4.g1) tbVar.f186947d.f315255c.a(hx4.g1.class))).f188012e) {
            ((com.tencent.mm.ui.chatting.component.a1) ((hx4.m) tbVar.f186947d.f315255c.a(hx4.m.class))).k0();
        }
        tbVar.q0();
        if (this.A.getBaseAdapter() == null) {
            com.tencent.mm.ui.chatting.adapter.k kVar = new com.tencent.mm.ui.chatting.adapter.k(cVar, this.f186640t, new MvvmChatList(new b8(this), ny4.a.f315498f, cVar, this));
            this.f186639s = kVar;
            this.A.setAdapter(kVar);
        }
        MMChattingListView mMChattingListView2 = this.A;
        mMChattingListView2.c(false);
        mMChattingListView2.c(false);
        v0();
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        if (((com.tencent.mm.ui.chatting.component.o2) ((hx4.p) iVar.a(hx4.p.class))).p0()) {
            bundle = new Bundle();
            bundle.putBoolean("key_is_need_fold_msg", true);
        }
        this.E.a(hy4.m.ACTION_ENTER, true, bundle);
        this.f186640t.setOverScrollMode(2);
        ((hx4.l1) iVar.a(hx4.l1.class)).getClass();
        this.f186640t.setOnTouchListener(new c8(this));
        Object bounceView = getBounceView();
        if (bounceView != null) {
            ((NestedBounceView) bounceView).f((p55.i) iVar.a(hx4.h0.class));
        }
        this.f186640t.f(this.F);
        this.f186640t.addOnLayoutChangeListener(new d8(this));
        this.A.addOnLayoutChangeListener(this.G);
        if (this.f186529m) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(2) && (d3VarS = cVar.s()) != null && d3VarS.o2()) {
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).v(0);
            }
        }
        registerForContextMenu(this.f186640t.d());
        this.A.setIsIgnoreActionUpForceTopLoad(true);
        if ((this.E instanceof hz4.m) && qy1.d.g().c(new RepairerConfigChatListLoadCountRptEnable()) == 1) {
            this.A.f190299p1 = true;
        }
    }

    public void K0(boolean z16, boolean z17, boolean z18) {
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.c4.b(true);
        }
        if (!z17) {
            L0(z16, z18);
            return;
        }
        nx4.c cVar = this.f186525f;
        (cVar.f315258f ? cVar.f315254b : nx4.c.A).removeCallbacks(this.f186645y);
        xd5.a aVar = cVar.f315258f ? cVar.f315254b : nx4.c.A;
        i8 i8Var = new i8(this, z16, z18);
        this.f186645y = i8Var;
        aVar.post(i8Var);
    }

    public final void L0(boolean z16, boolean z17) {
        int height;
        int lastVisiblePosition = this.f186640t.getLastVisiblePosition();
        int firstVisiblePosition = this.f186640t.getFirstVisiblePosition();
        int count = this.f186640t.getCount();
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            Object[] objArr = new Object[7];
            objArr[0] = Boolean.valueOf(this.B);
            objArr[1] = Integer.valueOf(lastVisiblePosition);
            objArr[2] = Integer.valueOf(firstVisiblePosition);
            objArr[3] = Integer.valueOf(count);
            objArr[4] = Boolean.valueOf(z16);
            objArr[5] = Boolean.valueOf(Looper.getMainLooper() == Looper.myLooper());
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[6] = new com.tencent.mm.sdk.platformtools.c4();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "[scrollToLastImpl] isFirstScroll:%s [%s:%s] count:%s force:%s isMain:%s stack:%s", objArr);
        }
        this.B = false;
        if (!z16 || lastVisiblePosition != firstVisiblePosition || lastVisiblePosition < count - 1 || this.f186640t.getChildCount() <= 0) {
            height = 0;
        } else {
            com.tencent.mm.pluginsdk.ui.tools.m3 m3Var = this.f186640t;
            height = m3Var.getChildAt(m3Var.getChildCount() - 1).getHeight();
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            this.f186640t.post(new j8(this, z16, count, height, z17));
        } else if (z16 && this.A.x5()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "scrollToLastImpl: isAtBottom", null);
        } else {
            com.tencent.mm.pluginsdk.ui.tools.a7.b(this.f186640t, count - 1, -height, z17, false);
        }
    }

    public void M0(boolean z16) {
        this.A.setBottomViewVisible(z16);
    }

    public void N0(boolean z16) {
        this.A.setIsBottomShowAll(z16);
    }

    public void O0(boolean z16) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            P0(z16);
        } else {
            this.f186525f.p().post(new k8(this, z16));
        }
    }

    public final void P0(boolean z16) {
        if (z16) {
            View view = this.f186642v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingUIFragment", "showChattingLoadingInner", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingUIFragment", "showChattingLoadingInner", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f186642v;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingUIFragment", "showChattingLoadingInner", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/ChattingUIFragment", "showChattingLoadingInner", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void W(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(context);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doAttach", "(Landroid/content/Context;)V", this, array);
        super.W(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "[doAttach]:%s#0x%x hc:%d", thisActivity().getClass().getSimpleName(), Integer.valueOf(thisActivity().hashCode()), Integer.valueOf(hashCode()));
        com.tencent.mm.ui.y9 y9Var = this.mController;
        if (y9Var != null) {
            y9Var.f199232e0 = 3;
            y9Var.f199236g0 = true;
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doAttach", "(Landroid/content/Context;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db  */
    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.ChattingUIFragment.X():void");
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void Y() {
        super.Y();
        String username = getStringExtra("Chat_User");
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(username, true);
        if (d3VarN == null || !d3VarN.p2()) {
            return;
        }
        long j16 = bu0.a1.f17782j;
        int i16 = bu0.a1.f17783k;
        int i17 = bu0.a1.f17784l;
        bu0.j jVar = bu0.j.f17871a;
        kotlin.jvm.internal.o.g(username, "username");
        bu0.j.f17871a.a(4, username, null, null, null, j16, i16, null, i17, (512 & 512) != 0 ? 0 : null);
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void Z() {
        super.Z();
        this.f186525f.v();
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void b0() {
        tw4.d5 d5Var;
        ie0.a.a("com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doPause", "()V", this);
        super.b0();
        if ((thisActivity() instanceof LauncherUI) || (thisActivity() instanceof ChattingUI)) {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(thisActivity(), this.f186644x);
        }
        this.f186644x = null;
        if (g5.b()) {
            try {
                f5 f5Var = g5.f188566b;
                if (f5Var != null && (d5Var = f5Var.f188523d) != null) {
                    d5Var.dismiss();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAvatarOnHoverHelper", "exception in dismiss, %s", e16.getMessage());
            }
        }
        nx4.c cVar = this.f186525f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "on chatting ui pause  rawuser:%s", cVar.v());
        cVar.v();
        this.f186638J.dead();
        this.K.dead();
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) this.f186639s;
        kVar.f186779l1 = false;
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(kVar.F1);
        ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).ma(kVar.C1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingDataAdapterV3", "adapter pause", null);
        kVar.E1.d();
        IListener iListener = kVar.G1;
        if (iListener != null) {
            iListener.dead();
        }
        kVar.v0();
        hideVKB();
        hx4.w wVar = this.f186639s;
        if (wVar != null) {
            pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
            ViewGroup viewGroupD = this.f186640t.d();
            ux1.m mVar = ux1.m.f376750d;
            ((dz0.a8) i9Var).Ba(viewGroupD, wVar, 3, -1, -1, 2L, "temp_6", 3, false);
        }
        synchronized (nt0.f2.f314214a) {
            nt0.f2.f314215b = "";
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doPause", "()V");
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void c0() throws Resources.NotFoundException {
        ie0.a.a("com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doResume", "()V", this);
        super.c0();
        if (getWindow() != null) {
            getWindow().setBackgroundDrawableResource(R.color.a3a);
        }
        nx4.c cVar = this.f186525f;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "onResume fragment not foreground, return,  chatting contentview is show %b, viewShow %b listviewShow:%b", Boolean.valueOf(getContentView() != null && getContentView().isShown()), Boolean.valueOf(getView() != null && getView().isShown()), Boolean.valueOf(this.f186640t.getVisibility() == 0));
            ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doResume", "()V");
            return;
        }
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUIFragment", "account not ready, mabey not call onDestroy!!!", null);
            finish();
            ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doResume", "()V");
            return;
        }
        this.f186638J.alive();
        this.K.alive();
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) this.f186639s;
        kVar.f186779l1 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingDataAdapterV3", "adapter resume", null);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s0(kVar.F1, Looper.getMainLooper());
        ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).aa(kVar.C1);
        kVar.E1.c(300000L, 300000L);
        if (kVar.X != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("SCENE", 3);
            hz4.z zVar = kVar.X;
            if (zVar != null) {
                zVar.a(hy4.m.ACTION_UPDATE, false, bundle);
            }
        }
        IListener iListener = kVar.G1;
        if (iListener != null) {
            iListener.alive();
        }
        kVar.w0();
        hx4.w wVar = this.f186639s;
        if (wVar != null) {
            pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
            ViewGroup viewGroupD = this.f186640t.d();
            ux1.m mVar = ux1.m.f376750d;
            ((dz0.a8) i9Var).Ba(viewGroupD, wVar, 2, -1, -1, 2L, "temp_6", 2, false);
            KV17560Reporter kV17560ReporterC = KV17560Reporter.c(getContext());
            kV17560ReporterC.f196441d = L;
            kV17560ReporterC.f196444g = cVar.f315269q;
            kV17560ReporterC.f196443f = bw.f0.a(cVar.k());
        }
        nt0.f2 f2Var = nt0.f2.f314214a;
        String strV = cVar.v();
        synchronized (f2Var) {
            nt0.f2.f314215b = strV;
        }
        if (this.A.getListView() instanceof RecyclerView) {
            this.F.onScrolled((RecyclerView) this.A.getListView(), 0, 0);
        }
        this.f186644x = new m8(this);
        if ((thisActivity() instanceof LauncherUI) || (thisActivity() instanceof ChattingUI)) {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(thisActivity(), this.f186644x);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "doResume", "()V");
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void d0(boolean z16, int i16) {
        this.A.e(z16, i16);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View view) {
        super.dealContentView(view);
        com.tencent.mm.ui.chatting.component.tb tbVar = (com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) this.f186525f.f315255c.a(hx4.r0.class));
        if (tbVar.f186947d.f315264l.isSupportNavigationSwipeBack()) {
            if (tbVar.f188112n == null) {
                tbVar.f188112n = (ActionBarContainer) ((ViewStub) view.findViewById(R.id.bkr)).inflate();
            }
            tbVar.f188113o.f196435z0.f224411i = (ViewGroup) view;
        }
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public hx4.w e0() {
        return this.f186639s;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public com.tencent.mm.ui.rb f0() {
        nx4.c cVar = this.f186525f;
        if (cVar.f315255c.a(hx4.r0.class) == null) {
            return null;
        }
        return ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) cVar.f315255c.a(hx4.r0.class))).f188113o;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void finish() throws Resources.NotFoundException {
        ChatFooter chatFooter;
        nx4.c cVar = this.f186525f;
        cVar.f315257e.X();
        hx4.k0 k0Var = (hx4.k0) cVar.f315255c.a(hx4.k0.class);
        if (k0Var != null && (chatFooter = ((com.tencent.mm.ui.chatting.component.n8) k0Var).f187816e) != null) {
            chatFooter.f0(true);
        }
        int i16 = !hideVKB() ? 0 : 100;
        a8 a8Var = new a8(this);
        if (i16 == 0) {
            a8Var.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.i(a8Var, i16);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getCustomBounceId() {
        return R.id.bm6;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment, com.tencent.mm.ui.chatting.ka
    public int getFirstVisiblePosition() {
        return this.f186640t.getFirstVisiblePosition();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public View getLayoutView() {
        if (this.f186646z == null) {
            this.f186646z = com.tencent.mm.ui.kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(getContext()), R.layout.ss, null, false);
        }
        return this.f186646z;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean getUserVisibleHint() {
        return this.f186525f.f315261i;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public hz4.z h0() {
        return this.E;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.chatting.ka
    public boolean hideVKB() {
        ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) this.f186525f.f315255c.a(hx4.k0.class))).f187816e;
        return chatFooter != null ? chatFooter.h0() : super.hideVKB();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean isSupportCustomActionBar() {
        return isSupportNavigationSwipeBack();
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public com.tencent.mm.pluginsdk.ui.tools.m3 j0() {
        return this.f186640t;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public boolean k0() {
        MMChattingListView mMChattingListView;
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_chatting_ui_anim_wait_until_layout, 1) == 1) || (mMChattingListView = this.A) == null) {
            return true;
        }
        return mMChattingListView.f190306w1;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        if (i16 != 30763 && i16 != 30762) {
            if (i16 == 3000 && i17 == 1) {
                finish();
                return;
            }
            return;
        }
        if ((i16 == 30762 || i16 == 30763) && intent != null && (bundleExtra = intent.getBundleExtra("result_data")) != null && bundleExtra.getString("go_next", "").equals("gdpr_auth_location")) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
            if (i16 == 30763) {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                pp4.u.l(getActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 67);
            } else {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                pp4.u.l(getActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 68);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onCancelDrag() {
        if (!isSupportNavigationSwipeBack() || this.f186639s == null) {
            return;
        }
        this.C = true;
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        ChatFooter chatFooter;
        super.onConfigurationChanged(configuration);
        if ((eo.e0.e() || qt4.e.a() || eo.e0.f()) && (chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) this.f186525f.f315255c.a(hx4.k0.class))).f187816e) != null) {
            boolean zContains = configuration.toString().contains("mWindowingMode=100");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "onConfigurationChanged: OPPO isInMultiWindowMode:%s ", Boolean.valueOf(zContains));
            chatFooter.setIsMultiWindow(zContains);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.f186525f.f315261i) {
            super.onCreateOptionsMenu(menu, menuInflater);
        }
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment, com.tencent.mm.ui.MMFragment
    public void onDragBegin() {
        super.onDragBegin();
        if (!isSupportNavigationSwipeBack() || this.f186639s == null) {
            return;
        }
        this.C = false;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onKeyboardStateChanged() {
        if (keyboardState() == 1) {
            this.f186640t.post(new o8(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onMultiWindowModeChanged(boolean z16) throws Resources.NotFoundException {
        super.onMultiWindowModeChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "onMultiWindowModeChanged: %s", Boolean.valueOf(z16));
        ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) this.f186525f.f315255c.a(hx4.k0.class))).f187816e;
        if (chatFooter != null) {
            chatFooter.setIsMultiWindow(z16);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onSwipeBack() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUIFragment", "onSwipeBack", null);
        H0();
        if (x03.j0.sa().b()) {
            ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
            exitTrackRoomEvent.f51535g.f214558a = ((x03.v0) xv0.d.b()).f419290u;
            exitTrackRoomEvent.e();
        }
        if (isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setEnableGesture(false);
        }
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void q0() {
        ie0.a.a("com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "onEnterBegin", "()V", this);
        super.q0();
        y0();
        String stringExtra = getStringExtra("Chat_User");
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(stringExtra, true);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(this);
        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(getStringExtra("Chat_User"), true);
        nx4.c cVar = this.f186525f;
        int iU6 = ChattingUI.U6(d3VarN2, cVar);
        if (iU6 == 6) {
            kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_Single);
            aVar.sd(this, qq1.a.SingleChat);
            aVar.Rd(this, "ChattingUI_Single");
        } else if (iU6 == 7) {
            kq1.a aVar2 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_Group);
            aVar2.sd(this, qq1.a.GroupChat);
            aVar2.Rd(this, "ChattingUI_Group");
        } else if (iU6 == 9) {
            kq1.a aVar3 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_EnterpriseSingle);
            aVar3.sd(this, qq1.a.EnterpriseSingle);
            aVar3.Rd(this, "ChattingUI_EnterpriseSingle");
        } else if (iU6 == 10) {
            kq1.a aVar4 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_EnterpriseGroup);
            aVar4.sd(this, qq1.a.EnterpriseGroup);
            aVar4.Rd(this, "ChattingUI_EnterpriseGroup");
        } else if (iU6 == 4 || iU6 == 5) {
            if (com.tencent.mm.storage.d3.t4(cVar.v())) {
                kq1.a aVar5 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_WeRun);
                aVar5.sd(this, qq1.a.WeRun);
                aVar5.Rd(this, "ChattingUI_Service");
            } else {
                kq1.a aVar6 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_Service);
                aVar6.sd(this, qq1.a.ServiceChat);
                aVar6.Rd(this, "ChattingUI_Service");
            }
        } else if (iU6 == 0) {
            kq1.a aVar7 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_NotifyMessages);
            aVar7.sd(this, qq1.a.ServiceNotification);
            aVar7.Rd(this, "ChattingUI_NotifyMessages");
        }
        HashMap map = new HashMap();
        map.put("wx_username", stringExtra);
        hx4.w0 w0Var = (hx4.w0) cVar.f315255c.a(hx4.w0.class);
        if (w0Var != null) {
            map.put("unread_count", Integer.valueOf(((ud) w0Var).f188200f));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(this, map);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new tq1.a() { // from class: com.tencent.mm.ui.chatting.ChattingUIFragment$$a
            @Override // tq1.a
            public final Map b(String str) {
                String str2 = ChattingUIFragment.L;
                ChattingUIFragment chattingUIFragment = this.f186647a;
                chattingUIFragment.getClass();
                ArrayMap arrayMap = new ArrayMap();
                com.tencent.mm.storage.d3 d3VarN3 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(chattingUIFragment.getStringExtra("Chat_User"), true);
                nx4.c cVar2 = chattingUIFragment.f186525f;
                int iU62 = ChattingUI.U6(d3VarN3, cVar2);
                arrayMap.put("page_type", Integer.valueOf(iU62));
                arrayMap.put("is_mute", Integer.valueOf(ChattingUI.V6(iU62, cVar2)));
                if (d3VarN3 != null) {
                    arrayMap.put("is_in_msg_box", Integer.valueOf(d3VarN3.y2() ? 1 : 0));
                    arrayMap.put("is_top", Integer.valueOf(d3VarN3.z2() ? 1 : 0));
                }
                return arrayMap;
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iR0 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).r0();
        if (d3VarN != null && d3VarN.p2()) {
            String username = d3VarN.h1();
            bu0.a1.f17782j = jCurrentTimeMillis;
            bu0.a1.f17783k = iR0;
            if (xi1.q.a() != null) {
                bu0.a1.f17784l = xi1.q.a().n(username, 9);
            }
            long j16 = bu0.a1.f17782j;
            int i16 = bu0.a1.f17783k;
            int i17 = bu0.a1.f17784l;
            bu0.j jVar = bu0.j.f17871a;
            kotlin.jvm.internal.o.g(username, "username");
            bu0.j.f17871a.a(3, username, null, null, null, j16, i16, null, i17, (512 & 512) != 0 ? 0 : null);
        }
        if (d3VarN != null && (d3VarN.p2() || com.tencent.mm.storage.d3.v4(stringExtra))) {
            kq1.a aVar8 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar8.je(this, new n8(this, jCurrentTimeMillis, iR0, d3VarN));
            aVar8.xd(this, 16, 12, false);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "onEnterBegin", "()V");
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void s0() {
        ie0.a.a("com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "onExitBegin", "()V", this);
        super.s0();
        ((com.tencent.mm.ui.chatting.adapter.k) this.f186639s).M = -1L;
        this.E.onCancel();
        y0();
        ChattingUIExitForFinderEvent chattingUIExitForFinderEvent = new ChattingUIExitForFinderEvent();
        chattingUIExitForFinderEvent.f51389g.f212981a = L;
        chattingUIExitForFinderEvent.e();
        new ChattingUIExitBeginForPayEvent().e();
        PatTipNeedDismissEvent patTipNeedDismissEvent = new PatTipNeedDismissEvent();
        patTipNeedDismissEvent.f51954g.f212434a = true;
        patTipNeedDismissEvent.e();
        com.tencent.mm.ui.report.g0.f196500b.clear();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "onExitBegin", "()V");
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) this.f186525f.f315255c.a(hx4.r0.class))).u0(onMenuItemClickListener);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void setMMSubTitle(int i16) {
        setMMSubTitle(getMMString(i16));
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void setMMTitle(int i16) {
        setMMTitle(getMMString(i16));
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void t0() {
        ie0.a.a("com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "onExitEnd", "()V", this);
        super.t0();
        D0();
        com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class));
        v4Var.getClass();
        ah0.v.V(new com.tencent.mm.feature.finder.live.b2(v4Var, 2));
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment", "com/tencent/mm/ui/chatting/ChattingUIFragment", "onExitEnd", "()V");
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void u0(Context context) {
        if (this.f186646z == null) {
            this.f186646z = com.tencent.mm.ui.kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(context), R.layout.ss, null, false);
        }
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void v0() {
        hz4.e nVar;
        if (this.A == null || this.f186639s == null) {
            return;
        }
        List list = ((com.tencent.mm.ui.chatting.adapter.k) this.f186639s).K;
        nx4.c cVar = this.f186525f;
        hy4.i iVar = new hy4.i(cVar, list);
        hy4.k kVar = new hy4.k(cVar, this.A);
        hy4.u uVar = new hy4.u(kVar, iVar, cVar);
        if (((com.tencent.mm.ui.chatting.component.o2) ((hx4.p) cVar.f315255c.a(hx4.p.class))).f187876m) {
            nVar = new hz4.u(cVar, uVar);
            kVar.f265734c = nVar;
        } else {
            com.tencent.mm.ui.chatting.manager.i iVar2 = cVar.f315255c;
            if (((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar2.a(hx4.g.class))).f187075r) {
                nVar = new hz4.f(cVar, uVar);
                kVar.f265734c = nVar;
            } else {
                hx4.l0 l0Var = (hx4.l0) iVar2.a(hx4.l0.class);
                cVar.v();
                l0Var.getClass();
                if (((tg) ((hx4.l1) iVar2.a(hx4.l1.class))).f188144g || ((tg) ((hx4.l1) iVar2.a(hx4.l1.class))).f188145h || ((tg) ((hx4.l1) iVar2.a(hx4.l1.class))).f188143f || ((((tg) ((hx4.l1) iVar2.a(hx4.l1.class))).f188146i && !((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) iVar2.a(hx4.a0.class))).o0()) || ((qf) ((hx4.g1) iVar2.a(hx4.g1.class))).j0())) {
                    nVar = new hz4.n(cVar, uVar);
                    kVar.f265734c = nVar;
                } else if (((hx4.r) iVar2.a(hx4.r.class)).t() || ((hx4.b0) iVar2.a(hx4.b0.class)).E() || ((hx4.v) iVar2.a(hx4.v.class)).s() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar2.a(hx4.g.class))).w0()) {
                    nVar = new hz4.i(cVar, uVar);
                    kVar.f265734c = nVar;
                } else if (((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) iVar2.a(hx4.a0.class))).o0()) {
                    nVar = new hz4.r(cVar, uVar);
                    kVar.f265734c = nVar;
                } else if (cVar.C()) {
                    nVar = new hz4.j(cVar, uVar);
                    kVar.f265734c = nVar;
                } else if (((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) iVar2.a(hx4.a0.class))).p0()) {
                    nVar = new hz4.q(cVar, uVar);
                    kVar.f265734c = nVar;
                } else if (((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) iVar2.a(hx4.d0.class))).o0()) {
                    nVar = new hz4.x(cVar, uVar);
                    kVar.f265734c = nVar;
                } else if (((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) iVar2.a(hx4.h.class))).j0()) {
                    nVar = new hz4.h(cVar, uVar);
                    kVar.f265734c = nVar;
                } else {
                    nVar = new qy4.d(cVar, uVar);
                    kVar.f265734c = nVar;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLoader.ChattingDataPresenterFactory", "[ChattingDataPresenterFactory] executor:%s", nVar.toString());
        this.E = nVar;
        ((com.tencent.mm.ui.chatting.adapter.k) this.f186639s).X = nVar;
        this.A.setLoadExecutor(nVar);
    }

    @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
    public void y0() {
        if (((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) this.f186525f.f315255c.a(hx4.r0.class))).f188117s) {
            return;
        }
        String strV = this.f186525f.v();
        com.tencent.mm.storage.d3 d3VarS = this.f186525f.s();
        ((rd5.t0) rd5.t0.f344539d).h(new g8(this, strV, d3VarS), "MicroMsg.ChattingUIFragment");
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void setMMSubTitle(String str) {
        ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) this.f186525f.f315255c.a(hx4.r0.class))).v0(str);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void setMMTitle(String str) {
        ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) this.f186525f.f315255c.a(hx4.r0.class))).y0(str);
    }

    public ChattingUIFragment(boolean z16) {
        super(z16);
        this.f186641u = null;
        this.f186644x = null;
        this.f186646z = null;
        this.B = true;
        this.C = true;
        this.D = -1L;
        this.F = new e8(this);
        this.G = new f8(this);
        this.I = new h8(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f186638J = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.ChattingUIFragment.19
            public AnonymousClass19(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((MusicPlayerEvent) iEvent).f51857g.f213155a != 4) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "musicPlayerListener error", null);
                String str = ChattingUIFragment.L;
                ChattingUIFragment.this.getClass();
                x74.l lVar = x74.l.f421331a;
                return false;
            }
        };
        this.K = new IListener<MusicCheckErrorEvent>(b0Var2) { // from class: com.tencent.mm.ui.chatting.ChattingUIFragment.20
            public AnonymousClass20(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "musicCheckErrorListener check error", null);
                if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIFragment", "musicCheckErrorListener, must has error.", null);
                    return false;
                }
                String str = ChattingUIFragment.L;
                ChattingUIFragment.this.getClass();
                x74.l lVar = x74.l.f421331a;
                return false;
            }
        };
    }
}
