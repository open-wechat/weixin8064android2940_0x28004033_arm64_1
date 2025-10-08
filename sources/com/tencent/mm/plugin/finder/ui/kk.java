package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class kk implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o32.g f121766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f121767e;

    public kk(lk lkVar, o32.g gVar, c75.s0 s0Var) {
        this.f121766d = gVar;
        this.f121767e = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        o32.g gVar = this.f121766d;
        c75.s0 s0Var = this.f121767e;
        try {
            Result.Companion companion = Result.INSTANCE;
            gVar.k(i16);
            s0Var.f20432f.notifyItemChanged(s0Var.getAdapterPosition());
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
