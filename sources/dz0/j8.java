package dz0;

import wq4.nk2;

/* loaded from: classes9.dex */
public final class j8 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f217234d;

    public j8(l8 l8Var) {
        this.f217234d = l8Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nk2 nk2Var;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("[observeForeverWithNotify] isShow=");
        sb6.append(j9Var != null ? Boolean.valueOf(j9Var.f99557a) : null);
        sb6.append(' ');
        sb6.append(j9Var.f99559c);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SnsDeliveryBubbleService", sb6.toString(), null);
        if (j9Var.f99557a) {
            com.tencent.mm.plugin.finder.extension.reddot.ra raVar = j9Var.f99559c;
            long j16 = (raVar == null || (nk2Var = raVar.N) == null) ? 0L : nk2Var.getLong(3);
            l8 l8Var = this.f217234d;
            i8 i8Var = new i8(j9Var, l8Var);
            if (!l8Var.ma() || cl2.k.f24702a.h(j16) != null) {
                i8Var.invoke();
            } else {
                kotlin.jvm.internal.o.d(raVar);
                new g32.w3(j16, "", 0, 2, "", true, null, null, 0L, null, false, false, null, null, 0, null, false, l8Var.da(raVar), null, null, null, null, 0, 0, null, null, 66969536, null).j().i(new h8(i8Var));
            }
        }
    }
}
