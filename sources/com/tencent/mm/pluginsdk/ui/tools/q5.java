package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class q5 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ w5 f181399a;

    public q5(w5 w5Var) {
        this.f181399a = w5Var;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        MMActivity mMActivity = this.f181399a.f181484a;
        co.a.makeText(mMActivity, mMActivity.getString(R.string.jzm, mt4.c.c(destPath)), 1).show();
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        MMActivity mMActivity = this.f181399a.f181484a;
        co.a.makeText(mMActivity, mMActivity.getString(R.string.jzl), 1).show();
    }
}
