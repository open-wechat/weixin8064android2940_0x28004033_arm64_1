package ik5;

import java.util.LinkedHashMap;
import java.util.Set;
import ph5.q1;

/* loaded from: classes14.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f270731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var) {
        super(0);
        this.f270731d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var = this.f270731d;
        Set setN = l0Var.n();
        if (setN == null) {
            return null;
        }
        return q1.g(q1.g(l0Var.m(), ((LinkedHashMap) ((i0) l0Var.f270736c).f270719c).keySet()), setN);
    }
}
