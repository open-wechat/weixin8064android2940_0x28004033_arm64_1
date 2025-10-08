package com.tencent.mm.plugin.wallet_core.ui;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class m7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v7 f170466d;

    public m7(v7 v7Var) {
        this.f170466d = v7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v7 v7Var = this.f170466d;
        int i16 = v7Var.E;
        if (i16 == 0) {
            v7Var.A.setText(v7Var.getContext().getString(R.string.kwy));
            v7Var.E = 1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            v7Var.f170638J = SystemClock.elapsedRealtime();
            View view2 = v7Var.B;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            v7Var.D.setVisibility(0);
            v7Var.C.setVisibility(8);
            v7Var.f170649q.setVisibility(8);
            View view3 = v7Var.f170643h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            v7Var.f170645m.setText(R.string.kwq);
            v7.k(false);
            v7Var.K = 1;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 1, 0, 0, 0, 2);
            com.tencent.mm.wallet_core.ui.r1.s0(9, 1);
        } else if (i16 == 1) {
            v7Var.d();
        }
        if (v7Var.E == 1) {
            v7Var.h();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: is screen on: %b", Boolean.valueOf(!v7Var.N));
            if (!v7Var.N) {
                v7Var.j();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
