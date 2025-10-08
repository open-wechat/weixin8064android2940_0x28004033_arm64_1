package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ka extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f110075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ab f110076e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(m82.h hVar, Continuation continuation, ab abVar) {
        super(2, continuation);
        this.f110075d = hVar;
        this.f110076e = abVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ka(this.f110075d, continuation, this.f110076e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ka kaVar = (ka) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kaVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f110075d).f303333b).f303331a;
        if (jVar != null) {
            ab abVar = this.f110076e;
            com.tencent.mm.sdk.platformtools.m2.j(abVar.H, "add red packet failed errCode = " + jVar.f23798f + ", errType = " + jVar.f23797e, null);
            String string = jVar.f23799g;
            if (string == null || string.length() == 0) {
                string = abVar.f111497e.getString(R.string.e8m);
            }
            tw4.u7.makeText(abVar.f111497e, string, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
