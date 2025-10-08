package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import nt0.w6;
import nt0.x7;

/* loaded from: classes7.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f145223d;

    public g0(v vVar) {
        this.f145223d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f145223d;
        vVar.h(4, null);
        if (vVar.f145371g.getIntent().getIntExtra("Kdel_from", -1) == 1) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(vVar.f145371g, intent, false);
        }
        ((w6) x7.a()).d(vVar.f145374m.h1());
        v2 v2Var = vVar.f145379r;
        if (v2Var.g().getVisibility() == 0) {
            v2Var.g().setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("ContactWidgetTabBizHeaderView", "unFocus, followMoreView dismiss", null);
        }
        vVar.f145379r.s();
    }
}
