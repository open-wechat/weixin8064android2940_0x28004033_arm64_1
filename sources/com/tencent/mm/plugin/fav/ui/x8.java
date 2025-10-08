package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class x8 implements ds2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r9 f95915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w02.g f95916b;

    public x8(r9 r9Var, w02.g gVar) {
        this.f95915a = r9Var;
        this.f95916b = gVar;
    }

    @Override // ds2.x
    public final void a(boolean z16, String str, Bundle extInfo) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        if (z16) {
            r9 r9Var = this.f95915a;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(r9Var.getContext(), "", r9Var.getString(R.string.cax), true, false, null);
            q5.i(r9Var.getContext(), r9Var.f95730u, str, extInfo.getBoolean("is_group_to_do"), this.f95916b.f388165a, new w8(r3VarP, r9Var));
        }
    }
}
