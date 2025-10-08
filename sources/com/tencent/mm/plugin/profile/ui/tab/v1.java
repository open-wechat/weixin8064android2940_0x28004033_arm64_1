package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.d95;
import wq4.gc3;

/* loaded from: classes8.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f145390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gc3 f145391e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(v2 v2Var, gc3 gc3Var) {
        super(0);
        this.f145390d = v2Var;
        this.f145391e = gc3Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList<d95> linkedList;
        v2 v2Var = this.f145390d;
        v2Var.g().setAlpha(0.0f);
        v2Var.g().setVisibility(0);
        v2Var.g().animate().alpha(1.0f).setDuration(200L).start();
        BizProfileFollowMoreView bizProfileFollowMoreViewG = v2Var.g();
        com.tencent.mm.storage.d3 d3Var = v2Var.f145398f;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        gc3 gc3Var = this.f145391e;
        boolean z16 = gc3Var != null;
        int i16 = v2Var.f145396d.f145383v;
        Object value = ((oh5.n) v2Var.D).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        Integer numValueOf = Integer.valueOf(((View) value).getWidth());
        ArrayList arrayList = bizProfileFollowMoreViewG.f145428n;
        arrayList.clear();
        bizProfileFollowMoreViewG.f145429o = strH1;
        bizProfileFollowMoreViewG.f145431q = new ng3.b(gc3Var != null ? Integer.valueOf(gc3Var.f399791g) : null, i16, gc3Var != null ? gc3Var.f399790f : null, null, 0, 24, null);
        if (gc3Var != null && (linkedList = gc3Var.f399788d) != null) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (d95 d95Var : linkedList) {
                kotlin.jvm.internal.o.d(d95Var);
                ng3.b bVar = bizProfileFollowMoreViewG.f145431q;
                if (bVar == null) {
                    kotlin.jvm.internal.o.o("reportInfo");
                    throw null;
                }
                arrayList2.add(new hg3.a(d95Var, bVar));
            }
            arrayList.addAll(arrayList2);
        }
        zs4.b.g(new ng3.i(bizProfileFollowMoreViewG, z16, gc3Var, numValueOf));
        return oh5.f0.f319900a;
    }
}
