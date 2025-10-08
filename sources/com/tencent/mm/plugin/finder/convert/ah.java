package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import wq4.af2;

/* loaded from: classes2.dex */
public final class ah extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ji f97374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h42.a f97375e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(ji jiVar, h42.a aVar) {
        super(0);
        this.f97374d = jiVar;
        this.f97375e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerViewL;
        h42.s sVar = (h42.s) this.f97375e;
        ji jiVar = this.f97374d;
        ArrayList arrayListT = jiVar.t();
        sf2.j5 j5Var = arrayListT != null ? (sf2.j5) ph5.n0.Y(arrayListT, sVar.f258973l) : null;
        boolean z16 = false;
        if (j5Var != null && (j5Var instanceof sf2.l1)) {
            af2 place_holder_info = ((sf2.l1) j5Var).getFeedObject().getFeedObject().getPlace_holder_info();
            if ((place_holder_info != null ? place_holder_info.getInteger(2) : 0) == 8) {
                z16 = true;
            }
        }
        if (z16) {
            c75.s0 s0Var = jiVar.f98107q;
            recyclerViewL = s0Var != null ? s0Var.l() : null;
            if (recyclerViewL != null) {
                recyclerViewL.setDescendantFocusability(262144);
            }
        } else {
            c75.s0 s0Var2 = jiVar.f98107q;
            recyclerViewL = s0Var2 != null ? s0Var2.l() : null;
            if (recyclerViewL != null) {
                recyclerViewL.setDescendantFocusability(131072);
            }
        }
        return oh5.f0.f319900a;
    }
}
