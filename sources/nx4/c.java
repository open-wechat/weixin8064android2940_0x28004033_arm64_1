package nx4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.pluginsdk.ui.tools.m3;
import com.tencent.mm.repairer.config.chatting.RepairerConfigChattingContextCheck;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.component.dd;
import com.tencent.mm.ui.chatting.component.e6;
import com.tencent.mm.ui.chatting.component.k3;
import com.tencent.mm.ui.chatting.component.v3;
import com.tencent.mm.ui.chatting.ia;
import com.tencent.mm.ui.chatting.ka;
import com.tencent.mm.ui.chatting.la;
import com.tencent.mm.ui.chatting.y7;
import com.tencent.mm.ui.n2;
import com.tencent.mm.ui.y9;
import hx4.w;
import hz4.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import nt0.w1;
import tw4.e1;
import v35.a0;

/* loaded from: classes7.dex */
public final class c implements ym.f {
    public static final q3 A = new q3();

    /* renamed from: a */
    public final q3 f315253a = new n();

    /* renamed from: b */
    public final r3 f315254b = new o();

    /* renamed from: c */
    public final com.tencent.mm.ui.chatting.manager.i f315255c = new com.tencent.mm.ui.chatting.manager.i(this);

    /* renamed from: d */
    public final com.tencent.mm.ui.chatting.manager.k f315256d = new com.tencent.mm.ui.chatting.manager.k(this);

    /* renamed from: e */
    public final e6 f315257e = new e6();

    /* renamed from: f */
    public final boolean f315258f;

    /* renamed from: g */
    public final s f315259g;

    /* renamed from: h */
    public final j f315260h;

    /* renamed from: i */
    public boolean f315261i;

    /* renamed from: j */
    public d3 f315262j;

    /* renamed from: k */
    public String f315263k;

    /* renamed from: l */
    public final BaseChattingUIFragment f315264l;

    /* renamed from: m */
    public final ka f315265m;

    /* renamed from: n */
    public final la f315266n;

    /* renamed from: o */
    public int f315267o;

    /* renamed from: p */
    public boolean f315268p;

    /* renamed from: q */
    public String f315269q;

    /* renamed from: r */
    public String f315270r;

    /* renamed from: s */
    public boolean f315271s;

    /* renamed from: t */
    public boolean f315272t;

    /* renamed from: u */
    public final k f315273u;

    /* renamed from: v */
    public boolean f315274v;

    /* renamed from: w */
    public boolean f315275w;

    /* renamed from: x */
    public boolean f315276x;

    /* renamed from: y */
    public boolean f315277y;

    /* renamed from: z */
    public final ConcurrentLinkedQueue f315278z;

    public c(BaseChattingUIFragment baseChattingUIFragment, ka kaVar, la laVar) {
        boolean z16 = qy1.d.g().c(new RepairerConfigChattingContextCheck()) == 1;
        this.f315258f = z16;
        this.f315259g = z16 ? e.f315280a : r.f315294a;
        this.f315260h = new j(this);
        this.f315261i = false;
        this.f315268p = false;
        this.f315271s = true;
        this.f315272t = false;
        this.f315273u = new k();
        this.f315274v = true;
        this.f315275w = false;
        this.f315276x = false;
        this.f315277y = false;
        this.f315278z = new ConcurrentLinkedQueue();
        new b(this);
        this.f315264l = baseChattingUIFragment;
        this.f315265m = kaVar;
        this.f315266n = laVar;
    }

    public boolean A() {
        String strV = v();
        return d3.E4(strV) || d3.h4(strV);
    }

    public boolean B() {
        this.f315259g.a("isGroupChat");
        return d3.E4(v()) || d3.h4(v()) || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f315255c.a(hx4.g.class))).f187076s;
    }

    public boolean C() {
        return ((Boolean) ((oh5.n) this.f315260h.f315286c).getValue()).booleanValue();
    }

    public boolean D() {
        return !(s().o2() || d3.p4(v()) || d3.w4(v())) || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f315255c.a(hx4.g.class))).f187075r;
    }

    public boolean E() {
        String strV = v();
        return d3.E3(strV) || d3.j4(strV) || d3.w4(strV) || d3.X3(strV);
    }

    public boolean F() {
        if (!this.f315264l.getBooleanExtra("Chat_Readonly", false).booleanValue()) {
            String strV = v();
            if ((TextUtils.isEmpty(strV) || strV.contains(",")) ? false : true) {
                return false;
            }
        }
        return true;
    }

    public void G() {
        m2.j("MicroMsg.ChattingContext", "[notifyDataSetChange]", null);
        w wVar = ((ChattingUIFragment) this.f315265m).f186639s;
        if (wVar == null) {
            return;
        }
        ((com.tencent.mm.ui.chatting.adapter.k) wVar).h(null);
    }

    public void H(boolean z16) {
        m2.j("MicroMsg.ChattingContext", "[scrollToLast]1 force:%b", Boolean.valueOf(z16));
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) this.f315265m;
        chattingUIFragment.getClass();
        chattingUIFragment.K0(z16, Looper.myLooper() != Looper.getMainLooper(), true);
    }

    public void I(boolean z16, boolean z17, boolean z18) {
        m2.j("MicroMsg.ChattingContext", "[scrollToLast]3 force:%b", Boolean.valueOf(z16));
        ((ChattingUIFragment) this.f315265m).K0(z16, z17, z18);
    }

    public void J(boolean z16) {
        m2.j("MicroMsg.ChattingContext", "[scrollToLastImmediately]", null);
        I(z16, Looper.getMainLooper() != Looper.myLooper(), false);
    }

    public void K(int i16) {
        m2.j("MicroMsg.ChattingContext", "[scrollToPosition] position:%d", Integer.valueOf(i16));
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) this.f315265m;
        c cVar = chattingUIFragment.f186525f;
        (cVar.f315258f ? cVar.f315254b : A).removeCallbacks(chattingUIFragment.f186645y);
        m2.j("MicroMsg.ChattingUIFragment", "[scrollToPosition] scroll to pos:%d", Integer.valueOf(i16));
        chattingUIFragment.A.getListView().smoothScrollToPositionFromTop(i16 + chattingUIFragment.f186640t.getHeaderViewsCount(), 0, 0);
    }

    public void L(boolean z16) {
        z zVar;
        m2.j("MicroMsg.ChattingContext", "trace setFocused, isFocused %s, isSwitchMenu %s, needUpdateUI %s", Boolean.valueOf(z16), Boolean.valueOf(this.f315276x), Boolean.valueOf(this.f315275w));
        if (this.f315276x) {
            return;
        }
        this.f315274v = z16;
        if (z16 && this.f315275w) {
            this.f315275w = false;
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f315278z;
            ka kaVar = this.f315265m;
            if (kaVar != null) {
                LinkedList<hy4.m> linkedList = new LinkedList();
                Iterator it = concurrentLinkedQueue.iterator();
                hy4.m mVar = null;
                while (it.hasNext()) {
                    hy4.m mVar2 = (hy4.m) it.next();
                    if (mVar2 != mVar) {
                        linkedList.add(mVar2);
                        mVar = mVar2;
                    }
                }
                for (hy4.m mVar3 : linkedList) {
                    m2.j("MicroMsg.ChattingContext", "[setFocused] replay action=%s", mVar3);
                    w wVar = ((ChattingUIFragment) kaVar).f186639s;
                    if (wVar != null && (zVar = ((com.tencent.mm.ui.chatting.adapter.k) wVar).X) != null) {
                        zVar.b(mVar3, false);
                    }
                }
            }
            concurrentLinkedQueue.clear();
        }
    }

    public void M(boolean z16) {
        m2.j("MicroMsg.ChattingContext", "[setKeepScreenOn] force:%b", Boolean.valueOf(z16));
        m3 m3Var = ((ChattingUIFragment) this.f315265m).f186640t;
        if (m3Var != null) {
            m3Var.setKeepScreenOn(z16);
        }
    }

    public void N(int i16) {
        ((ChattingUIFragment) this.f315265m).f186640t.setVisibility(i16);
        if (m2.g() == 2) {
            StringBuilder sb6 = new StringBuilder("[setListViewVisibility] visibility:");
            sb6.append(i16);
            sb6.append(" stack:");
            boolean z16 = x8.f182599a;
            sb6.append(c4.b(true));
            m2.j("MicroMsg.ChattingUIFragment", sb6.toString(), null);
        }
    }

    public void O(d3 d3Var, String str) {
        this.f315253a.removeCallbacksAndMessages(null);
        this.f315262j = d3Var;
        if (str != null && !str.isEmpty()) {
            String strH1 = d3Var.h1();
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.ChattingContext", "Override session id %s %s, %s", strH1, str, new c4());
            this.f315269q = str;
            return;
        }
        String strA = n2.a(d3Var.h1());
        String strH12 = d3Var.h1();
        String str2 = this.f315269q;
        boolean z17 = x8.f182599a;
        m2.j("MicroMsg.ChattingContext", "Generate session id %s %s -> %s, %s", strH12, str2, strA, new c4());
        this.f315269q = strA;
    }

    public void P(int i16, boolean z16, boolean z17, int i17) {
        m2.j("MicroMsg.ChattingContext", "[setSelection] pos:%s isSmooth:%s isIdleVisible:%s topOffset:%s", Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i17));
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) this.f315265m;
        c cVar = chattingUIFragment.f186525f;
        (cVar.f315258f ? cVar.f315254b : A).removeCallbacks(chattingUIFragment.f186645y);
        m2.j("MicroMsg.ChattingUIFragment", "[setSelection] pos:%d isSmooth:%s", Integer.valueOf(i16), Boolean.valueOf(z16));
        chattingUIFragment.f186640t.d().setTag(R.id.bke, Boolean.FALSE);
        m3 m3Var = chattingUIFragment.f186640t;
        if (m3Var == null) {
            return;
        }
        if ((m3Var.getFirstVisiblePosition() < i16 && i16 < m3Var.getLastVisiblePosition()) && z17) {
            return;
        }
        m2.j("MicroMsg.ChattingUI.ScrollController", "setSelection position %s smooth %s topOffset:%s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
        m3Var.setItemChecked(i16, true);
        if (!z16 || a7.c(m3Var, i16)) {
            m3Var.setSelectionFromTop(i16, i17);
        } else {
            m3Var.smoothScrollToPositionFromTop(i16, i17, 200);
        }
    }

    public void Q(int i16, int i17, boolean z16, boolean z17) {
        m2.j("MicroMsg.ChattingContext", "[setSelectionFromTop] pos:%s offset:%s isSmooth:%s isIdleVisible:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Boolean.valueOf(z17));
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) this.f315265m;
        c cVar = chattingUIFragment.f186525f;
        (cVar.f315258f ? cVar.f315254b : A).removeCallbacks(chattingUIFragment.f186645y);
        m2.j("MicroMsg.ChattingUIFragment", "[setSelectionFromTop] pos:%d offset:%s isSmooth:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        if (!cVar.f315268p) {
            a7.b(chattingUIFragment.f186640t, i16, i17, z16, z17);
            return;
        }
        m3 m3Var = chattingUIFragment.f186640t;
        if (m3Var == null) {
            return;
        }
        if (m3Var.getFirstVisiblePosition() < i16 && i16 < m3Var.getLastVisiblePosition()) {
            return;
        }
        m2.j("MicroMsg.ChattingUI.ScrollController", "setSelectionFromToInnerSearch position %s smooth %s", Integer.valueOf(i16), Boolean.TRUE);
        m3Var.setItemChecked(i16, true);
        if (!eo.h.b(11) || a7.c(m3Var, i16)) {
            m3Var.setSelectionFromTop(i16, i17);
        } else {
            m3Var.smoothScrollToPositionFromTop(i16, i17, 200);
        }
    }

    public void R(boolean z16) {
        m2.j("MicroMsg.ChattingContext", "trace setSwitchMenu, isSwitchMenu %s", Boolean.valueOf(z16));
        this.f315276x = z16;
    }

    public void S(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        m2.j("MicroMsg.ChattingContext", "[showDialog]", null);
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) this.f315265m;
        chattingUIFragment.D0();
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        chattingUIFragment.f186641u = e1.P(context, str, str2, z16, z17, onCancelListener);
    }

    public void T(int i16, boolean z16) {
        m2.j("MicroMsg.ChattingContext", "[showOptionMenu] menuID:%d show:%s", Integer.valueOf(i16), Boolean.valueOf(z16));
        this.f315265m.showOptionMenu(i16, z16);
    }

    public void U(boolean z16) {
        m2.j("MicroMsg.ChattingContext", "[showOptionMenu] show:%s", Boolean.valueOf(z16));
        this.f315265m.showOptionMenu(z16);
    }

    public void V(int i16, int i17, String content, long j16) {
        v35.a aVar;
        Iterator it = ((kx4.l) ((kx4.m) this.f315255c.a(kx4.m.class))).f294542h.iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar = null;
                break;
            } else {
                aVar = (v35.a) it.next();
                if (kotlin.jvm.internal.o.b(aVar.getClass(), a0.class)) {
                    break;
                }
            }
        }
        a0 a0Var = (a0) aVar;
        a0Var.getClass();
        kotlin.jvm.internal.o.g(content, "content");
        a0Var.f378073f = new u35.l(i16, i17, content, kc.c() + j16);
        a0Var.k0();
    }

    public void W(Intent intent) {
        BaseChattingUIFragment baseChattingUIFragment = this.f315264l;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/context/ChattingContext", "startActivity", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
        ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/context/ChattingContext", "startActivity", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void X(Intent intent, int i16, oq4.g gVar) {
        this.f315256d.a(intent, i16, gVar);
    }

    public void Y() {
        this.f315259g.b();
    }

    public ym.e a(Class cls) {
        return this.f315255c.a(cls);
    }

    public void b() {
        m2.j("MicroMsg.ChattingContext", "[dismissDialog]", null);
        ((ChattingUIFragment) this.f315265m).D0();
    }

    public View c(int i16) {
        return this.f315264l.findViewById(i16);
    }

    public boolean d() {
        return this.f315264l.A0();
    }

    public y9 e() {
        return this.f315264l.getController();
    }

    public View f(int i16) {
        return ((BaseChattingUIFragment) this.f315265m).j0().getChildAt(i16);
    }

    public Activity g() {
        return this.f315264l.getContext();
    }

    public z h() {
        return this.f315264l.h0();
    }

    public LifecycleScope i() {
        return ((hx4.z) this.f315255c.a(hx4.z.class)).z();
    }

    public int j() {
        return this.f315265m.getFirstVisiblePosition();
    }

    public int k() {
        BaseChattingUIFragment baseChattingUIFragment = this.f315264l;
        int intExtra = baseChattingUIFragment.getIntExtra("chat_from_scene", 0);
        if (intExtra != 0) {
            return intExtra;
        }
        int intExtra2 = baseChattingUIFragment.getIntExtra("specific_chat_from_scene", 0);
        if (intExtra2 == 7) {
            return 13;
        }
        return intExtra2;
    }

    public ia l() {
        if (g() instanceof ChattingUI) {
            return (ia) ((y7) ((ChattingUI) g()).f186634o).get();
        }
        return null;
    }

    public int m() {
        return ((BaseChattingUIFragment) this.f315265m).j0().getHeaderViewsCount();
    }

    public int n() {
        return ((BaseChattingUIFragment) this.f315265m).j0().getLastVisiblePosition();
    }

    public m3 o() {
        return ((ChattingUIFragment) this.f315265m).f186640t;
    }

    public q3 p() {
        return this.f315258f ? this.f315253a : A;
    }

    public Resources q() {
        return this.f315264l.getMMResources();
    }

    public String r() {
        if (this.f315263k == null) {
            this.f315263k = w1.s();
            this.f315263k = d3.E3(v()) ? d3.K4(this.f315263k) : this.f315263k;
        }
        return this.f315263k;
    }

    public d3 s() {
        this.f315259g.a("getTalker");
        return this.f315262j;
    }

    public p t() {
        return new p(v(), u(), s(), B(), y());
    }

    public String u() {
        this.f315259g.a("getTalkerNickName");
        String strU0 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f315255c.a(hx4.g.class))).u0();
        String strS0 = s().S0();
        boolean z16 = x8.f182599a;
        return strU0 == null ? strS0 : strU0;
    }

    public String v() {
        if (s() == null) {
            m2.s("MicroMsg.ChattingContext", "getTalker returns null.", null);
            return "";
        }
        String strH1 = s().h1();
        boolean z16 = x8.f182599a;
        return strH1 == null ? "" : strH1;
    }

    public void w() {
        m2.j("MicroMsg.ChattingContext", "[hideVKB]", null);
        this.f315265m.hideVKB();
    }

    public void x(Class cls, ym.e eVar) {
        com.tencent.mm.ui.chatting.manager.i iVar = this.f315255c;
        if (iVar.f189737a.put(cls, eVar) != null) {
            m2.s("MicroMsg.ChattingComponentManager", "[register] %s has register", cls);
        }
        boolean z16 = eVar instanceof dd;
        c cVar = iVar.f189738b;
        if (z16) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((dd) eVar).I(cVar);
            m2.j("MicroMsg.ChattingComponentManager", "[install] listener:%s cost:%sms", eVar.getClass().getName(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return;
        }
        if (eVar instanceof ym.m) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ym.n nVar = (ym.n) ((ym.m) eVar);
            nVar.f437739d = cVar;
            ((v3) ((ym.j) cVar.f315255c.a(ym.j.class))).b(nVar);
            ((e6) ((ym.k) ((c) nVar.f437739d).f315255c.a(ym.k.class))).f187314d.add(nVar);
            k3 k3Var = (k3) ((ym.i) ((c) nVar.f437739d).f315255c.a(ym.i.class));
            k3Var.getClass();
            k3Var.f187638d.add(nVar);
            m2.j("MicroMsg.ChattingComponentManager", "[install] outlistener:%s cost:%sms", eVar.getClass().getName(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        }
    }

    public boolean y() {
        return d3.z3(v());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean z() {
        /*
            r4 = this;
            int r0 = com.tencent.mm.pluginsdk.ui.tools.ScrollControlListView.f180998i
            com.tencent.mm.ui.chatting.ka r0 = r4.f315265m
            com.tencent.mm.ui.chatting.ChattingUIFragment r0 = (com.tencent.mm.ui.chatting.ChattingUIFragment) r0
            com.tencent.mm.pluginsdk.ui.tools.m3 r0 = r0.f186640t
            r1 = 0
            if (r0 != 0) goto Lc
            goto L3c
        Lc:
            int r2 = com.tencent.mm.pluginsdk.ui.tools.a7.a(r0)
            r3 = 1
            if (r2 != 0) goto L15
            r2 = r3
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L23
            boolean r2 = r0 instanceof com.tencent.mm.pluginsdk.ui.tools.q3
            if (r2 == 0) goto L32
            r2 = r0
            com.tencent.mm.pluginsdk.ui.tools.q3 r2 = (com.tencent.mm.pluginsdk.ui.tools.q3) r2
            r2.setHasControlMoveDown(r1)
            goto L32
        L23:
            boolean r2 = r0 instanceof com.tencent.mm.pluginsdk.ui.tools.q3
            if (r2 == 0) goto L2f
            r2 = r0
            com.tencent.mm.pluginsdk.ui.tools.q3 r2 = (com.tencent.mm.pluginsdk.ui.tools.q3) r2
            boolean r2 = r2.getF180999e()
            goto L30
        L2f:
            r2 = r1
        L30:
            if (r2 != 0) goto L33
        L32:
            r1 = r3
        L33:
            boolean r2 = r0 instanceof com.tencent.mm.pluginsdk.ui.tools.q3
            if (r2 == 0) goto L3c
            com.tencent.mm.pluginsdk.ui.tools.q3 r0 = (com.tencent.mm.pluginsdk.ui.tools.q3) r0
            r0.getF180999e()
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nx4.c.z():boolean");
    }
}
