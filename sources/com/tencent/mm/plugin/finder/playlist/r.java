package com.tencent.mm.plugin.finder.playlist;

import android.view.View;

/* loaded from: classes2.dex */
public final class r extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f115507a;

    public r(m0 m0Var) {
        this.f115507a = m0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            m0.x(this.f115507a, this.f115507a.v() ? "paid_collection_menu_button" : "collection_list_menu_button", false, null, 6, null);
        }
    }
}
