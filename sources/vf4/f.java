package vf4;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class f extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bankcard f381414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f381415e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Bankcard bankcard) {
        super(false);
        this.f381415e = iVar;
        this.f381414d = bankcard;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    @Override // com.tencent.mm.wallet_core.ui.z1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRealClick(android.view.View r9) throws java.lang.Throwable {
        /*
            r8 = this;
            com.tencent.mm.plugin.wallet_core.model.Bankcard r0 = r8.f381414d
            java.lang.String r1 = r0.field_bindSerial
            vf4.i r1 = r8.f381415e
            java.util.List r2 = r1.f381422h
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r3 = r2.hasNext()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r2.next()
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierBankcardItemLayout r3 = (com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierBankcardItemLayout) r3
            if (r3 != r9) goto L24
            android.widget.RadioButton r3 = r3.f170154g
            r3.setChecked(r4)
            goto Le
        L24:
            android.widget.RadioButton r3 = r3.f170154g
            r3.setChecked(r5)
            goto Le
        L2a:
            r1.dismiss()
            vf4.h r9 = r1.f381433v
            if (r9 == 0) goto Ldb
            vf4.w r9 = (vf4.w) r9
            java.lang.String r1 = r0.field_bankName
            java.lang.String r2 = r0.field_bindSerial
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "MicroMsg.WcPayCashierDialog"
            java.lang.String r3 = "on select bankcard: %s, %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog r1 = r9.f381468c
            com.tencent.mm.plugin.wallet_core.model.Bankcard r2 = r1.P
            if (r2 == 0) goto L52
            java.lang.String r3 = r0.field_bindSerial
            java.lang.String r2 = r2.field_bindSerial
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto Lca
        L52:
            com.tencent.mm.pluginsdk.wallet.PayInfo r2 = r1.L
            if (r2 != 0) goto L58
            r3 = r5
            goto L5a
        L58:
            int r3 = r2.f181649e
        L5a:
            if (r2 != 0) goto L5f
            java.lang.String r2 = ""
            goto L61
        L5f:
            java.lang.String r2 = r2.f181654m
        L61:
            r6 = 13
            java.lang.String r7 = r0.field_bindSerial
            com.tencent.mm.wallet_core.model.a2.a(r3, r2, r6, r7)
            r1.P = r0
            com.tencent.mm.plugin.wallet_core.model.FavorPayInfo r9 = r9.f381466a
            r1.N = r9
            r1.p()
            r1.s()
            r1.w()
            r1.v()
            r1.x()
            boolean r9 = r1.S
            r0 = 8
            if (r9 == 0) goto Lc7
            com.tencent.mm.plugin.wallet_core.model.Orders r9 = r1.M
            me4.j0 r2 = r9.N
            me4.b r2 = r2.f304565w
            if (r2 == 0) goto Lc7
            int r3 = r2.f304477e
            if (r3 != r4) goto Lc7
            me4.u0 r2 = r2.f304476d
            if (r2 == 0) goto Lc7
            com.tencent.mm.plugin.wallet_core.ui.h0 r2 = com.tencent.mm.plugin.wallet_core.ui.h0.INSTANCE
            com.tencent.mm.plugin.wallet_core.ui.g0 r9 = r2.a(r9)
            com.tencent.mm.plugin.wallet_core.model.Orders r2 = r1.M
            me4.j0 r2 = r2.N
            me4.b r2 = r2.f304565w
            java.lang.String r2 = r2.f304478f
            com.tencent.mm.plugin.wallet_core.model.FavorPayInfo r9 = r9.g(r2)
            com.tencent.mm.plugin.wallet_core.model.Bankcard r2 = r1.P
            if (r2 == 0) goto Lc3
            java.lang.String r2 = r9.f169635d
            java.lang.String r3 = "0"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Lc3
            java.util.List r9 = r9.f169640i
            com.tencent.mm.plugin.wallet_core.model.Bankcard r2 = r1.P
            java.lang.String r2 = r2.field_bindSerial
            boolean r9 = r9.contains(r2)
            if (r9 == 0) goto Lc3
            r1.y(r0)
            goto Lca
        Lc3:
            r1.y(r5)
            goto Lca
        Lc7:
            r1.y(r0)
        Lca:
            vf4.i r9 = r1.F
            vf4.h0 r9 = r9.f381434w
            java.util.List r0 = r1.f170187x0
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r9)
            r9 = 0
            r1.F = r9
            r1.show()
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vf4.f.onRealClick(android.view.View):void");
    }
}
