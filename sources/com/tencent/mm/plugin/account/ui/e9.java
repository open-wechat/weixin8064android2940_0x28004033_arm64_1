package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class e9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f69500d;

    public e9(i9 i9Var, MMActivity mMActivity) {
        this.f69500d = mMActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        MMActivity mMActivity = this.f69500d;
        Intent intentB = p7Var.b(mMActivity);
        intentB.addFlags(67108864);
        MMActivity mMActivity2 = this.f69500d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileAutoLogin$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity2, "com/tencent/mm/plugin/account/ui/MobileAutoLogin$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.finish();
    }
}
