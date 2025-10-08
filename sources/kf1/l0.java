package kf1;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class l0 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ u0 f289051a;

    public l0(u0 u0Var) {
        this.f289051a = u0Var;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        u0 u0Var = this.f289051a;
        co.a.makeText(u0Var.a(), u0Var.a().getString(R.string.jzm, mt4.c.c(destPath)), 1).show();
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        u0 u0Var = this.f289051a;
        co.a.makeText(u0Var.a(), u0Var.a().getString(R.string.jzl), 1).show();
    }
}
