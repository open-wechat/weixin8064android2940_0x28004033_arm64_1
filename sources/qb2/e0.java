package qb2;

import wq4.br1;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ br1 f334279d;

    /* renamed from: e */
    public final /* synthetic */ f0 f334280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(br1 br1Var, f0 f0Var) {
        super(0);
        this.f334279d = br1Var;
        this.f334280e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateLayerShowView: verify_mode:");
        br1 br1Var = this.f334279d;
        sb6.append(br1Var.getInteger(0));
        sb6.append(", verification_id:");
        sb6.append(br1Var.getString(2));
        sb6.append(", remaining_seconds:");
        sb6.append(br1Var.getInteger(3));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", sb6.toString(), null);
        int integer = br1Var.getInteger(0);
        f0 f0Var = this.f334280e;
        if (integer == 1 || integer == 2) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = f0Var.f334325b;
            if (k0Var != null) {
                String string = br1Var.getString(6);
                com.tencent.mm.plugin.finder.live.view.k0.showVerificationLayerInfo$default(k0Var, string == null ? "" : string, br1Var.getString(1), br1Var.getString(5), true, false, f0Var.f334335l, 16, null);
            }
            f0.a(f0Var, br1Var.getInteger(3));
            f0Var.f334333j = br1Var.getString(10);
        } else if (integer == 3) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = f0Var.f334325b;
            if (k0Var2 != null) {
                String string2 = br1Var.getString(6);
                com.tencent.mm.plugin.finder.live.view.k0.showVerificationLayerInfo$default(k0Var2, string2 == null ? "" : string2, br1Var.getString(1), br1Var.getString(5), true, false, f0Var.f334335l, 16, null);
            }
            f0.a(f0Var, br1Var.getInteger(3));
            f0Var.f334333j = br1Var.getString(10);
        } else if (integer == 4) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var3 = f0Var.f334325b;
            if (k0Var3 != null) {
                String string3 = br1Var.getString(6);
                if (string3 == null) {
                    string3 = "";
                }
                k0Var3.showVerificationLayerInfo(string3, br1Var.getString(1), br1Var.getString(5), true, false, f0Var.f334335l);
            }
        } else if (integer == 5) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var4 = f0Var.f334325b;
            if (k0Var4 != null) {
                String string4 = br1Var.getString(6);
                com.tencent.mm.plugin.finder.live.view.k0.showVerificationLayerInfo$default(k0Var4, string4 == null ? "" : string4, br1Var.getString(1), null, true, false, f0Var.f334335l, 20, null);
            }
            f0Var.f334330g = br1Var.getString(8);
            f0Var.f334331h = br1Var.getInteger(12);
            f0Var.f334332i = br1Var.getString(5);
            f0Var.f334333j = br1Var.getString(10);
            f0Var.f334334k = br1Var.getInteger(9);
            f0.a(f0Var, br1Var.getInteger(11));
        }
        return oh5.f0.f319900a;
    }
}
