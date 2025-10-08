package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes10.dex */
public final class o3 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h4 f142526a;

    public o3(h4 h4Var) {
        this.f142526a = h4Var;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        StringBuilder sb6 = new StringBuilder("onChanged: ");
        h4 h4Var = this.f142526a;
        sb6.append(h4Var.E3().getItemCount());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", sb6.toString(), null);
        if (h4Var.f142352n.f143051m == -1) {
            h4Var.F3().post(new m3(h4Var));
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("onItemRangeChanged, start:");
        sb6.append(i16);
        sb6.append(", itemCount:");
        sb6.append(i17);
        sb6.append(", lastPos:");
        h4 h4Var = this.f142526a;
        sb6.append(h4Var.f142354p);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", sb6.toString(), null);
        int i18 = i17 + i16;
        int i19 = h4Var.f142354p;
        boolean z16 = false;
        if (i16 <= i19 && i19 < i18) {
            z16 = true;
        }
        if (z16) {
            h4Var.F3().post(new n3(h4Var));
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        if (obj == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "onItemRangeChanged, start:" + i16 + ", itemCount:" + i17 + ", lastPos:" + this.f142526a.f142354p + ", payload:" + obj, null);
            c(i16, i17);
        }
    }
}
