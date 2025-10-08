package g10;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f234920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f234921e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i8 i8Var, i8 i8Var2, Continuation continuation) {
        super(2, continuation);
        this.f234920d = i8Var;
        this.f234921e = i8Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f234920d, this.f234921e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i8 i8Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v40.w wVar = (v40.w) n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        String strGa = ((u40.u) wVar).ga(this.f234920d, 2);
        if (!x8.K0(strGa) && (i8Var = this.f234921e) != null) {
            ((u40.u) ((v40.w) n0.c(v40.w.class))).sa(i8Var, 2, strGa);
        }
        return oh5.f0.f319900a;
    }
}
