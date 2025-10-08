package dd0;

import io.flutter.Log;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f210135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f210136f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(t tVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f210135e = tVar;
        this.f210136f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f210135e, this.f210136f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210134d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t tVar = this.f210135e;
            b bVar = new b(this.f210136f);
            this.f210134d = 1;
            Log.i(tVar.f210175d, tVar + " flush start");
            h0 h0Var = new h0();
            h0 h0Var2 = new h0();
            h0 h0Var3 = new h0();
            synchronized (tVar.f210196y) {
                h0Var.f292782d = new LinkedList(tVar.f210196y);
                tVar.f210196y.clear();
            }
            synchronized (tVar.f210197z) {
                h0Var2.f292782d = new LinkedList(tVar.f210197z);
                tVar.f210197z.clear();
            }
            synchronized (tVar.A) {
                h0Var3.f292782d = new LinkedList(tVar.A);
                tVar.A.clear();
            }
            kotlinx.coroutines.l.d(tVar.f210192u, tVar.f210193v, null, new m(tVar, h0Var, h0Var2, h0Var3, bVar, null), 2, null);
            if (Boolean.TRUE == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
