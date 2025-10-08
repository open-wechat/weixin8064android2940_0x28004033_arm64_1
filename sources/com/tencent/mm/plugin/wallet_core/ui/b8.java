package com.tencent.mm.plugin.wallet_core.ui;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class b8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f170120d;

    public b8(n8 n8Var) {
        this.f170120d = n8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n8 n8Var = this.f170120d;
        int i16 = n8Var.R;
        if (i16 == 0) {
            if (n8Var.S == 0) {
                n8Var.M.setText(n8Var.getContext().getString(R.string.kwy));
                n8Var.R = 1;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                n8Var.Y = SystemClock.elapsedRealtime();
                View view2 = n8Var.N;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                n8Var.Q.setVisibility(0);
                n8Var.P.setVisibility(8);
                n8Var.f170501t.setVisibility(8);
                View view3 = n8Var.f170490g;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToFingerprint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                n8Var.f170492i.setText(R.string.kwq);
                n8.t(false);
                n8Var.X.f181665x = 1;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 1, 0, 0, 0, 2);
                com.tencent.mm.wallet_core.ui.r1.s0(9, 1);
            } else {
                n8Var.M.setText(n8Var.getContext().getString(R.string.kwy));
                n8Var.R = 2;
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                n8Var.Y = SystemClock.elapsedRealtime();
                n8Var.D.setVisibility(0);
                n8Var.f170501t.setVisibility(8);
                View view4 = n8Var.f170490g;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToFaceId", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToFaceId", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                n8Var.f170492i.setText(R.string.kwp);
                n8.t(false);
                n8Var.X.f181665x = 1;
            }
        } else if (i16 == 1) {
            PayInfo payInfo = n8Var.X;
            com.tencent.mm.wallet_core.model.a2.a(payInfo != null ? payInfo.f181649e : 0, payInfo == null ? "" : payInfo.f181654m, 19, "");
            n8Var.d();
        } else if (i16 == 2) {
            n8Var.d();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15817, 4);
        }
        if (n8Var.R == 1) {
            n8Var.h();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: is screen on: %b", Boolean.valueOf(!n8Var.f170508y0));
            if (!n8Var.f170508y0) {
                n8Var.j();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
