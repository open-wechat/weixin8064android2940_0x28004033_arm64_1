package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.view.ViewGroup;
import wq4.i72;

/* loaded from: classes9.dex */
public final class b8 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i72 f142246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f142248c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f142249d;

    public b8(i72 i72Var, xa3.u uVar, ViewGroup viewGroup, n0 n0Var) {
        this.f142246a = i72Var;
        this.f142247b = uVar;
        this.f142248c = viewGroup;
        this.f142249d = n0Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) {
        xa3.u uVar;
        n0 n0Var;
        ViewGroup viewGroup;
        String str;
        xa3.u uVar2;
        i72 i72Var = this.f142246a;
        if (i72Var == null || (uVar = this.f142247b) == null) {
            return;
        }
        xa3.j0 j0Var = xa3.j0.f421921a;
        ViewGroup viewGroup2 = this.f142248c;
        n0 n0Var2 = this.f142249d;
        if (z16) {
            Context context = viewGroup2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            n0Var = n0Var2;
            viewGroup = viewGroup2;
            str = "getContext(...)";
            uVar2 = uVar;
            j0Var.f(context, i72Var, uVar, 2, 1, 2, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var2.D3(), (576 & 256) != 0 ? 1 : n0Var2.B3(), (576 & 512) != 0 ? "" : n0Var2.C3(), (576 & 1024) != 0 ? 2 : n0Var2.E);
        } else {
            n0Var = n0Var2;
            viewGroup = viewGroup2;
            str = "getContext(...)";
            uVar2 = uVar;
        }
        if (z17) {
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, str);
            j0Var.f(context2, i72Var, uVar2, 2, 3, 2, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var.D3(), (576 & 256) != 0 ? 1 : n0Var.B3(), (576 & 512) != 0 ? "" : n0Var.C3(), (576 & 1024) != 0 ? 2 : n0Var.E);
        }
    }
}
