package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.FinderLiveHonorView;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.th1;
import wq4.v11;
import wq4.w11;

/* loaded from: classes.dex */
public final class qw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yw f108027e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw(yw ywVar, Continuation continuation) {
        super(2, continuation);
        this.f108027e = ywVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qw(this.f108027e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        LinkedList list2;
        LinkedList list3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108026d;
        yw ywVar = this.f108027e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                v11 v11Var = new v11();
                v11Var.set(1, g32.i4.f235504a.a(11572));
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                v11Var.set(2, np2.c.e(context));
                int i17 = 3;
                v11Var.set(3, com.tencent.mm.protobuf.g.b(((zd2.x0) ywVar.P0(zd2.x0.class)).f444314n));
                v11Var.set(4, Long.valueOf(((zd2.x0) ywVar.P0(zd2.x0.class)).f444313m));
                v11Var.set(5, Long.valueOf(((zd2.x0) ywVar.P0(zd2.x0.class)).f444317q.getLong(0)));
                if (!((zd2.v0) ywVar.P0(zd2.v0.class)).Q) {
                    i17 = ((zd2.v0) ywVar.P0(zd2.v0.class)).D4() ? 1 : 2;
                }
                v11Var.set(6, Integer.valueOf(i17));
                com.tencent.mm.modelbase.i iVarD = v11Var.d();
                this.f108026d = 1;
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
                ywVar.L.d(ywVar.R0());
                FinderLiveHonorView finderLiveHonorView = ywVar.L;
                w11 w11Var = (w11) fVar.f66523d;
                th1 th1Var = (w11Var == null || (list3 = w11Var.getList(1)) == null) ? null : (th1) ph5.n0.Y(list3, 0);
                w11 w11Var2 = (w11) fVar.f66523d;
                th1 th1Var2 = (w11Var2 == null || (list2 = w11Var2.getList(1)) == null) ? null : (th1) ph5.n0.Y(list2, 1);
                w11 w11Var3 = (w11) fVar.f66523d;
                finderLiveHonorView.c(ywVar, th1Var, th1Var2, (w11Var3 == null || (list = w11Var3.getList(1)) == null) ? null : (th1) ph5.n0.Y(list, 2));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(ywVar.f109176q, e16.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
