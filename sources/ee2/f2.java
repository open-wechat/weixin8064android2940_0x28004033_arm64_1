package ee2;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rk;

/* loaded from: classes3.dex */
public final class f2 implements com.tencent.mm.plugin.finder.live.view.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f220615a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ td2.b f220616b;

    public f2(r2 r2Var, td2.b bVar) {
        this.f220615a = r2Var;
        this.f220616b = bVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.g
    public void a(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (e2.f220611a[status.ordinal()] == 1) {
            r2 r2Var = this.f220615a;
            if (r2Var.N == null) {
                r2Var.N = new rk((ViewGroup) r2.f(r2Var, R.id.f1i, this.f220616b), this.f220616b, null, 4, null);
                rk rkVar = r2Var.N;
                if (rkVar != null) {
                    rkVar.K0(8);
                }
                rk rkVar2 = r2Var.N;
                if (rkVar2 != null) {
                    rkVar2.y0();
                }
            }
        }
    }
}
