package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f125110d;

    public u1(z1 z1Var) {
        this.f125110d = z1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = 1;
        ph5.p0 p0Var = ph5.p0.f327427d;
        z1 z1Var = this.f125110d;
        long j16 = z1Var.f125401d;
        int i17 = z1Var.f125403f;
        String string = z1Var.f125404g.getString(3);
        String str = string == null ? "" : string;
        String string2 = z1Var.f125404g.getString(4);
        rg0.j1.d().g(new g32.x4(i16, p0Var, j16, i17, str, string2 == null ? "" : string2, null, null, 192, null));
        Context context = z1Var.f125400c;
        tw4.u7.h(context, context.getResources().getString(R.string.f47230cp3));
        z1Var.f125406i = 1;
        z1Var.dismiss();
    }
}
