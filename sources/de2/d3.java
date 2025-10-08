package de2;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rk;

/* loaded from: classes3.dex */
public final class d3 implements com.tencent.mm.plugin.finder.live.view.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210368a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ td2.a f210369b;

    public d3(k4 k4Var, td2.a aVar) {
        this.f210368a = k4Var;
        this.f210369b = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.g
    public void a(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (c3.f210362a[status.ordinal()] == 1) {
            k4 k4Var = this.f210368a;
            if (k4Var.f210427c0 == null) {
                k4Var.f210427c0 = new rk((ViewGroup) k4.j(k4Var, R.id.f1i, this.f210369b), this.f210369b, null, 4, null);
                rk rkVar = k4Var.f210427c0;
                if (rkVar != null) {
                    rkVar.K0(8);
                }
                rk rkVar2 = k4Var.f210427c0;
                if (rkVar2 != null) {
                    rkVar2.y0();
                }
            }
        }
    }
}
