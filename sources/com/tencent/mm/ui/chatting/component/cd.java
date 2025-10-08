package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

@ym.c(exportInterface = hx4.s0.class)
/* loaded from: classes7.dex */
public class cd extends a implements hx4.s0, s53.z {

    /* renamed from: e, reason: collision with root package name */
    public View f187174e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f187175f;

    /* renamed from: g, reason: collision with root package name */
    public int f187176g;

    /* renamed from: h, reason: collision with root package name */
    public int f187177h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f187178i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f187179m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f187180n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f187181o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f187182p = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f187183q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f187184r = false;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f187185s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final HashSet f187186t = new HashSet();

    /* renamed from: u, reason: collision with root package name */
    public Runnable f187187u;

    public static void i0(cd cdVar, int i16) {
        hx4.w wVar = (hx4.w) cdVar.f186947d.f315255c.a(hx4.w.class);
        hy4.m mVar = hy4.m.ACTION_POSITION;
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
        kVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingDataAdapterV3", "[locationByMsgId] position:%s mode:%s", Integer.valueOf(i16), mVar);
        Bundle bundle = new Bundle();
        bundle.putInt("MSG_POSITION", i16);
        bundle.putInt("SCENE", 2);
        hz4.z zVar = kVar.X;
        if (zVar != null) {
            zVar.a(mVar, false, bundle);
        }
        cdVar.m0(true);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        s0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        this.f187182p = 0;
        this.f187184r = false;
        ArrayList arrayList = this.f187185s;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f187186t.clear();
        zu4.n.f447596a.a(this.f186947d.v());
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        if (d0Var == null) {
            return;
        }
        boolean z16 = this.f187184r;
        ArrayList arrayList = this.f187185s;
        ArrayList arrayList2 = d0Var.f351946c;
        String str = d0Var.f351945b;
        if (z16) {
            if ("insert".equals(str)) {
                k0(false, true);
                return;
            }
            if ("update".equals(str)) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                    if (4 == (i8Var.F & 4) && i8Var.v2(nt0.w1.s())) {
                        arrayList.remove(Long.valueOf(i8Var.getMsgId()));
                    }
                }
                return;
            }
            return;
        }
        int i16 = this.f187177h;
        if (i16 < 1 || i16 == 2) {
            if ("insert".equals(str)) {
                k0(false, true);
            }
        } else if (i16 == 1 && "insert".equals(str)) {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) it5.next();
                if (i8Var2.v2(nt0.w1.s())) {
                    arrayList.add(Long.valueOf(i8Var2.getMsgId()));
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        View viewC = this.f186947d.c(R.id.f40342bm4);
        this.f187174e = viewC;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "onChattingInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewC, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "onChattingInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iJ0 = j0(false);
        this.f187176g = iJ0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HistoryMsgTongueComponent", "[onChattingInit] mUnreadMessageCount:%s", Integer.valueOf(iJ0));
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        View view2;
        this.f187179m = i17;
        this.f187180n = i16;
        this.f187181o = i18;
        int i26 = this.f187176g;
        if (i26 > 0) {
            if (this.f187184r && i18 - (i17 + i16) < i26 && (view2 = this.f187174e) != null && view2.getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HistoryMsgTongueComponent", "onScroll dismissMsgTongue mUnreadMessage[%d] [%d,%d]", Integer.valueOf(this.f187176g), Integer.valueOf(i18), Integer.valueOf(i16));
                m0(true);
                q0();
            } else if (!this.f187184r) {
                int i27 = i18 - (i16 + 1);
                int i28 = this.f187176g;
                if (i27 >= i28 && this.f187174e != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HistoryMsgTongueComponent", "summerbadcr jacks onScroll dismissMsgTongue mUnreadMessage[%d] [%d,%d]", Integer.valueOf(i28), Integer.valueOf(i18), Integer.valueOf(i16));
                    m0(true);
                    q0();
                }
            }
        }
        l0(this.f187180n, this.f187179m, this.f187181o);
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i16 == 0 || i16 == 1) {
            l0(this.f187180n, this.f187179m, this.f187181o);
        }
    }

    public final int j0(boolean z16) {
        if (((w2) ((hx4.r) this.f186947d.f315255c.a(hx4.r.class))).t()) {
            return ((com.tencent.mm.plugin.finder.service.w1) ((pp2.k5) bv4.n0.c(pp2.k5.class))).aa(this.f186947d.v());
        }
        if (((u3) ((hx4.v) this.f186947d.f315255c.a(hx4.v.class))).s()) {
            return ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ya(this.f186947d.v());
        }
        if (((r6) ((hx4.b0) this.f186947d.f315255c.a(hx4.b0.class))).E()) {
            return ((b54.a0) ((s44.x0) bv4.n0.c(s44.x0.class))).aa(this.f186947d.v());
        }
        if (((j0) ((hx4.h) this.f186947d.f315255c.a(hx4.h.class))).j0()) {
            ((gu.t0) ((iu.i) bv4.n0.c(iu.i.class))).getClass();
            if (!gu.r.f256012a.f()) {
                return 0;
            }
            com.tencent.wechat.mm.brand_service.e0 e0VarC = cv.n2.f206282a.c();
            return (int) (e0VarC != null ? e0VarC.e() : 0L);
        }
        if (((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).w0()) {
            return rj1.z0.fa().R0(this.f186947d.v());
        }
        com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class));
        if (aVar.f187075r && z16) {
            return aVar.f187083z;
        }
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f186947d.v());
        if (p3VarP != null) {
            return p3VarP.g1();
        }
        return 0;
    }

    public final void k0(boolean z16, boolean z17) {
        View view;
        if (this.f187185s.isEmpty() || z17) {
            int iJ0 = j0(true);
            this.f187176g = iJ0;
            if (iJ0 <= 0 && (view = this.f187174e) != null && view.getVisibility() == 0) {
                m0(true);
            }
            if (!z16) {
                r0(0L, true);
                return;
            }
            this.f186947d.p().removeCallbacks(this.f187187u);
            com.tencent.mm.sdk.platformtools.q3 q3VarP = this.f186947d.p();
            xc xcVar = new xc(this);
            this.f187187u = xcVar;
            q3VarP.postDelayed(xcVar, 100L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l0(int r12, int r13, int r14) {
        /*
            r11 = this;
            java.util.ArrayList r14 = r11.f187185s
            if (r14 == 0) goto Le2
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto Le2
            int r0 = r11.f187177h
            r1 = 2
            if (r0 == r1) goto L13
            boolean r0 = r11.f187184r
            if (r0 == 0) goto Le2
        L13:
            nx4.c r0 = r11.f186947d
            com.tencent.mm.ui.chatting.manager.i r0 = r0.f315255c
            java.lang.Class<hx4.w> r2 = hx4.w.class
            ym.e r0 = r0.a(r2)
            hx4.w r0 = (hx4.w) r0
            if (r0 != 0) goto L22
            return
        L22:
            r2 = 0
            r3 = r2
        L24:
            r4 = 1
            if (r3 >= r13) goto Lc1
            int r4 = r12 + (-1)
            int r4 = r4 + r3
            if (r4 >= 0) goto L2e
            goto Lbd
        L2e:
            r5 = r0
            com.tencent.mm.ui.chatting.adapter.k r5 = (com.tencent.mm.ui.chatting.adapter.k) r5
            com.tencent.mm.storage.i8 r4 = r5.getItem(r4)
            if (r4 == 0) goto Lbd
            if (r14 == 0) goto Lbd
            long r5 = r4.getMsgId()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            boolean r5 = r14.contains(r5)
            if (r5 != 0) goto L49
            goto Lbd
        L49:
            if (r3 == 0) goto L4f
            int r5 = r13 + (-1)
            if (r5 != r3) goto Lb2
        L4f:
            nx4.c r5 = r11.f186947d
            android.view.View r5 = r5.f(r3)
            r6 = 0
            java.lang.String r7 = "MicroMsg.HistoryMsgTongueComponent"
            if (r5 != 0) goto L60
            java.lang.String r4 = "onScroll, msgView is null"
            com.tencent.mm.sdk.platformtools.m2.s(r7, r4, r6)
            goto Lbd
        L60:
            zu4.m r8 = zu4.n.f447596a
            java.lang.String r8 = "view"
            kotlin.jvm.internal.o.g(r5, r8)
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r5.getLocalVisibleRect(r8)
            android.graphics.Rect r9 = new android.graphics.Rect
            int r10 = r5.getWidth()
            int r5 = r5.getHeight()
            r9.<init>(r2, r2, r10, r5)
            boolean r5 = r9.isEmpty()
            r10 = 1120403456(0x42c80000, float:100.0)
            if (r5 == 0) goto L86
            goto La6
        L86:
            boolean r5 = r8.isEmpty()
            if (r5 == 0) goto L8e
            r10 = 0
            goto La6
        L8e:
            int r5 = r8.width()
            float r5 = (float) r5
            float r5 = r5 * r10
            int r8 = r8.height()
            float r8 = (float) r8
            float r5 = r5 * r8
            int r8 = r9.width()
            int r9 = r9.height()
            int r8 = r8 * r9
            float r8 = (float) r8
            float r10 = r5 / r8
        La6:
            r5 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 <= 0) goto Lb2
            java.lang.String r4 = "onScroll, fix expose"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r6)
            goto Lbd
        Lb2:
            long r4 = r4.getMsgId()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r14.remove(r4)
        Lbd:
            int r3 = r3 + 1
            goto L24
        Lc1:
            int r12 = r11.f187177h
            if (r12 == r1) goto Lc9
            boolean r12 = r11.f187184r
            if (r12 == 0) goto Le2
        Lc9:
            if (r14 == 0) goto Ldf
            boolean r12 = r14.isEmpty()
            if (r12 != 0) goto Ldf
            java.lang.Object r12 = r14.get(r2)
            java.lang.Long r12 = (java.lang.Long) r12
            long r12 = r12.longValue()
            r11.r0(r12, r2)
            goto Le2
        Ldf:
            r11.m0(r4)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.cd.l0(int, int, int):void");
    }

    public void m0(boolean z16) {
        View view = this.f187174e;
        if (view == null) {
            return;
        }
        if (!z16 && this.f187178i == 2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 8388693;
            layoutParams.setMargins(0, 0, 0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36477bx));
            return;
        }
        if (this.f187177h == 1) {
            this.f187177h = 0;
        }
        this.f187176g = -1;
        this.f187184r = false;
        if (view.getVisibility() == 0) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f187174e.getWidth(), 0.0f, 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(AnimationUtils.loadInterpolator(this.f186947d.g(), android.R.anim.accelerate_interpolator));
            this.f187174e.startAnimation(translateAnimation);
        }
        View view2 = this.f187174e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "dismissMsgTongue", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "dismissMsgTongue", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void n0() {
        ArrayList arrayList = this.f187185s;
        arrayList.clear();
        String string = zu4.n.f447596a.b().getString(this.f186947d.v(), "");
        Iterable iterableO = ph5.p0.f327427d;
        if (string != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                List listE = new wk5.t(",").e(string, 0);
                if (!listE.isEmpty()) {
                    ListIterator listIterator = listE.listIterator(listE.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        if (!(((String) listIterator.previous()).length() == 0)) {
                            iterableO = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                List listQ0 = ph5.n0.Q0(iterableO);
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listQ0, 10));
                Iterator it = listQ0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(Long.parseLong((String) it.next())));
                }
                iterableO = ph5.n0.O(arrayList2);
            }
        }
        HashSet hashSet = this.f187186t;
        ArrayList arrayList3 = new ArrayList(hashSet);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : iterableO) {
            if (!arrayList3.contains(Long.valueOf(((Number) obj).longValue()))) {
                arrayList4.add(obj);
            }
        }
        arrayList.addAll(arrayList4);
        hashSet.addAll(arrayList);
    }

    public final boolean o0() {
        return !(com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v()) || this.f186947d.E() || com.tencent.mm.storage.d3.c4(this.f186947d.v()) || nt0.b2.E(this.f186947d.v()) || com.tencent.mm.storage.d3.K3(this.f186947d.v()) || com.tencent.mm.storage.d3.k4(this.f186947d.v())) || this.f186947d.A() || p0();
    }

    public final boolean p0() {
        hx4.g gVar = (hx4.g) this.f186947d.f315255c.a(hx4.g.class);
        if (com.tencent.mm.storage.d3.a4(this.f186947d.v()) || com.tencent.mm.storage.d3.A3(this.f186947d.v()) || ((j0) ((hx4.h) this.f186947d.f315255c.a(hx4.h.class))).j0()) {
            return true;
        }
        if (!this.f186947d.s().o2()) {
            return false;
        }
        com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) gVar;
        if (aVar.p0() == null) {
            return false;
        }
        if (aVar.p0().Y0()) {
            ((sj1.u) rg0.j1.s(sj1.u.class)).getClass();
        }
        return aVar.p0().V0();
    }

    public final void q0() {
        this.f186947d.f315264l.y0();
        ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).I0();
    }

    public final void r0(long j16, boolean z16) {
        int iV8;
        int i16;
        int i17;
        if (!o0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HistoryMsgTongueComponent", "[tryShowAtSomeoneTongueInner] no show tongue! username:%s unreadCount:%s", this.f186947d.v(), Integer.valueOf(this.f187176g));
            View view = this.f187174e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneTongueInner", "(JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneTongueInner", "(JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f187177h = 0;
            return;
        }
        if (this.f186947d.g().isDestroyed() || this.f186947d.g().isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HistoryMsgTongueComponent", "[tryShowAtSomeoneTongueInner] context is destroyed or finishing", null);
            return;
        }
        if (z16) {
            if (!o0()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HistoryMsgTongueComponent", "[tryShowAtSomeoneTongueInner] no show tongue! username:%s unreadCount:%s isBizChat:%s", this.f186947d.v(), Integer.valueOf(this.f187176g));
                View view2 = this.f187174e;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneUnreadCountTongue", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneUnreadCountTongue", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f187177h = 0;
            } else if (this.f187174e.getVisibility() == 0 && this.f187184r && this.f187185s.isEmpty()) {
                this.f187175f = (TextView) this.f186947d.c(R.id.f40343bm5);
                int i18 = p0() ? 5 : 10;
                if (this.f187177h != 0 && this.f187178i == 2) {
                    i18 = 1;
                }
                if (this.f187176g >= i18) {
                    int i19 = ((j0) ((hx4.h) this.f186947d.f315255c.a(hx4.h.class))).j0() ? R.string.mdt : R.string.b2_;
                    if (this.f187176g > 999) {
                        this.f187175f.setText(String.format(this.f186947d.q().getString(i19), 999));
                    } else {
                        this.f187175f.setText(String.format(this.f186947d.q().getString(i19), Integer.valueOf(this.f187176g)));
                    }
                }
            }
        }
        if (this.f187174e.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HistoryMsgTongueComponent", "[showMsgAtSomeoneTongue] has show!!!", null);
            return;
        }
        if (this.f187184r) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HistoryMsgTongueComponent", "[showMsgAtSomeoneTongue] has already show!!!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HistoryMsgTongueComponent", "[update] [tryShowAtSomeoneTongueInner] mGoBackToHistoryMsgLayout VISIBLE, msgId:%d", Long.valueOf(j16));
        this.f187175f = (TextView) this.f186947d.c(R.id.f40343bm5);
        WeImageView weImageView = (WeImageView) this.f186947d.c(R.id.sjm);
        if (weImageView != null) {
            weImageView.setRotation(180.0f);
            weImageView.setPadding(0, 0, 0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36457bh));
        }
        int i26 = p0() ? 5 : 10;
        if (z16 && (i17 = this.f187176g) >= 1) {
            int i27 = this.f187179m;
            if (!(i27 == 0 || this.f187181o - (this.f187180n + (i27 * 2)) < i17)) {
                i26 = 1;
            }
        }
        if (z16 && this.f187176g >= i26) {
            int i28 = ((j0) ((hx4.h) this.f186947d.f315255c.a(hx4.h.class))).j0() ? R.string.mdt : R.string.b2_;
            if (this.f187176g > 999) {
                this.f187175f.setText(String.format(this.f186947d.q().getString(i28), 999));
            } else {
                this.f187175f.setText(String.format(this.f186947d.q().getString(i28), Integer.valueOf(this.f187176g)));
            }
            if (((j0) ((hx4.h) this.f186947d.f315255c.a(hx4.h.class))).j0()) {
                iV8 = ((gu.t0) ((iu.i) bv4.n0.c(iu.i.class))).da();
                i16 = this.f187176g;
            } else if (((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187075r) {
                iV8 = nt0.n8.b().k().h(this.f186947d.v(), ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).o0());
                i16 = this.f187176g;
            } else {
                iV8 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).V8(this.f186947d.v());
                i16 = this.f187176g;
            }
            this.f187174e.setOnClickListener(new yc(this, iV8 - i16));
        } else {
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HistoryMsgTongueComponent", "[tryShowAtSomeoneTongueInner] no show tongue! msgId:%d, talker:%s", Long.valueOf(j16), this.f186947d.v());
                View view3 = this.f187174e;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneTongueInner", "(JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneTongueInner", "(JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f187177h = 0;
                return;
            }
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(this.f186947d.v(), j16);
            if (!i8VarCh.v2(nt0.w1.s()) && !i8VarCh.u2()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HistoryMsgTongueComponent", "[tryShowAtSomeoneTongueInner] no show tongue! msgId:%d, talker:%s", Long.valueOf(j16), this.f186947d.v());
                View view4 = this.f187174e;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneTongueInner", "(JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent", "tryShowAtSomeoneTongueInner", "(JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f187177h = 0;
                return;
            }
            this.f187174e.setOnClickListener(new zc(this, j16));
        }
        if (com.tencent.mm.storage.d3.a4(this.f186947d.v()) && this.f187176g <= this.f187179m) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HistoryMsgTongueComponent", "[showMsgTongue] has fold message cell", null);
            return;
        }
        this.f186947d.p().removeCallbacks(this.f187187u);
        com.tencent.mm.sdk.platformtools.q3 q3VarP = this.f186947d.p();
        bd bdVar = new bd(this, z16, j16);
        this.f187187u = bdVar;
        q3VarP.postDelayed(bdVar, 100L);
        this.f187184r = true;
    }

    public void s0() {
        if (this.f187182p != 1) {
            this.f187183q = true;
            return;
        }
        try {
            u0();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.HistoryMsgTongueComponent", th6, "tryShowTongue err", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u0() {
        /*
            Method dump skipped, instructions count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.cd.u0():void");
    }

    public void v0(int i16, boolean z16) {
        View view;
        TalkRoomPopupNav talkRoomPopupNav;
        int i17 = p0() ? 5 : 10;
        if ((z16 || this.f187176g >= i17) && (view = this.f187174e) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (i16 == -2) {
                this.f187178i = 1;
                layoutParams.gravity = 8388661;
                if (!((wi) ((hx4.x1) this.f186947d.f315255c.a(hx4.x1.class))).o0()) {
                    layoutParams.setMargins(0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36677hf), 0, 0);
                }
            } else if (i16 == 0) {
                this.f187178i = 1;
                layoutParams.gravity = 8388661;
                layoutParams.setMargins(0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36677hf), 0, 0);
            } else if (i16 == 1) {
                this.f187178i = 1;
                layoutParams.gravity = 8388661;
                wi wiVar = (wi) ((hx4.x1) this.f186947d.f315255c.a(hx4.x1.class));
                int height = (!wiVar.o0() || (talkRoomPopupNav = wiVar.f188312f) == null) ? 0 : talkRoomPopupNav.getHeight();
                if (height < 0 || height <= 0) {
                    height = 0;
                }
                layoutParams.setMargins(0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36677hf) + height, 0, 0);
            } else if (i16 == 3) {
                this.f187178i = 1;
                layoutParams.gravity = 8388661;
                layoutParams.setMargins(0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36677hf) * 3, 0, 0);
            } else if (i16 == 4) {
                this.f187178i = 1;
                layoutParams.gravity = 8388661;
                layoutParams.setMargins(0, this.f186947d.q().getDimensionPixelSize(R.dimen.f36677hf) + this.f186947d.q().getDimensionPixelSize(R.dimen.f36537dh), 0, 0);
            } else if (i16 != 5) {
                this.f187178i = 0;
            } else {
                this.f187178i = 2;
                layoutParams.gravity = 8388693;
                View view2 = ((nf) ((hx4.f1) this.f186947d.f315255c.a(hx4.f1.class))).f187844e;
                layoutParams.setMargins(0, 0, 0, this.f186947d.q().getDimensionPixelSize(view2 != null && view2.getVisibility() == 0 ? R.dimen.f36477bx : R.dimen.f36532dd));
            }
            this.f187174e.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(this, Looper.getMainLooper());
    }
}
