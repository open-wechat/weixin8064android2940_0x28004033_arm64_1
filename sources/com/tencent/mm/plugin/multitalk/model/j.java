package com.tencent.mm.plugin.multitalk.model;

import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import k83.a5;

/* loaded from: classes13.dex */
public final class j implements b0, View.OnClickListener {

    /* renamed from: d */
    public RecyclerView f141202d;

    /* renamed from: e */
    public FrameLayout f141203e;

    /* renamed from: f */
    public RelativeLayout f141204f;

    /* renamed from: g */
    public k f141205g;

    /* renamed from: h */
    public k83.j f141206h;

    /* renamed from: i */
    public k83.d f141207i;

    /* renamed from: n */
    public c0 f141209n;

    /* renamed from: p */
    public boolean f141211p;

    /* renamed from: r */
    public p3 f141213r;

    /* renamed from: s */
    public final Map f141214s;

    /* renamed from: t */
    public boolean f141215t;

    /* renamed from: m */
    public final ArrayMap f141208m = new ArrayMap();

    /* renamed from: o */
    public String f141210o = "";

    /* renamed from: q */
    public final boolean f141212q = r83.j.h();

    public j() {
        p3 p3VarQ = e3.sa().q();
        kotlin.jvm.internal.o.f(p3VarQ, "getVideoDataMuxer(...)");
        this.f141213r = p3VarQ;
        this.f141214s = ph5.c1.j(new oh5.l(0, new b(this)), new oh5.l(1, new g(this)), new oh5.l(2, new f(this)), new oh5.l(3, new e(this)), new oh5.l(4, new d(this)));
        this.f141215t = true;
    }

    public static final void b(j jVar) {
        MultitalkFrameView multitalkFrameView;
        jVar.getClass();
        r83.g gVar = r83.g.f343355a;
        r83.g.f343376v.a();
        FrameLayout frameLayout = jVar.f141203e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        RecyclerView recyclerView = jVar.f141202d;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        k kVar = jVar.f141205g;
        if (kVar != null) {
            k.a(kVar, "", false, 2, null);
            ((a5) kVar).m();
        }
        k83.j jVar2 = jVar.f141206h;
        if (jVar2 == null || (multitalkFrameView = jVar2.f287450d) == null) {
            return;
        }
        String f141535m = multitalkFrameView.getF141535m();
        if (f141535m != null) {
            if ((kotlin.jvm.internal.o.b(f141535m, nt0.w1.s()) ^ true ? f141535m : null) != null) {
                e3.sa().getClass();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN).putInt(-1);
                i4 i4Var = i4.INSTANCE;
                byte[] bArrArray = byteBufferAllocate.array();
                i4Var.getClass();
                com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(22, bArrArray, 4);
            }
        }
        multitalkFrameView.d();
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public a0 c(String wxUserName) {
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        k83.j jVarG = g(wxUserName);
        if (jVarG == null) {
            return null;
        }
        if (!(jVarG.getAdapterPosition() >= 0)) {
            jVarG = null;
        }
        if (jVarG != null) {
            return jVarG.f287450d;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public void d() {
        if (!this.f141211p) {
            k83.j jVar = this.f141206h;
            boolean z16 = false;
            if (jVar != null && jVar.f287468y == 1) {
                z16 = true;
            }
            if (!z16) {
                return;
            }
        }
        ah0.v.V(new i(this));
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public a0 e(int i16) {
        k83.j jVar = this.f141206h;
        if (jVar == null) {
            return null;
        }
        boolean z16 = false;
        if (1 <= i16 && i16 < 6) {
            z16 = true;
        }
        if (z16) {
            ah0.v.V(new h(i16, jVar));
        }
        return jVar.f287450d;
    }

    public final void f() {
        k83.j jVar;
        MultitalkFrameView multitalkFrameView;
        String f141535m;
        FrameLayout frameLayout = this.f141203e;
        boolean z16 = false;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16 || (jVar = this.f141206h) == null || (multitalkFrameView = jVar.f287450d) == null || (f141535m = multitalkFrameView.getF141535m()) == null) {
            return;
        }
        int iC = e3.sa().o().c(f141535m);
        if (iC == 100 || iC == 104) {
            i();
        } else {
            l(f141535m, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final k83.j g(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "wxUserName"
            kotlin.jvm.internal.o.g(r6, r0)
            k83.d r0 = r5.f141207i
            r1 = 0
            if (r0 == 0) goto L44
            java.util.concurrent.CopyOnWriteArrayList r2 = r0.f287332e
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()
            r4 = r3
            s73.c r4 = (s73.c) r4
            if (r4 == 0) goto L27
            com.tencent.mm.modeltalkroom.MultiTalkGroupMember r4 = r4.f353541a
            if (r4 == 0) goto L27
            java.lang.String r4 = r4.f67488d
            goto L28
        L27:
            r4 = r1
        L28:
            boolean r4 = kotlin.jvm.internal.o.b(r4, r6)
            if (r4 == 0) goto L11
            goto L30
        L2f:
            r3 = r1
        L30:
            s73.c r3 = (s73.c) r3
            if (r3 == 0) goto L37
            int r6 = r3.f353543c
            goto L38
        L37:
            r6 = -1
        L38:
            int r0 = r0.f287338n
            int r6 = r6 + r0
            androidx.recyclerview.widget.RecyclerView r0 = r5.f141202d
            if (r0 == 0) goto L44
            android.view.View r6 = r0.getChildAt(r6)
            goto L45
        L44:
            r6 = r1
        L45:
            if (r6 == 0) goto L58
            androidx.recyclerview.widget.RecyclerView r0 = r5.f141202d
            if (r0 == 0) goto L50
            androidx.recyclerview.widget.h3 r6 = r0.v0(r6)
            goto L51
        L50:
            r6 = r1
        L51:
            boolean r0 = r6 instanceof k83.j
            if (r0 == 0) goto L58
            k83.j r6 = (k83.j) r6
            r1 = r6
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.j.g(java.lang.String):k83.j");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.multitalk.model.p3 h() {
        /*
            r2 = this;
            com.tencent.mm.plugin.multitalk.model.v0 r0 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            com.tencent.mm.plugin.multitalk.model.p3 r0 = r0.q()
            java.lang.String r1 = "getVideoDataMuxer(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            r2.f141213r = r0
            java.util.ArrayList r0 = r0.f141266a
            if (r0 == 0) goto L1b
            boolean r0 = r0.contains(r2)
            r1 = 1
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r1 != 0) goto L23
            com.tencent.mm.plugin.multitalk.model.p3 r0 = r2.f141213r
            r0.e(r2)
        L23:
            com.tencent.mm.plugin.multitalk.model.p3 r0 = r2.f141213r
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.j.h():com.tencent.mm.plugin.multitalk.model.p3");
    }

    public final void i() {
        r83.g gVar = r83.g.f343355a;
        r83.g.f343375u.a();
        RecyclerView recyclerView = this.f141202d;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        k kVar = this.f141205g;
        if (kVar != null) {
            a5 a5Var = (a5) kVar;
            a5Var.w(Boolean.FALSE);
            a5Var.t(e3.sa().f141370t, false);
        }
        k kVar2 = this.f141205g;
        if (kVar2 != null) {
            k.a(kVar2, "", false, 2, null);
        }
        k83.j jVar = this.f141206h;
        if (jVar != null) {
            MultitalkFrameView multitalkFrameView = jVar.f287450d;
            if (multitalkFrameView != null) {
                multitalkFrameView.d();
            }
            jVar.i(true);
            jVar.h();
        }
        FrameLayout frameLayout = this.f141203e;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            k kVar3 = this.f141205g;
            if (kVar3 != null) {
                a5 a5Var2 = (a5) kVar3;
                int[] iArr = {a5Var2.B, a5Var2.C};
                layoutParams2.topMargin = iArr[1] - iArr[0];
            }
            frameLayout.setLayoutParams(layoutParams2);
            frameLayout.setVisibility(8);
        }
        k kVar4 = this.f141205g;
        if (kVar4 != null) {
            ((a5) kVar4).g();
        }
        k kVar5 = this.f141205g;
        if (kVar5 != null) {
            ((a5) kVar5).s();
        }
        this.f141215t = true;
        e3.sa().getClass();
    }

    public final boolean j() {
        MultitalkFrameView multitalkFrameView;
        FrameLayout frameLayout = this.f141203e;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            k83.j jVar = this.f141206h;
            if ((jVar == null || (multitalkFrameView = jVar.f287450d) == null) ? false : multitalkFrameView.j()) {
                return true;
            }
        }
        return false;
    }

    public final void k(RecyclerView talkingAvatarContainer, FrameLayout talkingBigAvatarLayout, MultiTalkMainUI mainUI, k uiCallback) {
        kotlin.jvm.internal.o.g(talkingAvatarContainer, "talkingAvatarContainer");
        kotlin.jvm.internal.o.g(talkingBigAvatarLayout, "talkingBigAvatarLayout");
        kotlin.jvm.internal.o.g(mainUI, "mainUI");
        kotlin.jvm.internal.o.g(uiCallback, "uiCallback");
        if (this.f141212q) {
            return;
        }
        this.f141205g = uiCallback;
        this.f141202d = talkingAvatarContainer;
        this.f141203e = talkingBigAvatarLayout;
        androidx.recyclerview.widget.c2 adapter = talkingAvatarContainer.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.multitalk.ui.widget.AvatarLayoutAdapter");
        this.f141207i = (k83.d) adapter;
        View viewInflate = LayoutInflater.from(mainUI).inflate(R.layout.bvq, (ViewGroup) talkingBigAvatarLayout, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        k83.j jVar = new k83.j(relativeLayout);
        MultitalkFrameView multitalkFrameView = (MultitalkFrameView) relativeLayout.findViewById(R.id.nyi);
        jVar.f287450d = multitalkFrameView;
        if (multitalkFrameView != null) {
            multitalkFrameView.setIndex(0);
        }
        MultitalkFrameView multitalkFrameView2 = jVar.f287450d;
        if (multitalkFrameView2 != null) {
            multitalkFrameView2.setOnClickListener(this);
        }
        jVar.f287451e = relativeLayout.findViewById(R.id.jcb);
        View viewFindViewById = relativeLayout.findViewById(R.id.p5h);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        jVar.f287452f = (ImageView) viewFindViewById;
        View viewFindViewById2 = relativeLayout.findViewById(R.id.jxj);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        jVar.f287453g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = relativeLayout.findViewById(R.id.ntr);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        View viewFindViewById4 = relativeLayout.findViewById(R.id.im6);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        jVar.f287455i = (ImageView) viewFindViewById4;
        relativeLayout.setTag(jVar);
        this.f141204f = relativeLayout;
        Object tag = relativeLayout.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.multitalk.ui.widget.AvatarLayoutHolder");
        this.f141206h = (k83.j) tag;
        talkingBigAvatarLayout.addView(this.f141204f);
        RelativeLayout relativeLayout2 = this.f141204f;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        talkingBigAvatarLayout.setVisibility(8);
        this.f141209n = new a(this);
        e3.sa().o().f141226a = this.f141209n;
        h();
    }

    public final synchronized void l(String wxUserName, int i16) {
        c0 c0Var;
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        int iC = e3.sa().o().c(wxUserName);
        int i17 = (i16 == 1 && (iC == 101 || iC == 102)) ? 3 : i16;
        com.tencent.mm.sdk.platformtools.m2.o("AvatarViewManager", wxUserName + " to state " + i17, new Object[0]);
        di5.l lVar = (di5.l) this.f141214s.get(Integer.valueOf(i17));
        if (lVar != null) {
            lVar.invoke(wxUserName);
        }
        if (i16 == 1 && iC == 102 && (c0Var = this.f141209n) != null) {
            ((a) c0Var).a(wxUserName);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/model/AvatarViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = false;
        if (!j()) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView");
            MultitalkFrameView multitalkFrameView = (MultitalkFrameView) view;
            if (multitalkFrameView.getF141535m() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("AvatarViewManager", "videoview get null username", null);
                ie0.a.h(this, "com/tencent/mm/plugin/multitalk/model/AvatarViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            FrameLayout frameLayout = this.f141203e;
            if (frameLayout != null && frameLayout.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                if (multitalkFrameView.j()) {
                    l(multitalkFrameView.getF141535m(), 3);
                    k kVar = this.f141205g;
                    if (kVar != null) {
                        ((a5) kVar).g();
                    }
                } else {
                    l(multitalkFrameView.getF141535m(), 1);
                    k kVar2 = this.f141205g;
                    if (kVar2 != null) {
                        ((a5) kVar2).g();
                    }
                }
            } else if (multitalkFrameView.j()) {
                l(multitalkFrameView.getF141535m(), 4);
                u0.f141341g++;
                k kVar3 = this.f141205g;
                if (kVar3 != null) {
                    a5 a5Var = (a5) kVar3;
                    o83.a aVar = new o83.a(a5Var.f287289d);
                    a5Var.S = aVar;
                    RelativeLayout rootView = a5Var.R;
                    kotlin.jvm.internal.o.g(rootView, "rootView");
                    rootView.removeAllViews();
                    m83.b0 b0Var = aVar.f317321f;
                    if (b0Var != null) {
                        b0Var.e(rootView);
                    }
                }
            } else {
                l(multitalkFrameView.getF141535m(), 2);
                k kVar4 = this.f141205g;
                if (kVar4 != null) {
                    ((a5) kVar4).g();
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/model/AvatarViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (this.f141215t) {
            k kVar5 = this.f141205g;
            if (kVar5 != null) {
                a5 a5Var2 = (a5) kVar5;
                if (a5Var2.M) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation2.setDuration(150L);
                    alphaAnimation.setDuration(150L);
                    a5Var2.M = false;
                    a5Var2.f287295m.setAnimation(alphaAnimation2);
                    View view2 = a5Var2.f287295m;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    a5Var2.f287290e.setAnimation(alphaAnimation2);
                    View view3 = a5Var2.f287290e;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(4);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    CollapseView collapseView = a5Var2.H;
                    collapseView.setAnimation(alphaAnimation);
                    collapseView.setVisibility(4);
                    View view4 = a5Var2.f287303u;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(4);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view5 = a5Var2.f287304v;
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            this.f141215t = false;
        } else {
            k kVar6 = this.f141205g;
            if (kVar6 != null) {
                ((a5) kVar6).s();
            }
            this.f141215t = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/model/AvatarViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
