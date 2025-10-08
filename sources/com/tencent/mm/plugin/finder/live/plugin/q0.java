package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class q0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ t0 f107909d;

    public q0(t0 t0Var) {
        this.f107909d = t0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        zd2.k kVar = (zd2.k) obj;
        long j16 = kVar.f443861b;
        if (j16 > 0) {
            long j17 = (j16 - kVar.f443860a) / 1000;
            long j18 = 60;
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j17 / j18)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j17 % j18)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            t0 t0Var = this.f107909d;
            String string = t0Var.f108328p.getContext().getResources().getString(R.string.d2u);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            t0Var.f108329q.setText(string + ' ' + str + ':' + str2);
        }
    }
}
