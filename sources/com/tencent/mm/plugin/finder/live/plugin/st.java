package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.v11;
import wq4.w11;

/* loaded from: classes.dex */
public final class st extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bu f108314e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st(bu buVar, Continuation continuation) {
        super(2, continuation);
        this.f108314e = buVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new st(this.f108314e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((st) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108313d;
        bu buVar = this.f108314e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                v11 v11Var = new v11();
                v11Var.set(1, g32.i4.f235504a.a(11572));
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                int i17 = 2;
                v11Var.set(2, np2.c.e(context));
                v11Var.set(3, com.tencent.mm.protobuf.g.b(((zd2.x0) buVar.P0(zd2.x0.class)).f444314n));
                v11Var.set(4, Long.valueOf(((zd2.x0) buVar.P0(zd2.x0.class)).f444313m));
                v11Var.set(5, Long.valueOf(((zd2.x0) buVar.P0(zd2.x0.class)).f444317q.getLong(0)));
                if (((zd2.v0) buVar.P0(zd2.v0.class)).Q) {
                    i17 = 3;
                } else if (((zd2.v0) buVar.P0(zd2.v0.class)).D4()) {
                    i17 = 1;
                }
                v11Var.set(6, Integer.valueOf(i17));
                com.tencent.mm.modelbase.i iVarD = v11Var.d();
                this.f108313d = 1;
                obj = ch0.h.b(iVarD, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
            if (fVar.b()) {
                od2.f6 f6Var = buVar.W;
                w11 w11Var = (w11) fVar.f66523d;
                f6Var.Q = w11Var != null ? w11Var.getList(1) : null;
                f6Var.y();
                f6Var.notifyDataSetChanged();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(buVar.f106153r, e16.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
