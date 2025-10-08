package com.tencent.mm.plugin.card.ui.v3;

import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class p1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f89976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f89978f;

    public p1(kotlin.jvm.internal.c0 c0Var, VipCardListUI vipCardListUI, kotlin.jvm.internal.c0 c0Var2) {
        this.f89976d = c0Var;
        this.f89977e = vipCardListUI;
        this.f89978f = c0Var2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        boolean z16 = this.f89976d.f292771d;
        VipCardListUI vipCardListUI = this.f89977e;
        if (z16) {
            g4Var.add(0, 1, 0, vipCardListUI.I);
        }
        if (this.f89978f.f292771d) {
            g4Var.add(0, 2, 1, vipCardListUI.E);
        }
    }
}
