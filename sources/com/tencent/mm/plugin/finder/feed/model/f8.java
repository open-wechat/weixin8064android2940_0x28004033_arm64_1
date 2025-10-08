package com.tencent.mm.plugin.finder.feed.model;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.p11;
import wq4.x71;

/* loaded from: classes2.dex */
public final class f8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f101995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j8 f101996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f101997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p11 f101998g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f101999h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pj0.r f102000i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(j8 j8Var, Object obj, p11 p11Var, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, pj0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f101996e = j8Var;
        this.f101997f = obj;
        this.f101998g = p11Var;
        this.f101999h = n0Var;
        this.f102000i = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f8(this.f101996e, this.f101997f, this.f101998g, this.f101999h, this.f102000i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f101995d;
        Object obj2 = this.f101997f;
        j8 j8Var = this.f101996e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = ((p8) obj2).f102397a;
            c65.c cVar = j8Var.f102228m;
            this.f101995d = 1;
            j8Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            String tag = j8Var.getTAG();
            StringBuilder sb6 = new StringBuilder("lbsStreamFetchImpl pullType=");
            sb6.append(i17);
            sb6.append('(');
            p11 p11Var = this.f101998g;
            sb6.append(p11Var.getInteger(4));
            sb6.append(") location=");
            x71 x71Var = (x71) p11Var.getCustom(5);
            sb6.append(x71Var != null ? j8.c(j8Var, x71Var) : null);
            sb6.append(",real_location=");
            x71 x71Var2 = (x71) p11Var.getCustom(6);
            sb6.append(x71Var2 != null ? j8.c(j8Var, x71Var2) : null);
            sb6.append(",lastBuffer=");
            sb6.append(p11Var.getByteString(2));
            com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
            ma5.g gVarJ = ((qp2.j) p11Var.d()).j();
            if (cVar != null) {
                gVarJ.m(cVar);
            }
            gVarJ.K(new h8(nVar, j8Var, i17, p11Var));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q8 q8Var = (q8) obj;
        this.f101999h.onFetchDone(q8Var);
        this.f102000i.b(pj0.u.f327774f);
        com.tencent.mm.sdk.platformtools.m2.j(j8Var.getTAG(), "lbsStreamFetch pullType=" + ((p8) obj2).f102397a + " end," + q8Var, null);
        return oh5.f0.f319900a;
    }
}
