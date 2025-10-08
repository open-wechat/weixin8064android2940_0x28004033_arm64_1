package cw2;

import ht4.o0;
import ht4.u0;
import rd5.t0;

/* loaded from: classes7.dex */
public final class l0 implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f206536d;

    public l0(m0 m0Var) {
        this.f206536d = m0Var;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        if (u0Var.f264845d instanceof iw2.i) {
            ((t0) t0.f344539d).h(new k0(this.f206536d), "reportGameChatUnreadState");
        }
    }
}
