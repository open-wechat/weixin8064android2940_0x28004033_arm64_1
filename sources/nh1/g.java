package nh1;

import kotlin.jvm.internal.f0;
import y45.u1;

/* loaded from: classes7.dex */
public final class g implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f311468a;

    public g(f0 f0Var) {
        this.f311468a = f0Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        f0 f0Var = this.f311468a;
        f0Var.f292775d = z16 ? f0Var.f292775d | 2 : f0Var.f292775d & (-3);
    }
}
