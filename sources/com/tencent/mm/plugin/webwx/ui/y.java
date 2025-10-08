package com.tencent.mm.plugin.webwx.ui;

import android.animation.Animator;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f177882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q53.k f177883e;

    public y(k0 k0Var, q53.k kVar) {
        this.f177882d = k0Var;
        this.f177883e = kVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.setHasCallbackToQueue(true);
        wk4.k0 k0Var = (wk4.k0) n1Var;
        k0 k0Var2 = this.f177882d;
        Animator animator = k0Var2.I;
        if (animator != null) {
            animator.start();
        }
        boolean zCa = ((em.a) ((em.k) bv4.n0.c(em.k.class))).Ca(k0Var2.f177829d, i16, i17, str);
        StringBuilder sb6 = new StringBuilder();
        q53.k kVar = this.f177883e;
        sb6.append(kVar.f400920n);
        sb6.append(", NetSceneExtDeviceControl handleErrMsg:");
        sb6.append(zCa);
        sb6.append(" errType:");
        sb6.append(i16);
        sb6.append(", errCode:");
        sb6.append(i17);
        sb6.append(", errMsg:");
        sb6.append(str);
        m2.j("MicroMsg.LoginDeviceAdapter", sb6.toString(), null);
        if (zCa) {
            return;
        }
        int i18 = k0Var.f393216e;
        if (i16 != 0 || i17 != 0) {
            if (i18 == 1) {
                Toast.makeText(k0Var2.f177829d, R.string.l7n, 0).show();
                return;
            } else {
                Toast.makeText(k0Var2.f177829d, R.string.f49410l83, 0).show();
                return;
            }
        }
        boolean z16 = i18 == 1;
        k0Var2.K = z16;
        String str2 = q53.i.f333328g;
        kVar.f333346J = z16;
        if (z16) {
            kVar.f400917h |= 4;
        } else {
            kVar.f400917h &= -5;
        }
        k0Var2.k(kVar);
        int i19 = kVar.f400920n;
        boolean z17 = k0Var2.K;
    }
}
