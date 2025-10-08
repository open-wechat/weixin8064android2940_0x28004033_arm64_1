package com.tencent.mm.plugin.mv.ui.uic;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f142584d;

    public r1(s1 s1Var) {
        this.f142584d = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        s1 s1Var = this.f142584d;
        com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "3s timeout", null);
        s1Var.A = true;
        if (s1Var.B) {
            if (s1Var.f142616y || (recyclerView = s1Var.f142602h) == null) {
                return;
            }
            recyclerView.setVisibility(0);
            return;
        }
        RecyclerView recyclerView2 = s1Var.f142602h;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setVisibility(0);
    }
}
