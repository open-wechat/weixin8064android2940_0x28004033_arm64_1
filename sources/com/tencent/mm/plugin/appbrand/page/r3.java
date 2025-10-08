package com.tencent.mm.plugin.appbrand.page;

import java.util.Comparator;

/* loaded from: classes6.dex */
public class r3 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f81963d;

    public r3(g3 g3Var) {
        this.f81963d = g3Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        eb1.j jVar = (eb1.j) obj;
        eb1.j jVar2 = (eb1.j) obj2;
        g3 g3Var = this.f81963d;
        eb1.l lVarX = g3Var.getCurrentPage().x(jVar.a());
        eb1.l lVarX2 = g3Var.getCurrentPage().x(jVar2.a());
        if (lVarX == null) {
            return 1;
        }
        if (lVarX2 == null) {
            return -1;
        }
        return jVar2.priority().f220061a - jVar.priority().f220061a;
    }
}
