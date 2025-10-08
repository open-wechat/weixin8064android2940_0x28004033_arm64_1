package com.tencent.mm.plugin.finder.profile.uic;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bb2;

/* loaded from: classes2.dex */
public final class md extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f117127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f117128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f117129f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(List list, od odVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f117127d = list;
        this.f117128e = odVar;
        this.f117129f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new md(this.f117127d, this.f117128e, this.f117129f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        md mdVar = (md) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mdVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        List<sf2.j5> list = this.f117127d;
        if (list != null) {
            for (sf2.j5 j5Var : list) {
                if (j5Var instanceof sf2.t4) {
                    sf2.t4 t4Var = (sf2.t4) j5Var;
                    od odVar = this.f117128e;
                    di5.l lVar = this.f117129f;
                    if (!odVar.B3(t4Var, lVar)) {
                        bb2 bb2Var = t4Var.f355607e;
                        String string = bb2Var != null ? bb2Var.getString(3) : null;
                        if (!(string == null || string.length() == 0)) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(string);
                            zz.u uVar = (zz.u) bv4.n0.c(zz.u.class);
                            ArrayList arrayList2 = new ArrayList();
                            ((yz.q) uVar).getClass();
                            for (gl.j3 j3Var : vz1.o1.O(arrayList, arrayList2, 7, null, null, null)) {
                                odVar.f117200d.put(j3Var.field_sourceId, j3Var);
                            }
                            odVar.B3(t4Var, lVar);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
