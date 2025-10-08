package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class b9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e9 f106071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(e9 e9Var) {
        super(0);
        this.f106071d = e9Var;
    }

    @Override // di5.a
    public Object invoke() {
        e9 e9Var = this.f106071d;
        int i16 = e9Var.f106483s - 1;
        e9Var.f106483s = i16;
        e9Var.f106482r.setText(String.valueOf(i16));
        if (e9Var.f106483s <= 0) {
            ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) e9Var.f106486v).getValue()).d();
            e9Var.f106485u = false;
            e9Var.K0(8);
            if (e9Var.f106484t) {
                e9Var.f106484t = false;
            } else {
                qb2.dd ddVarV0 = e9Var.V0();
                if (ddVarV0 != null) {
                    ((qb2.e4) ddVarV0).Y(2, 0, new a9(e9Var));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
