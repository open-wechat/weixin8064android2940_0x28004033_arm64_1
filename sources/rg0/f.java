package rg0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.n2;
import com.tencent.mm.storage.y2;
import tq4.lf;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f345488d;

    public f(m mVar) {
        this.f345488d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.i();
        b0 b0VarU = j1.u();
        b0VarU.getClass();
        m0 m0Var = new m0();
        int iQ1 = x8.q1((Integer) b0VarU.f345460g.l(14, null));
        int i16 = lf.f366626g;
        Integer.toHexString(iQ1);
        Integer.toHexString(i16);
        boolean z16 = iQ1 == 0;
        if (z16) {
            b0VarU.f345460g.w(8197, "");
            b0VarU.f345460g.w(15, 0);
        }
        boolean z17 = iQ1 != i16;
        if (iQ1 > 620822536 || iQ1 == i16) {
            b0VarU.f345460g.w(274480, Boolean.FALSE);
            m2.j("MMKernel.CoreStorage", "[initialize] need not init emoji", null);
        } else {
            b0VarU.f345460g.w(274480, Boolean.TRUE);
            m2.j("MMKernel.CoreStorage", "[initialize] need init emoji", null);
        }
        if (iQ1 != i16) {
            m2.s("MMKernel.CoreStorage", "account storage version changed from " + Integer.toHexString(iQ1) + " to " + Integer.toHexString(i16) + ", init=" + z16, null);
            n2 n2Var = b0VarU.f345454a;
            if (((Integer) n2Var.b(37, 0)).intValue() == 0) {
                n2Var.f(37, Integer.valueOf(iQ1));
            }
            b0VarU.f345460g.w(62, Boolean.TRUE);
            a3.f181960a.getSharedPreferences("update_config_prefs", 4).edit().clear().commit();
            if (iQ1 != 0 && (iQ1 & (-16777216)) == (i16 & (-16777216))) {
                f3.a("show_whatsnew");
            }
        } else {
            f3.a("show_whatsnew");
        }
        m2.j("MMKernel.CoreStorage", "unlock show_whatsnew from testWhatsNew, %s.", Boolean.valueOf(b0VarU.f345460g.r(y2.USERINFO_FINDER_WHATS_NEW_LOCAL_STYLE_INT_SYNC, -1) > 0));
        m0Var.f345561a = z17;
        m0Var.f345562b = iQ1;
        m mVar = this.f345488d;
        mVar.f345548f = m0Var;
        mVar.getClass();
        m2.j("MMKernel.CoreAccount", "changeToAccountHasReady", null);
        mVar.f345556n = k.AccountHasReady;
    }
}
