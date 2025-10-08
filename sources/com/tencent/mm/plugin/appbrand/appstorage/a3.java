package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import java.util.List;

/* loaded from: classes8.dex */
public class a3 implements t6 {

    /* renamed from: a */
    public final /* synthetic */ String f71737a;

    /* renamed from: b */
    public final /* synthetic */ List f71738b;

    public a3(b3 b3Var, String str, List list) {
        this.f71737a = str;
        this.f71738b = list;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        boolean z16 = !r6Var.getName().endsWith(".nomedia");
        if (z16) {
            g1 g1Var = new g1();
            g1Var.f71785a = k1.h(r6Var.o().replaceFirst(this.f71737a, ""));
            this.f71738b.add(g1Var);
        }
        return z16;
    }
}
