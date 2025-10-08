package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes3.dex */
public final class q00 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ x00 f107910d;

    public q00(x00 x00Var) {
        this.f107910d = x00Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (kotlin.jvm.internal.o.b((Boolean) obj, Boolean.TRUE)) {
            x00 x00Var = this.f107910d;
            String str = ((zd2.v0) x00Var.P0(zd2.v0.class)).X5;
            boolean z16 = str == null || str.length() == 0;
            oh5.g gVar = x00Var.f108936s;
            if (!z16) {
                ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new v00(x00Var));
                x00Var.w1(((zd2.v0) x00Var.P0(zd2.v0.class)).X5, new o00(x00Var));
            }
            wq4.ua uaVar = ((zd2.v0) x00Var.P0(zd2.v0.class)).Q2;
            if (kotlin.jvm.internal.o.b(uaVar != null ? uaVar.getString(0) : null, ((zd2.v0) x00Var.P0(zd2.v0.class)).R2)) {
                return;
            }
            wq4.ua uaVar2 = ((zd2.v0) x00Var.P0(zd2.v0.class)).Q2;
            ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new u00(x00Var, uaVar2 != null ? (FinderJumpInfo) uaVar2.getCustom(2) : null));
            wq4.ua uaVar3 = ((zd2.v0) x00Var.P0(zd2.v0.class)).Q2;
            String string = uaVar3 != null ? uaVar3.getString(1) : null;
            if (string == null || string.length() == 0) {
                return;
            }
            x00Var.w1(string, new p00(x00Var));
        }
    }
}
