package kx4;

import com.tencent.mm.sdk.platformtools.x8;
import ht4.o0;
import ht4.u0;
import kotlin.jvm.internal.o;
import s65.a1;

/* loaded from: classes7.dex */
public final class i implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f294533d;

    public i(l lVar) {
        this.f294533d = lVar;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        l lVar = this.f294533d;
        String str2 = lVar.f294539e;
        if (lVar.f186947d.B() && !x8.K0(str) && o.b(str, lVar.f186947d.v())) {
            a1.f(new k(lVar, com.tencent.mm.ui.tipsbar.e.f196714d, false));
        }
    }
}
