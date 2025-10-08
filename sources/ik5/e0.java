package ik5;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import ti5.v1;

/* loaded from: classes14.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f270704d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var) {
        super(1);
        this.f270704d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g it = (sj5.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i0 i0Var = this.f270704d;
        Map map = i0Var.f270717a;
        uj5.j0 PARSER = nj5.j0.B;
        kotlin.jvm.internal.o.f(PARSER, "PARSER");
        byte[] bArr = (byte[]) ((LinkedHashMap) map).get(it);
        l0 l0Var = i0Var.f270725i;
        Collection<nj5.j0> collectionV = bArr != null ? vk5.d0.v(vk5.v.d(new c0(PARSER, new ByteArrayInputStream(bArr), l0Var))) : ph5.p0.f327427d;
        ArrayList arrayList = new ArrayList(collectionV.size());
        for (nj5.j0 j0Var : collectionV) {
            gk5.s0 s0Var = l0Var.f270735b.f248048i;
            kotlin.jvm.internal.o.d(j0Var);
            v1 v1VarE = s0Var.e(j0Var);
            if (!l0Var.r(v1VarE)) {
                v1VarE = null;
            }
            if (v1VarE != null) {
                arrayList.add(v1VarE);
            }
        }
        l0Var.j(it, arrayList);
        return tk5.a.b(arrayList);
    }
}
