package br;

import android.content.Context;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import nt0.i8;
import rg0.j1;

@cv4.b
/* loaded from: classes6.dex */
public final class x extends ug0.o implements jz.o, i8 {
    @Override // ug0.o
    public void Ba() {
        j1.b().A(this);
    }

    @Override // nt0.i8
    public void Q() {
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new w(null), 1, null);
        }
    }

    @Override // ug0.o
    public void ma(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        j1.b().a(this);
    }
}
