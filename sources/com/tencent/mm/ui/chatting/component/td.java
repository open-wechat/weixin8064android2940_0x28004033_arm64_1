package com.tencent.mm.ui.chatting.component;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.em3;
import wq4.fm3;

@ym.c(exportInterface = hx4.v0.class)
/* loaded from: classes10.dex */
public class td extends a implements ym.e, hx4.v0 {

    /* renamed from: e */
    public final HashSet f188132e = new HashSet();

    /* renamed from: f */
    public final HashSet f188133f = new HashSet();

    /* renamed from: g */
    public boolean f188134g = false;

    /* renamed from: h */
    public Rect f188135h = new Rect();

    /* renamed from: i */
    public boolean f188136i = false;

    /* renamed from: m */
    public boolean f188137m = false;

    /* renamed from: n */
    public boolean f188138n = false;

    /* renamed from: o */
    public boolean f188139o = false;

    /* renamed from: p */
    public boolean f188140p = false;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        this.f188136i = false;
        if (nt0.b2.J(this.f186947d.v())) {
            return;
        }
        ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).Ta(this.f186947d.v());
        j0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        if (!nt0.b2.J(this.f186947d.v())) {
            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).Ta(this.f186947d.v());
        }
        l0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (!nt0.b2.J(this.f186947d.v())) {
            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).Ta(this.f186947d.v());
        }
        l0();
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (nt0.b2.J(this.f186947d.v())) {
            return;
        }
        if (i16 == 0) {
            j0();
        }
        this.f188134g = i16 != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i0(int r17, wq4.em3 r18, com.tencent.mm.ui.chatting.viewitems.f4 r19, int r20) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.td.i0(int, wq4.em3, com.tencent.mm.ui.chatting.viewitems.f4, int):void");
    }

    public final void j0() {
        int iN = this.f186947d.n();
        for (int iJ = this.f186947d.j(); iJ < iN + 1; iJ++) {
            View viewD = this.f186947d.o().D(iJ, 0);
            if (viewD != null && (viewD.getTag() instanceof com.tencent.mm.ui.chatting.viewitems.f4)) {
                com.tencent.mm.ui.chatting.viewitems.f4 f4Var = (com.tencent.mm.ui.chatting.viewitems.f4) viewD.getTag();
                if (f4Var.f191004y != null && !com.tencent.mm.sdk.platformtools.x8.K0(f4Var.A) && f4Var.F) {
                    em3 em3Var = new em3();
                    em3Var.f398297e = f4Var.C;
                    fm3 fm3Var = new fm3();
                    em3Var.f398299g = fm3Var;
                    fm3Var.f399183w = f4Var.A;
                    fm3Var.A = f4Var.B;
                    i0(0, em3Var, f4Var, 0);
                }
                if (f4Var.H != null && !com.tencent.mm.sdk.platformtools.x8.K0(f4Var.G) && f4Var.L) {
                    em3 em3Var2 = new em3();
                    em3Var2.f398297e = f4Var.C;
                    fm3 fm3Var2 = new fm3();
                    em3Var2.f398299g = fm3Var2;
                    fm3Var2.E = f4Var.G;
                    i0(9, em3Var2, f4Var, 0);
                }
            }
        }
    }

    public boolean k0(int i16, long j16) {
        HashSet hashSet = i16 == 9 ? this.f188133f : this.f188132e;
        if (hashSet == null || hashSet.size() <= 0) {
            return false;
        }
        return hashSet.contains(Long.valueOf(j16));
    }

    public final void l0() {
        HashSet hashSet = this.f188132e;
        if (hashSet != null) {
            hashSet.clear();
        }
        HashSet hashSet2 = this.f188133f;
        if (hashSet2 != null) {
            hashSet2.clear();
        }
        if (this.f186947d.o() == null) {
            return;
        }
        int childCount = this.f186947d.o().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = this.f186947d.o().getChildAt(i16);
            if (childAt != null && (childAt.getTag() instanceof com.tencent.mm.ui.chatting.viewitems.f4)) {
                com.tencent.mm.ui.chatting.viewitems.f4 f4Var = (com.tencent.mm.ui.chatting.viewitems.f4) childAt.getTag();
                if (f4Var.f191004y != null && !com.tencent.mm.sdk.platformtools.x8.K0(f4Var.A) && f4Var.F) {
                    f4Var.f191003x.n();
                    View view = f4Var.f191004y;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/LuckyMoneyComponent", "releasePagView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/component/LuckyMoneyComponent", "releasePagView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (f4Var.E) {
                        f4Var.f191003x.setProgress(0.0d);
                        f4Var.f191005z.setVisibility(8);
                    } else {
                        f4Var.f191005z.setVisibility(0);
                    }
                }
                if (f4Var.H != null && !com.tencent.mm.sdk.platformtools.x8.K0(f4Var.G) && f4Var.L) {
                    f4Var.f190980J.n();
                    f4Var.H.setVisibility(8);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f188136i = true;
        this.f188137m = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_lucky_money_dynamic_bubble_close_switch, false);
        this.f188138n = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_dynamic_atmosphere_bubble_close_switch, false);
        this.f188139o = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_dynamic_atmosphere_bubble_clip_close_switch, false);
        this.f188140p = ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).sa();
    }
}
