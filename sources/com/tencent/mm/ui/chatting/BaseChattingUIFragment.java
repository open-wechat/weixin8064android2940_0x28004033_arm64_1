package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class BaseChattingUIFragment extends MMFragment implements ka, la {

    /* renamed from: r */
    public static final /* synthetic */ int f186522r = 0;

    /* renamed from: d */
    public String f186523d;

    /* renamed from: e */
    public String f186524e;

    /* renamed from: f */
    public final nx4.c f186525f;

    /* renamed from: g */
    public final com.tencent.mm.ui.chatting.component.v3 f186526g;

    /* renamed from: h */
    public final com.tencent.mm.ui.chatting.component.k3 f186527h;

    /* renamed from: i */
    public boolean f186528i;

    /* renamed from: m */
    public boolean f186529m;

    /* renamed from: n */
    public oy4.l f186530n;

    /* renamed from: o */
    public long f186531o;

    /* renamed from: p */
    public long f186532p;

    /* renamed from: q */
    public int f186533q;

    public BaseChattingUIFragment() {
        this.f186525f = new nx4.c(this, this, this);
        this.f186526g = new com.tencent.mm.ui.chatting.component.v3();
        this.f186527h = new com.tencent.mm.ui.chatting.component.k3();
        this.f186528i = false;
        this.f186529m = false;
        this.f186533q = 0;
        z0();
    }

    public abstract boolean A0();

    public void O() {
        if (this.f186525f.f315261i || isFinishing()) {
            if (o0(8) && !isFinishing() && !n0()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment", "[onPause] is never doResume before doPause! Because while entering ChattingUI, the app back to background.", null);
                c0();
                r0();
            }
            b0();
        }
    }

    public void P() {
        if (this.f186525f.f315261i) {
            c0();
            boolean z16 = ht4.b1.f264818a;
            if (ht4.b1.f264819b) {
                ql3.f.INSTANCE.c(25984, 401, "", "", "");
                ht4.b1.f264820c = true;
                eo.q0.f222342a.e(thisActivity());
            }
            if (this.isCurrentActivity || this.f186528i) {
                r0();
            }
        }
    }

    public void S() {
        if (this.f186525f.f315261i) {
            U(4, new k1(this));
        }
        if (getClass() == ChattingUIFragment.class) {
            ((com.tencent.mm.feature.performance.q) ((c70.c3) bv4.n0.c(c70.c3.class))).da("Chat");
        }
    }

    public void T() {
        if ((this.f186525f.f315261i || isFinishing()) && !l0()) {
            if (o0(16)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment.Sys", "[onStop] activity:%s is never pause when stop coming!", this.f186524e);
                b0();
            }
            U(32, new n1(this));
        }
        if (getClass() == ChattingUIFragment.class) {
            ((com.tencent.mm.feature.performance.q) ((c70.c3) bv4.n0.c(c70.c3.class))).fa("Chat");
        }
    }

    public final void U(int i16, Runnable runnable) {
        boolean z16 = false;
        if ((4 != i16 || !o0(2)) && ((8 != i16 || !o0(4)) && ((16 != i16 || !o0(8)) && ((32 != i16 || !o0(4)) && ((64 != i16 || !o0(2)) && (512 != i16 || !o0(256))))))) {
            z16 = true;
        }
        boolean zO0 = o0(i16);
        if (!zO0 || !z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment", "catch! [check] %s flag:%x isNever:%s isStrict:%s", this.f186524e, Integer.valueOf(i16), Boolean.valueOf(zO0), Boolean.valueOf(z16));
            return;
        }
        this.f186533q |= i16;
        if (2 == i16) {
            V(64);
        } else if (64 == i16) {
            V(2);
        } else if (4 == i16) {
            V(32);
        } else if (32 == i16) {
            V(4);
        } else if (8 == i16) {
            V(16);
        } else if (16 == i16) {
            V(8);
        } else if (128 == i16) {
            V(256);
        } else if (256 == i16) {
            V(128);
        } else if (512 == i16) {
            V(1024);
        } else if (1024 == i16) {
            V(512);
        }
        runnable.run();
    }

    public final void V(int i16) {
        this.f186533q = (~i16) & this.f186533q;
    }

    public void W(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doAttach] activity:%s isPreLoaded:%b", this.f186524e, Boolean.valueOf(this.f186528i));
    }

    public void X() {
        U(2, new j1(this));
    }

    public void Y() {
        U(64, new o1(this));
    }

    public void Z() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doDetach] activity:%s isPreLoaded:%b", this.f186524e, Boolean.valueOf(this.f186528i));
        for (Map.Entry entry : this.f186525f.f315255c.f189737a.entrySet()) {
            if (entry.getValue() instanceof com.tencent.mm.ui.chatting.component.dd) {
                ((com.tencent.mm.ui.chatting.component.dd) entry.getValue()).F();
            }
        }
    }

    public void b0() {
        U(16, new m1(this));
    }

    public void c0() {
        U(8, new l1(this));
    }

    public void d0(boolean z16, int i16) {
    }

    public abstract hx4.w e0();

    public abstract com.tencent.mm.ui.rb f0();

    @Override // com.tencent.mm.ui.chatting.ka
    public int getFirstVisiblePosition() {
        return j0().getFirstVisiblePosition();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public ot4.b getIdentityString() {
        com.tencent.mm.storage.d3 d3VarS = this.f186525f.s();
        if (d3VarS == null || ((int) d3VarS.f61774x2) == 0 || com.tencent.mm.sdk.platformtools.x8.K0(d3VarS.h1())) {
            return new ot4.b("");
        }
        if (d3VarS.o2()) {
            return new ot4.b("_bizContact");
        }
        String strH1 = d3VarS.h1();
        rd5.u0 u0Var = rd5.t0.f344539d;
        h1 h1Var = new h1(this, strH1);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        return new ot4.b(t0Var.l(h1Var, 0L));
    }

    public hz4.z h0() {
        return null;
    }

    public abstract com.tencent.mm.pluginsdk.ui.tools.m3 j0();

    public boolean k0() {
        return true;
    }

    public boolean l0() {
        return o0(256) && !o0(128);
    }

    public boolean n0() {
        return o0(1024) && !o0(512);
    }

    public boolean o0(int i16) {
        return (i16 & this.f186533q) == 0;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        X();
        if (this.isCurrentActivity || this.f186528i) {
            q0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "onActivityResult return, requestCode:%d resultCode:%s data is null? %s", objArr);
        nx4.c cVar = this.f186525f;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment", "[onActivityResult] not foreground, return, requestCode:%d", Integer.valueOf(i16));
            return;
        }
        nx4.c cVar2 = (nx4.c) cVar.f315256d.f189741a.get();
        BaseChattingUIFragment baseChattingUIFragment = cVar2 != null ? cVar2.f315264l : null;
        if (baseChattingUIFragment != null) {
            HashMap map = (HashMap) com.tencent.mm.ui.chatting.manager.k.f189740b.get(baseChattingUIFragment);
            oq4.g gVar = map != null ? (oq4.g) map.remove(Integer.valueOf(i16)) : null;
            if (gVar != null) {
                gVar.onActivityResult(i16, i17, intent);
            }
        }
        cVar.f315257e.K(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        this.f186523d = getActivity().getClass().getName() + "@" + hashCode() + " @talker:%s";
        W(context);
        nx4.c cVar = this.f186525f;
        cVar.x(ym.j.class, this.f186526g);
        cVar.x(ym.k.class, cVar.f315257e);
        com.tencent.mm.ui.chatting.component.k3 k3Var = this.f186527h;
        cVar.x(ym.i.class, k3Var);
        cVar.x(ym.i.class, k3Var);
        for (com.tencent.mm.ui.chatting.component.q2 q2Var : (List) ((oh5.n) com.tencent.mm.ui.chatting.component.s2.f188065b).getValue()) {
            cVar.x(q2Var.f187982a, q2Var.a());
        }
        ArrayList<String> stringArrayList = getStringArrayList("key_intent_chatting_components");
        ArrayList arrayList = new ArrayList();
        if (stringArrayList != null) {
            Iterator<T> it = stringArrayList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(Class.forName((String) it.next()));
                } catch (Exception unused) {
                }
            }
        }
        Iterator it5 = ((ArrayList) com.tencent.mm.ui.chatting.component.s2.a(arrayList)).iterator();
        while (it5.hasNext()) {
            com.tencent.mm.ui.chatting.component.q2 q2Var2 = (com.tencent.mm.ui.chatting.component.q2) it5.next();
            cVar.x(q2Var2.f187982a, q2Var2.a());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        nx4.c cVar = this.f186525f;
        if (cVar.f315261i) {
            cVar.f315257e.O(configuration);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewGroup.LayoutParams layoutParams = viewOnCreateView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        viewOnCreateView.setLayoutParams(layoutParams);
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment.Sys", "[onDestroy] activity:%s isForeground:%s isFinishing:%s", this.f186524e, Boolean.valueOf(this.f186525f.f315261i), Boolean.valueOf(isFinishing()));
        U(512, new i1(this));
        Y();
        t0();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        Z();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onDragBegin() {
        this.f186525f.f315257e.Q();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return this.f186525f.f315257e.a0(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment.Sys", "[onPause] activity:%s isForeground:%s isFinishing:%s isExiting:%s", this.f186524e, Boolean.valueOf(this.f186525f.f315261i), Boolean.valueOf(isFinishing()), Boolean.valueOf(n0()));
        O();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        this.f186525f.f315257e.e0(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment.Sys", "[onResume] activity:%s isForeground:%s isFinishing:%s", this.f186524e, Boolean.valueOf(this.f186525f.f315261i), Boolean.valueOf(isFinishing()));
        P();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment.Sys", "[onStart] activity:%s isForeground:%s isFinishing:%s", this.f186524e, Boolean.valueOf(this.f186525f.f315261i), Boolean.valueOf(isFinishing()));
        S();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment.Sys", "[onStop] activity:%s isForeground:%s isFinishing:%s isEntering:%s", this.f186524e, Boolean.valueOf(this.f186525f.f315261i), Boolean.valueOf(isFinishing()), Boolean.valueOf(l0()));
        T();
    }

    public boolean p0() {
        nx4.c cVar = this.f186525f;
        boolean z16 = cVar.f315271s;
        boolean z17 = cVar.f315272t;
        boolean zK0 = k0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "isOnDataSetChangedCalled = %s, isEnterOverTimeCalled = %s, hasLayoutAfterDataSetChanged = %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zK0));
        return (z16 && zK0) || z17;
    }

    public void q0() {
        U(128, new p1(this));
    }

    public void r0() {
        U(256, new q1(this));
    }

    public void s0() {
        U(512, new f1(this));
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        if (this.isCurrentActivity) {
            return false;
        }
        rg0.j1.i();
        if (!yn.e.e(((vg0.c) rg0.j1.p().a()).f381490c)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseChattingUIFragment", "Running on a Chromebook, so we not support swipeback and so on", null);
        return false;
    }

    public void t0() {
        U(1024, new g1(this));
    }

    public void u0(Context context) {
    }

    public void v0() {
    }

    public void w0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "resetEnterChattingAnimFlag() called", null);
        nx4.c cVar = this.f186525f;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "setOnDataSetChangedCalled:false", null);
        cVar.f315271s = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "setIsEnterOverTimeCalled:false", null);
        cVar.f315272t = false;
    }

    public void y0() {
    }

    public void z0() {
        Bundle bundle = new Bundle();
        if (!bundle.containsKey(getClass().getName())) {
            bundle.putInt(getClass().getName(), Integer.MAX_VALUE);
        }
        setArguments(bundle);
        this.f186530n = new oy4.l();
    }

    public BaseChattingUIFragment(boolean z16) {
        super(z16);
        this.f186525f = new nx4.c(this, this, this);
        this.f186526g = new com.tencent.mm.ui.chatting.component.v3();
        this.f186527h = new com.tencent.mm.ui.chatting.component.k3();
        this.f186528i = false;
        this.f186529m = false;
        this.f186533q = 0;
        z0();
    }
}
