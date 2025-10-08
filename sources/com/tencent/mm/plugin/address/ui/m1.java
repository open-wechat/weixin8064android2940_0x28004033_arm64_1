package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class m1 extends r05.d {
    public static final RcptItem G = new RcptItem("\u6682\u4e0d\u9009\u62e9", "000000000", "000000");
    public static final RcptItem H = new RcptItem("\u81ea\u52a8\u5b9a\u4f4d", "000000000", "000000");
    public final oh5.g A;
    public RcptItem B;
    public int C;
    public List D;
    public ru0.c E;
    public o20.e F;

    /* renamed from: r */
    public final di5.l f70209r;

    /* renamed from: s */
    public final int f70210s;

    /* renamed from: t */
    public final o01.f0 f70211t;

    /* renamed from: u */
    public final boolean f70212u;

    /* renamed from: v */
    public final di5.l f70213v;

    /* renamed from: w */
    public final oh5.g f70214w;

    /* renamed from: x */
    public final oh5.g f70215x;

    /* renamed from: y */
    public final oh5.g f70216y;

    /* renamed from: z */
    public final oh5.g f70217z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Context activity, String initAddress, di5.l callback, int i16, o01.f0 addrMgr, boolean z16, di5.l lVar) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(initAddress, "initAddress");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(addrMgr, "addrMgr");
        this.f70209r = callback;
        this.f70210s = i16;
        this.f70211t = addrMgr;
        this.f70212u = z16;
        this.f70213v = lVar;
        this.f70214w = oh5.h.a(new k1(this));
        this.f70215x = oh5.h.a(new h1(this));
        this.f70216y = oh5.h.a(new j1(this));
        this.f70217z = oh5.h.a(new i1(this));
        this.A = oh5.h.a(new g1(this));
        this.C = 1;
        this.C = Math.min(1, i16);
        this.D = new ArrayList();
        List listE = new wk5.t("\\s+").e(initAddress, 0);
        if (listE.size() >= 3) {
            RcptItem rcptItemH = addrMgr.h((String) listE.get(0), (String) listE.get(1), (String) listE.get(2), listE.size() == 3 ? null : (String) listE.get(3));
            this.B = rcptItemH;
            if (rcptItemH != null) {
                this.D.add(rcptItemH);
                RcptItem rcptItem = this.B;
                Integer numValueOf = rcptItem != null ? Integer.valueOf(rcptItem.f70010h) : null;
                kotlin.jvm.internal.o.d(numValueOf);
                RcptItem rcptItemC = addrMgr.c(numValueOf.intValue());
                while (rcptItemC != null) {
                    this.D.add(0, rcptItemC);
                    rcptItemC = this.f70211t.c(rcptItemC.f70010h);
                }
                o01.f0 f0Var = this.f70211t;
                RcptItem rcptItem2 = this.B;
                if (((ArrayList) f0Var.e(rcptItem2 != null ? rcptItem2.f70007e : null)).size() == 0) {
                    this.C = Math.min(this.D.size(), this.f70210s);
                } else {
                    this.C = Math.min(this.D.size() + 1, this.f70210s);
                }
            }
        }
    }

    @Override // r05.d
    public void B() {
        o20.g gVar = (o20.g) bv4.n0.c(o20.g.class);
        ((n20.e) gVar).getClass();
        ru0.p.d().k(this.E);
        ((ru0.g) ((n20.e) gVar).aa()).c(this.F);
        super.B();
    }

    public final CustomViewPager C() {
        return (CustomViewPager) ((oh5.n) this.f70214w).getValue();
    }

    @Override // r05.d, android.app.Dialog
    public void show() {
        super.show();
        oj.h0(getWindow());
        Window window = getWindow();
        ViewGroup viewGroup = null;
        View decorView = window != null ? window.getDecorView() : null;
        ViewGroup viewGroup2 = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount) {
                    break;
                }
                View childAt = viewGroup2.getChildAt(i16);
                if (!kotlin.jvm.internal.o.b("android:status:background", childAt.getTransitionName()) && !kotlin.jvm.internal.o.b("android:navigation:background", childAt.getTransitionName())) {
                    viewGroup = childAt;
                    break;
                }
                i16++;
            }
            if (viewGroup != null) {
                viewGroup2 = viewGroup;
            }
            viewGroup2.setOnApplyWindowInsetsListener(new l1(this));
        }
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cjh, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // r05.d
    public void z() throws Resources.NotFoundException {
        View viewFindViewById;
        super.z();
        View view = this.f341335i;
        if (view != null && (viewFindViewById = view.findViewById(R.id.bz2)) != null) {
            viewFindViewById.setOnClickListener(new x0(this));
        }
        CustomViewPager customViewPagerC = C();
        if (customViewPagerC != null) {
            customViewPagerC.setOnPageChangeListener(new y0(this));
        }
        TextView[] textViewArr = {(TextView) ((oh5.n) this.f70215x).getValue(), (TextView) ((oh5.n) this.f70216y).getValue(), (TextView) ((oh5.n) this.f70217z).getValue(), (TextView) ((oh5.n) this.A).getValue()};
        int i16 = 0;
        int i17 = 0;
        while (i16 < 4) {
            TextView textView = textViewArr[i16];
            int i18 = i17 + 1;
            if (textView != null) {
                textView.setOnClickListener(new z0(this, i17));
            }
            i16++;
            i17 = i18;
        }
        HashMap map = new HashMap();
        CustomViewPager customViewPagerC2 = C();
        if (customViewPagerC2 != null) {
            customViewPagerC2.setAdapter(new c1(this, map, getContext()));
        }
        CustomViewPager customViewPagerC3 = C();
        if (customViewPagerC3 != null) {
            customViewPagerC3.setCurrentItem(this.C - 1, false);
        }
        TextView textView2 = (TextView) findViewById(R.id.gqx);
        if (textView2 != null) {
            if (!this.f70212u) {
                Object parent = textView2.getParent();
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
                View view2 = (View) parent;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/SelectAddressDialog", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/address/ui/SelectAddressDialog", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                Context context = getContext();
                ((g70.f) jVar).getClass();
                if (pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", true)) {
                    if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439612w)) {
                        o20.g gVar = (o20.g) bv4.n0.c(o20.g.class);
                        this.F = new e1(this, textView2);
                        this.E = new f1(gVar, this, textView2);
                        ((n20.e) gVar).getClass();
                        ru0.p.d().h(this.E, false);
                        return;
                    }
                    Object parent2 = textView2.getParent();
                    kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.View");
                    View view3 = (View) parent2;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/address/ui/SelectAddressDialog", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/address/ui/SelectAddressDialog", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
            }
            Object parent3 = textView2.getParent();
            kotlin.jvm.internal.o.e(parent3, "null cannot be cast to non-null type android.view.View");
            View view4 = (View) parent3;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/address/ui/SelectAddressDialog", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/address/ui/SelectAddressDialog", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
