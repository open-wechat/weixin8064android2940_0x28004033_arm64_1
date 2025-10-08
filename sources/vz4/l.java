package vz4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.zi;

/* loaded from: classes7.dex */
public class l extends com.tencent.mm.ui.chatting.viewitems.a0 implements tz4.a {

    /* renamed from: t, reason: collision with root package name */
    public static final c f387696t = new c(null);

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387697s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzk);
        b bVar = new b();
        bVar.a(ziVar, false);
        ziVar.setTag(bVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K(android.view.MenuItem r13, nx4.c r14, com.tencent.mm.storage.i8 r15) {
        /*
            r12 = this;
            r0 = 0
            if (r15 == 0) goto Lcb
            if (r13 == 0) goto Lcb
            if (r14 != 0) goto L9
            goto Lcb
        L9:
            int r13 = r13.getItemId()
            r1 = 111(0x6f, float:1.56E-43)
            if (r13 == r1) goto L3f
            r1 = 114(0x72, float:1.6E-43)
            if (r13 == r1) goto L17
            goto Lcb
        L17:
            java.lang.String r13 = r15.j()
            if (r13 != 0) goto L1e
            return r0
        L1e:
            rn0.q r13 = rn0.q.u(r13)
            if (r13 == 0) goto Lcb
            boolean r13 = r14.B()
            java.lang.String r1 = r15.j()
            int r2 = r15.J0()
            java.lang.String r13 = nt0.g9.l(r13, r1, r2)
            android.app.Activity r14 = r14.g()
            r1 = 256(0x100, float:3.59E-43)
            com.tencent.mm.ui.chatting.ac.b(r15, r13, r14, r1)
            goto Lcb
        L3f:
            boolean r13 = com.tencent.mm.ui.chatting.q9.a(r15)
            r1 = 0
            java.lang.String r2 = ""
            if (r13 != 0) goto L66
            android.app.Activity r13 = r14.g()
            android.app.Activity r15 = r14.g()
            r3 = 2131761037(0x7f10178d, float:1.9153111E38)
            java.lang.String r15 = r15.getString(r3)
            android.app.Activity r14 = r14.g()
            r3 = 2131780762(0x7f10649a, float:1.9193118E38)
            java.lang.String r14 = r14.getString(r3)
            tw4.e1.x(r13, r15, r2, r14, r1)
            return r0
        L66:
            int r13 = nt0.s9.f314453a
            java.lang.String r13 = r15.G
            boolean r13 = com.tencent.mm.sdk.platformtools.x8.K0(r13)
            if (r13 != 0) goto L89
            java.lang.String r13 = r15.G
            java.lang.String r3 = "msgsource"
            java.util.Map r13 = com.tencent.mm.sdk.platformtools.da.c(r13, r3, r1)
            if (r13 == 0) goto L89
            java.lang.String r3 = ".msgsource.sec_msg_node.share-tip-url"
            java.lang.Object r13 = r13.get(r3)
            java.lang.String r13 = (java.lang.String) r13
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r13)
            if (r3 != 0) goto L89
            goto L8a
        L89:
            r13 = r2
        L8a:
            if (r13 != 0) goto L8d
            goto L8e
        L8d:
            r2 = r13
        L8e:
            boolean r13 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r13 == 0) goto L9d
            java.lang.String r13 = r12.w(r14, r15)
            r2 = -1
            com.tencent.mm.ui.chatting.viewitems.x1.d(r14, r15, r13, r2, r1)
            goto Lcb
        L9d:
            com.tencent.mm.plugin.report.service.g0 r13 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            r3 = 17509(0x4465, float:2.4535E-41)
            r13.c(r3, r1)
            android.app.Activity r4 = r14.g()
            r5 = 2131775120(0x7f104e90, float:1.9181675E38)
            r6 = 2131775122(0x7f104e92, float:1.918168E38)
            r7 = 2131756347(0x7f10053b, float:1.9143599E38)
            r8 = 2131758570(0x7f100dea, float:1.9148108E38)
            r9 = 1
            vz4.j r10 = new vz4.j
            r10.<init>(r2, r14)
            vz4.k r11 = new vz4.k
            r11.<init>(r14, r15, r12, r2)
            tw4.e1.k(r4, r5, r6, r7, r8, r9, r10, r11)
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.l.K(android.view.MenuItem, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(tw4.g4 r22, android.view.View r23, android.view.ContextMenu.ContextMenuInfo r24, com.tencent.mm.storage.i8 r25) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.l.M(tw4.g4, android.view.View, android.view.ContextMenu$ContextMenuInfo, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return f387696t.a(cVar, msg);
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c ui6, i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new a(ui6, msg);
    }

    @Override // tz4.a
    public void d(nx4.c ui6, i8 msg, String str, tz4.w0 uiBlock) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlock, "uiBlock");
        this.f387697s = ui6;
        uiBlock.c(new d(ui6, msg));
        String strX1 = msg.X1();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        rn0.q qVarU = rn0.q.u(strX1);
        h0Var.f292782d = qVarU;
        if (qVarU != null) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            Object obj = h0Var.f292782d;
            String str2 = ((rn0.q) obj).f347415d;
            int i16 = ((rn0.q) obj).F;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str2, i16);
            z.a(b0.f387603a, msg, (rn0.q) h0Var.f292782d, null);
            if (mVarH != null) {
                n(ui6, (rn0.q) h0Var.f292782d, msg);
            }
            if (pz4.x0.c((rn0.q) h0Var.f292782d)) {
                uiBlock.c(new e(h0Var, ui6, msg));
            } else {
                uiBlock.c(f.f387653d);
            }
            uiBlock.c(g.f387659d);
        }
        ju0.h hVarC = f0.c(msg, ui6);
        hVarC.f284201y = new h(ui6, msg);
        hVarC.f284202z = q(ui6);
        hx4.w wVar = (hx4.w) ui6.f315255c.a(hx4.w.class);
        hVarC.A = wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null;
        uiBlock.c(new i(hVarC, msg, ui6));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public d8 g(i8 i8Var, Context context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        return new a0(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        b bVar = g0Var instanceof b ? (b) g0Var : null;
        if (bVar != null) {
            d(ui6, msg, str, new tz4.w0(new tz4.s0(bVar)));
        }
    }
}
