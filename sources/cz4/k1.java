package cz4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207168f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f207169g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(View view, yy4.f fVar, i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f207167e = view;
        this.f207168f = fVar;
        this.f207169g = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f207167e, this.f207168f, this.f207169g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207166d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ox.o1 o1Var = (ox.o1) bv4.n0.c(ox.o1.class);
            Context context = this.f207167e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = this.f207168f.f440593e;
            if (str == null) {
                str = "";
            }
            this.f207166d = 1;
            if (((nx.l) o1Var).Ma(context, str, this.f207169g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
