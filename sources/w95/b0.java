package w95;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.tenpay.model.ITenpaySave$RetryPayInfo;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.b2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import pb0.a3;
import rg0.j1;
import tw4.e1;
import yy0.o1;

/* loaded from: classes10.dex */
public class b0 implements u0, e {

    /* renamed from: d */
    public Context f389996d;

    /* renamed from: e */
    public f f389997e;

    /* renamed from: m */
    public String f390002m;

    /* renamed from: n */
    public Bundle f390003n;

    /* renamed from: f */
    public final HashSet f389998f = new HashSet();

    /* renamed from: g */
    public final HashSet f389999g = new HashSet();

    /* renamed from: h */
    public Dialog f390000h = null;

    /* renamed from: i */
    public final Set f390001i = new HashSet();

    /* renamed from: o */
    public final a f390004o = new a(this);

    /* renamed from: p */
    public final b f390005p = new b(this);

    /* renamed from: q */
    public final HashMap f390006q = new HashMap();

    public b0(Context context, f fVar) {
        this.f389997e = null;
        this.f389996d = context;
        this.f389997e = fVar;
    }

    @Override // w95.e
    public void a(n1 n1Var, boolean z16) {
        Dialog dialog;
        h(n1Var);
        this.f389998f.add(n1Var);
        if (z16 && ((dialog = this.f390000h) == null || (dialog != null && !dialog.isShowing()))) {
            Dialog dialog2 = this.f390000h;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            Context context = this.f389996d;
            if (context == null) {
                m2.s("MicroMsg.WalletNetSceneMgr", "%s activity has destroyed!!!", this);
                return;
            }
            this.f390000h = b2.h(context, false, new u(this));
        }
        if (o1.S && (n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.o)) {
            com.tencent.mm.wallet_core.tenpay.model.o oVar = (com.tencent.mm.wallet_core.tenpay.model.o) n1Var;
            if (oVar.getUri().contains("authen") || oVar.getUri().contains("verify")) {
                oVar.setFake();
            }
        }
        j1.i();
        j1.n().f345592b.g(n1Var);
    }

    @Override // w95.e
    public void b() {
        Dialog dialog = this.f390000h;
        if (dialog != null) {
            dialog.dismiss();
            this.f390000h = null;
        }
    }

    public void c(int i16) {
        ((HashSet) this.f390001i).add(Integer.valueOf(i16));
        j1.i();
        j1.n().f345592b.a(i16, this);
    }

    public void d(n1 n1Var, boolean z16) {
        e(n1Var, z16, 1, 0);
    }

    public void e(n1 n1Var, boolean z16, int i16, int i17) {
        Dialog dialog;
        Object[] objArr = new Object[7];
        objArr[0] = this;
        objArr[1] = Boolean.valueOf(z16);
        objArr[2] = n1Var;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(n1Var.getType());
        boolean z17 = n1Var instanceof com.tencent.mm.wallet_core.model.t;
        objArr[5] = Boolean.valueOf(z17);
        Dialog dialog2 = this.f390000h;
        objArr[6] = Boolean.valueOf(dialog2 == null || !(dialog2 == null || dialog2.isShowing()));
        m2.j("MicroMsg.WalletNetSceneMgr", "this %s isShowProgress %s scene: %s dialogType %s type %s IWxSafePay %s tipDialog showing? %s", objArr);
        h(n1Var);
        this.f389999g.add(n1Var);
        if (z16 && ((dialog = this.f390000h) == null || (dialog != null && !dialog.isShowing()))) {
            Dialog dialog3 = this.f390000h;
            if (dialog3 != null) {
                dialog3.dismiss();
            }
            Context context = this.f389996d;
            if (context == null) {
                m2.s("MicroMsg.WalletNetSceneMgr", "activity has destroyed!!!", null);
                return;
            }
            if (i16 == 1) {
                if (z17) {
                    this.f390000h = b2.h(context, false, new v(this));
                } else {
                    this.f390000h = e1.P(context, context.getString(R.string.tj), this.f389996d.getString(R.string.kvq), false, false, new w(this));
                }
            } else if (i16 == 2) {
                this.f390000h = e1.P(context, context.getString(R.string.tj), this.f389996d.getString(R.string.kvq), false, false, new x(this));
            } else if (i16 == 3) {
                this.f390000h = b2.g(context, "\u9a8c\u8bc1\u4e2d", false, new y(this));
            } else if (i16 == 4) {
                this.f390000h = b2.h(context, false, new z(this));
            } else {
                m2.j("MicroMsg.WalletNetSceneMgr", "unknown dialog type: %d", Integer.valueOf(i16));
                Context context2 = this.f389996d;
                this.f390000h = e1.P(context2, context2.getString(R.string.tj), this.f389996d.getString(R.string.kvq), false, false, new a0(this));
            }
        }
        if (o1.S && (n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.o)) {
            com.tencent.mm.wallet_core.tenpay.model.o oVar = (com.tencent.mm.wallet_core.tenpay.model.o) n1Var;
            if (oVar.getUri().contains("authen") || oVar.getUri().contains("verify")) {
                oVar.setFake();
            }
        }
        j1.i();
        j1.n().f345592b.h(n1Var, i17);
        Object[] objArr2 = new Object[3];
        objArr2[0] = this;
        objArr2[1] = n1Var;
        objArr2[2] = n1Var.getReqResp() == null ? "" : n1Var.getReqResp().getUri();
        m2.j("MicroMsg.WalletNetSceneMgr", "this %s scene url %s %s", objArr2);
    }

    public void f() {
        Dialog dialog = this.f390000h;
        if (dialog != null) {
            dialog.dismiss();
            this.f390000h = null;
        }
        HashSet hashSet = this.f389998f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            n1 n1Var = (n1) it.next();
            j1.i();
            j1.n().f345592b.d(n1Var);
        }
        HashSet hashSet2 = this.f389999g;
        Iterator it5 = hashSet2.iterator();
        while (it5.hasNext()) {
            n1 n1Var2 = (n1) it5.next();
            j1.i();
            j1.n().f345592b.d(n1Var2);
        }
        hashSet.clear();
        hashSet2.clear();
    }

    public boolean g() {
        return (this.f389999g.isEmpty() && this.f389998f.isEmpty()) ? false : true;
    }

    public final void h(n1 n1Var) {
        if (n1Var == null || !(n1Var instanceof d1)) {
            return;
        }
        d1 d1Var = (d1) n1Var;
        d1Var.setProcessName(this.f390002m);
        Bundle bundle = this.f390003n;
        if (bundle != null) {
            d1Var.setProcessBundle(bundle);
            return;
        }
        Context context = this.f389996d;
        if (context instanceof WalletBaseUI) {
            d1Var.setProcessBundle(((WalletBaseUI) context).getInput());
        }
    }

    public void i(int i16) {
        j1.i();
        j1.n().f345592b.s(i16, this);
        Set set = this.f390001i;
        ((HashSet) set).remove(Integer.valueOf(i16));
        if (((HashSet) set).isEmpty()) {
            f();
            this.f389997e = null;
            this.f389996d = null;
            a aVar = this.f390004o;
            aVar.f389990g = null;
            j1.i();
            j1.n().f345592b.s(385, aVar);
            b bVar = this.f390005p;
            bVar.f389995f = null;
            j1.i();
            j1.n().f345592b.s(385, bVar);
            HashMap map = this.f390006q;
            for (c cVar : map.values()) {
                m2.j("MicroMsg.IDelayQueryOrder", "onDestory rtType %s", Integer.valueOf(cVar.f390008e));
                j1.i();
                j1.n().f345592b.s(cVar.f390008e, cVar);
            }
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.WalletNetSceneMgr", "onSceneEnd scene is %s %s", this, n1Var.toString());
        boolean z16 = o1.S;
        a aVar = this.f390004o;
        if (z16 && (n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.p)) {
            com.tencent.mm.wallet_core.tenpay.model.p pVar = (com.tencent.mm.wallet_core.tenpay.model.p) n1Var;
            if (!pVar.getHasRetried() && !pVar.K()) {
                m2.j("MicroMsg.WalletNetSceneMgr", "test do delay query order", null);
                aVar.getClass();
                m2.j("MicroMsg.DelayQueryOrderHelper", "startDelayScene", null);
                aVar.f389989f = 0;
                aVar.a(pVar);
                return true;
            }
        }
        boolean z17 = n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.c;
        b bVar = this.f390005p;
        if (z17) {
            bVar.getClass();
            ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo = ((ie4.d) ((com.tencent.mm.wallet_core.tenpay.model.c) n1Var)).f269614m;
            if (iTenpaySave$RetryPayInfo != null && iTenpaySave$RetryPayInfo.b()) {
                b.f389992g = iTenpaySave$RetryPayInfo;
            }
        }
        boolean z18 = n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.p;
        if (z18) {
            com.tencent.mm.wallet_core.tenpay.model.p pVar2 = (com.tencent.mm.wallet_core.tenpay.model.p) n1Var;
            if (pVar2.getHasRetried()) {
                m2.j("MicroMsg.WalletNetSceneMgr", "getHasRetried pass %s", n1Var);
                return false;
            }
            if (pVar2.K() && (n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.a)) {
                boolean zCanPayRetry = pVar2.canPayRetry();
                boolean z19 = !pVar2.checkRecSrvResp();
                m2.j("MicroMsg.WalletNetSceneMgr", "%s save or fetch shouldRetry, network: %B, server: %B", this, Boolean.valueOf(z19), Boolean.valueOf(zCanPayRetry));
                if (!zCanPayRetry && !z19) {
                    return false;
                }
                bVar.getClass();
                ITenpaySave$RetryPayInfo retryPayInfo = ((com.tencent.mm.wallet_core.tenpay.model.a) n1Var).getRetryPayInfo();
                if (retryPayInfo != null && retryPayInfo.b()) {
                    b.f389992g = retryPayInfo;
                }
                return bVar.a(pVar2);
            }
        }
        int type = n1Var.getType();
        HashMap map = this.f390006q;
        if (map != null) {
            c cVar = (c) map.get(Integer.valueOf(type));
            if (n1Var instanceof d) {
                d dVar = (d) n1Var;
                if (((com.tencent.mm.plugin.remittance.model.t) dVar).f147708h) {
                    return false;
                }
                cVar.getClass();
                m2.j("MicroMsg.IDelayQueryOrder", "startQueryOrder %s ", dVar);
                cVar.f390009f = dVar;
                if (cVar.b(i16, i17, dVar)) {
                    return true;
                }
            }
        }
        if (!z18) {
            return false;
        }
        com.tencent.mm.wallet_core.tenpay.model.p pVar3 = (com.tencent.mm.wallet_core.tenpay.model.p) n1Var;
        if (pVar3.K()) {
            return false;
        }
        if (pVar3.getHasRetried()) {
            m2.j("MicroMsg.WalletNetSceneMgr", "getHasRetried pass", null);
            return false;
        }
        aVar.getClass();
        int i18 = ((a3) n0.c(a3.class)).Ma().f345181s;
        m2.j("MicroMsg.DelayQueryOrderHelper", " isServerDelayQuery %s mDelayQueryTime %s ", Boolean.valueOf(pVar3.f200693e == 1), Integer.valueOf(aVar.f389989f));
        boolean z26 = (pVar3.f200693e == 1) && aVar.f389989f < i18;
        boolean z27 = !pVar3.checkRecSrvResp();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(965L, 13L, 1L);
        if (z27) {
            g0Var.B(965L, 14L, 1L);
        }
        if (!z26 && !z27) {
            return false;
        }
        m2.j("MicroMsg.WalletNetSceneMgr", "%s doing delay order query retry", this);
        m2.j("MicroMsg.DelayQueryOrderHelper", "startDelayScene", null);
        aVar.f389989f = 0;
        aVar.a(pVar3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x007d  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            r9 = this;
            java.util.HashSet r0 = r9.f389999g
            boolean r1 = r0.contains(r13)
            java.util.HashSet r2 = r9.f389998f
            java.lang.String r3 = "%s Not need delay query order,remove scene"
            java.lang.String r5 = "%s do delay order query.break off!"
            r6 = 1
            java.lang.String r7 = "MicroMsg.WalletNetSceneMgr"
            r8 = 0
            if (r1 == 0) goto L2b
            boolean r1 = r9.j(r10, r11, r12, r13)
            if (r1 != 0) goto L23
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r1)
            r0.remove(r13)
            goto L41
        L23:
            java.lang.Object[] r0 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r0)
            return
        L2b:
            boolean r1 = r2.contains(r13)
            if (r1 == 0) goto L4b
            boolean r1 = r9.j(r10, r11, r12, r13)
            if (r1 != 0) goto L43
            r2.remove(r13)
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r1)
        L41:
            r1 = r6
            goto L4c
        L43:
            java.lang.Object[] r0 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r0)
            return
        L4b:
            r1 = r8
        L4c:
            int r3 = r0.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r5 = r2.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r9, r3, r5}
            java.lang.String r5 = "%s onSceneEnd scenes %s forcescenes %s"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r3)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7d
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L7d
            android.app.Dialog r0 = r9.f390000h
            if (r0 == 0) goto L7b
            r0.dismiss()
            r0 = 0
            r9.f390000h = r0
        L7b:
            r5 = r6
            goto L7e
        L7d:
            r5 = r8
        L7e:
            if (r1 == 0) goto L8b
            w95.f r0 = r9.f389997e
            if (r0 == 0) goto L8b
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.onSceneEnd(r1, r2, r3, r4, r5)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w95.b0.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
