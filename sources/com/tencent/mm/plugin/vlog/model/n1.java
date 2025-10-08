package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class n1 implements q65.f {

    /* renamed from: a, reason: collision with root package name */
    public final h1 f165625a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f165626b;

    /* renamed from: c, reason: collision with root package name */
    public final ra5.p f165627c;

    public n1(h1 composition, HashMap labelMap, ra5.p pVar) {
        kotlin.jvm.internal.o.g(composition, "composition");
        kotlin.jvm.internal.o.g(labelMap, "labelMap");
        this.f165625a = composition;
        this.f165626b = labelMap;
        this.f165627c = pVar;
    }

    @Override // q65.f
    public void a(long j16) {
        ra5.p pVar;
        i1 i1VarC = x.c(this.f165625a, j16);
        Integer num = (Integer) this.f165626b.get(i1VarC != null ? i1VarC.f165545a : null);
        int iIntValue = num != null ? num.intValue() : -1;
        if (!((ArrayList) kb4.g.f288280i).contains(Integer.valueOf(iIntValue)) || (pVar = this.f165627c) == null) {
            return;
        }
        VLogEffectJNI.INSTANCE.setScene$renderlib_release(pVar.f343886c, iIntValue);
    }

    @Override // q65.f
    public void b() {
    }
}
