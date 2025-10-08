package com.tencent.mm.plugin.webwx.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes6.dex */
public final class u implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q53.k f177873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f177874e;

    public u(q53.k kVar, k0 k0Var) {
        this.f177873d = kVar;
        this.f177874e = k0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        StringBuilder sb6 = new StringBuilder();
        q53.k kVar = this.f177873d;
        sb6.append(kVar.f400920n);
        sb6.append(", close message notify");
        m2.j("MicroMsg.LoginDeviceAdapter", sb6.toString(), null);
        k0.h(this.f177874e, kVar);
    }
}
