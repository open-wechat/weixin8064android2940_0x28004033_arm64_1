package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import java.util.List;

/* loaded from: classes8.dex */
public class p2 implements t6 {

    /* renamed from: a */
    public final /* synthetic */ String f71896a;

    /* renamed from: b */
    public final /* synthetic */ List f71897b;

    public p2(q2 q2Var, String str, List list) {
        this.f71896a = str;
        this.f71897b = list;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        boolean z16 = !r6Var.getName().endsWith(".nomedia");
        if (z16 && !r6Var.w()) {
            g2 g2Var = new g2(k1.h(r6Var.o().replaceFirst(this.f71896a, "")));
            FileStat.vfsStat(r6Var.o(), g2Var);
            this.f71897b.add(g2Var);
        }
        return z16;
    }
}
