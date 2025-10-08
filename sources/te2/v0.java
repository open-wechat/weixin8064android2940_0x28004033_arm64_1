package te2;

import androidx.appcompat.app.AppCompatActivity;
import tw4.u7;

/* loaded from: classes6.dex */
public final class v0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f364091a;

    public v0(x0 x0Var) {
        this.f364091a = x0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean zB = ((com.tencent.mm.modelbase.f) obj).b();
        x0 x0Var = this.f364091a;
        if (zB) {
            g gVar = x0Var.f364109g;
            if (gVar != null) {
                ((o2) gVar).destroy();
            }
            AppCompatActivity appCompatActivity = x0Var.f364106d;
            appCompatActivity.setResult(-1, appCompatActivity.getIntent());
            appCompatActivity.finish();
        } else {
            u7.g(x0Var.f364106d, "\u4fdd\u5b58\u62bd\u5956\u5931\u8d25");
        }
        return oh5.f0.f319900a;
    }
}
