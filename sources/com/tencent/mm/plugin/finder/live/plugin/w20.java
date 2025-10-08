package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.gx1;
import wq4.v42;

/* loaded from: classes3.dex */
public final class w20 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f108791d;

    /* renamed from: e */
    public final /* synthetic */ qd2.d0 f108792e;

    /* renamed from: f */
    public final /* synthetic */ d30 f108793f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w20(m82.h hVar, Continuation continuation, qd2.d0 d0Var, d30 d30Var) {
        super(2, continuation);
        this.f108791d = hVar;
        this.f108792e = d0Var;
        this.f108793f = d30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w20(this.f108791d, continuation, this.f108792e, this.f108793f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w20 w20Var = (w20) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w20Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qd2.d0 d0Var = this.f108792e;
        gx1 gx1Var = d0Var.f335573v;
        gx1Var.set(4, Integer.valueOf(gx1Var.getInteger(4) == 0 ? 1 : 0));
        int integer = d0Var.f335573v.getInteger(4);
        d30 d30Var = this.f108793f;
        if (integer == 1) {
            Context context = d30Var.f106314d;
            tw4.u7.m(context, context.getString(R.string.e8l));
        }
        d30Var.a(d0Var);
        d30Var.getClass();
        v42 v42Var = new v42();
        v42Var.set(0, Long.valueOf(d0Var.f335623d));
        v42Var.set(1, d0Var.f335624e);
        gx1 gx1Var2 = d0Var.f335573v;
        v42Var.set(2, new com.tencent.mm.protobuf.g(gx1Var2.toByteArray()));
        v42Var.set(3, Boolean.valueOf(gx1Var2.getInteger(4) == 1));
        v42Var.set(4, d0Var.f335634r);
        v42Var.set(5, ((zd2.c6) d30Var.f106315e.a(zd2.c6.class)).L);
        com.tencent.mm.sdk.platformtools.m2.j(d30Var.f106318h, "[updateSyncExtra]  hidden_state = " + v42Var.getBoolean(3) + ", extBUf = " + v42Var.getByteString(1) + ", current_promoting_id = " + v42Var.getLong(0), null);
        qb2.nc.f334695h.h(10, v42Var);
        return oh5.f0.f319900a;
    }
}
