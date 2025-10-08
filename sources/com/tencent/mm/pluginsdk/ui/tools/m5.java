package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class m5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ w5 f181327a;

    public m5(w5 w5Var) {
        this.f181327a = w5Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            w5 w5Var = this.f181327a;
            MMActivity mMActivity = w5Var.f181484a;
            bs.v vVar2 = (bs.v) bv4.n0.c(bs.v.class);
            MMActivity mMActivity2 = w5Var.f181484a;
            o3 o3Var = w5Var.f181485b;
            String str2 = o3Var.f181359h;
            String str3 = o3Var.f181356e;
            ((as.a) vVar2).getClass();
            Intent intentB = f.b(mMActivity2, str2, str3);
            intentB.setPackage(w5Var.f181493j);
            ((as.a) vVar).sa(mMActivity, intentB);
        }
    }
}
