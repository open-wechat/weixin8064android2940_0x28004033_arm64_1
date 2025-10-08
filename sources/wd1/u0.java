package wd1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import wq4.bg6;

/* loaded from: classes4.dex */
public class u0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ Runnable f390755d;

    /* renamed from: e */
    public final /* synthetic */ c1 f390756e;

    public u0(c1 c1Var, Runnable runnable) {
        this.f390756e = c1Var;
        this.f390755d = runnable;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "user dismiss evaluate dialog", null);
        c1 c1Var = this.f390756e;
        if (!c1Var.f390611b) {
            c1Var.getClass();
            bg6 bg6Var = new bg6();
            String str = c1Var.f390610a;
            bg6Var.f395552d = str;
            bg6Var.f395553e = 4;
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "reportSkipEvaluate, userName:%s", str);
            c1Var.j(bg6Var);
        }
        c1Var.getClass();
        Runnable runnable = this.f390755d;
        if (runnable != null) {
            x3.i(runnable, 100L);
        }
    }
}
