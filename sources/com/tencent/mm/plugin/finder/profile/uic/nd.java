package com.tencent.mm.plugin.finder.profile.uic;

import android.util.ArrayMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nd extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ sf2.t4 f117170d;

    /* renamed from: e */
    public final /* synthetic */ od f117171e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f117172f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd(sf2.t4 t4Var, od odVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f117170d = t4Var;
        this.f117171e = odVar;
        this.f117172f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nd(this.f117170d, this.f117171e, this.f117172f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        nd ndVar = (nd) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ndVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayMap arrayMap = this.f117171e.f117200d;
        sf2.t4 t4Var = this.f117170d;
        gl.j3 j3Var = (gl.j3) arrayMap.get(t4Var.K1());
        t4Var.f355611i = j3Var;
        t4Var.f355610h = j3Var != null;
        di5.l lVar = this.f117172f;
        if (lVar != null) {
            lVar.invoke(t4Var);
        }
        return oh5.f0.f319900a;
    }
}
