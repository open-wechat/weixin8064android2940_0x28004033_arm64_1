package ld2;

import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f297550d;

    /* renamed from: e */
    public Object f297551e;

    /* renamed from: f */
    public Object f297552f;

    /* renamed from: g */
    public Object f297553g;

    /* renamed from: h */
    public int f297554h;

    /* renamed from: i */
    public final /* synthetic */ e1 f297555i;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.h0 f297556m;

    /* renamed from: n */
    public final /* synthetic */ String f297557n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(e1 e1Var, kotlin.jvm.internal.h0 h0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f297555i = e1Var;
        this.f297556m = h0Var;
        this.f297557n = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f297555i, this.f297556m, this.f297557n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        e1 e1Var;
        kotlin.jvm.internal.h0 h0Var;
        String str;
        kotlinx.coroutines.sync.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f297554h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1Var = this.f297555i;
            kotlinx.coroutines.sync.d dVar2 = e1Var.f297604j;
            this.f297550d = dVar2;
            kotlin.jvm.internal.h0 h0Var2 = this.f297556m;
            this.f297551e = h0Var2;
            this.f297552f = e1Var;
            String str2 = this.f297557n;
            this.f297553g = str2;
            this.f297554h = 1;
            kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar2;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
            str = str2;
            dVar = kVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f297553g;
            e1Var = (e1) this.f297552f;
            h0Var = (kotlin.jvm.internal.h0) this.f297551e;
            dVar = (kotlinx.coroutines.sync.d) this.f297550d;
            ResultKt.throwOnFailure(obj);
        }
        try {
            h0Var.f292782d = ((LinkedHashMap) e1Var.f297603i).getOrDefault(str, null);
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            throw th6;
        }
    }
}
