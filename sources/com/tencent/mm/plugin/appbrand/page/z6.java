package com.tencent.mm.plugin.appbrand.page;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class z6 implements ea {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f7 f82210a;

    public z6(f7 f7Var) {
        this.f82210a = f7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ea
    public void a(int i16, int i17, boolean z16, boolean z17) {
        Iterator it = new HashSet(this.f82210a.I).iterator();
        while (it.hasNext()) {
            ea eaVar = (ea) it.next();
            if (eaVar != null) {
                eaVar.a(i16, i17, z16, z17);
            }
        }
    }
}
