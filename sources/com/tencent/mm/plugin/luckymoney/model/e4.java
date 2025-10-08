package com.tencent.mm.plugin.luckymoney.model;

import android.content.Context;
import com.tencent.mm.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes10.dex */
public class e4 implements com.tencent.mm.modelbase.u0, w95.e {

    /* renamed from: d, reason: collision with root package name */
    public Context f136582d;

    /* renamed from: e, reason: collision with root package name */
    public w95.f f136583e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f136584f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f136585g = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f136586h = null;

    /* renamed from: i, reason: collision with root package name */
    public final Set f136587i = new HashSet();

    public e4(Context context, w95.f fVar) {
        this.f136583e = null;
        this.f136582d = context;
        this.f136583e = fVar;
    }

    @Override // w95.e
    public void a(com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        if (n1Var != null && (n1Var instanceof com.tencent.mm.wallet_core.model.d1)) {
            ((com.tencent.mm.wallet_core.model.d1) n1Var).setProcessName(null);
        }
        this.f136584f.add(n1Var);
        if (z16 && ((r3Var = this.f136586h) == null || !r3Var.isShowing())) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f136586h;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            Context context = this.f136582d;
            this.f136586h = tw4.e1.P(context, null, context.getString(R.string.ggc), true, false, new c4(this));
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(n1Var);
    }

    @Override // w95.e
    public void b() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f136586h;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f136586h.dismiss();
    }

    public void c(int i16) {
        ((HashSet) this.f136587i).add(Integer.valueOf(i16));
        rg0.j1.i();
        rg0.j1.n().f345592b.a(i16, this);
    }

    public void d(com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        if (n1Var != null && (n1Var instanceof com.tencent.mm.wallet_core.model.d1)) {
            ((com.tencent.mm.wallet_core.model.d1) n1Var).setProcessName(null);
        }
        this.f136585g.add(n1Var);
        if (z16 && ((r3Var = this.f136586h) == null || !r3Var.isShowing())) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f136586h;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            Context context = this.f136582d;
            this.f136586h = tw4.e1.O(context, null, 3, context.getString(R.string.ggc), true, true, new d4(this));
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(n1Var);
    }

    public void e() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f136586h;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f136586h = null;
        }
        HashSet hashSet = this.f136584f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) it.next();
            rg0.j1.i();
            rg0.j1.n().f345592b.d(n1Var);
        }
        HashSet hashSet2 = this.f136585g;
        Iterator it5 = hashSet2.iterator();
        while (it5.hasNext()) {
            com.tencent.mm.modelbase.n1 n1Var2 = (com.tencent.mm.modelbase.n1) it5.next();
            rg0.j1.i();
            rg0.j1.n().f345592b.d(n1Var2);
        }
        hashSet.clear();
        hashSet2.clear();
    }

    public void f(int i16) {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(i16, this);
        Set set = this.f136587i;
        ((HashSet) set).remove(Integer.valueOf(i16));
        if (((HashSet) set).isEmpty()) {
            e();
            this.f136583e = null;
            this.f136582d = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            r9 = this;
            java.util.HashSet r0 = r9.f136585g
            boolean r1 = r0.contains(r13)
            r2 = 1
            java.util.HashSet r3 = r9.f136584f
            r4 = 0
            if (r1 == 0) goto L11
            r0.remove(r13)
        Lf:
            r1 = r2
            goto L1c
        L11:
            boolean r1 = r3.contains(r13)
            if (r1 == 0) goto L1b
            r3.remove(r13)
            goto Lf
        L1b:
            r1 = r4
        L1c:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L34
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L34
            com.tencent.mm.ui.widget.dialog.r3 r0 = r9.f136586h
            if (r0 == 0) goto L32
            r0.dismiss()
            r0 = 0
            r9.f136586h = r0
        L32:
            r8 = r2
            goto L35
        L34:
            r8 = r4
        L35:
            if (r1 == 0) goto L42
            w95.f r3 = r9.f136583e
            if (r3 == 0) goto L42
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r3.onSceneEnd(r4, r5, r6, r7, r8)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.e4.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
