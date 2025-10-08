package f74;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class i2 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f226752a;

    public i2(v2 v2Var) {
        this.f226752a = v2Var;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        v2 v2Var = this.f226752a;
        co.a.makeText(v2Var.a(), v2Var.a().getString(R.string.jzm, mt4.c.c(destPath)), 1).show();
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        v2 v2Var = this.f226752a;
        co.a.makeText(v2Var.a(), v2Var.a().getString(R.string.jzl), 1).show();
    }
}
