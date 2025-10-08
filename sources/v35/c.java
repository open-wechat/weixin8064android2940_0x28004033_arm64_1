package v35;

import com.tencent.mm.sdk.platformtools.x8;
import ht4.o0;
import ht4.u0;

/* loaded from: classes7.dex */
public final class c implements o0 {

    /* renamed from: d */
    public final /* synthetic */ d f378076d;

    public c(d dVar) {
        this.f378076d = dVar;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        d dVar = this.f378076d;
        if (dVar.f186947d.B() && !x8.K0(str) && kotlin.jvm.internal.o.b(str, dVar.f186947d.v())) {
            dVar.k0();
        }
    }
}
