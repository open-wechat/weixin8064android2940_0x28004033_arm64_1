package cz4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207159f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f207160g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(View view, yy4.f fVar, i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f207158e = view;
        this.f207159f = fVar;
        this.f207160g = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f207158e, this.f207159f, this.f207160g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207157d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ox.o1 o1Var = (ox.o1) bv4.n0.c(ox.o1.class);
            Context context = this.f207158e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = this.f207159f.f440593e;
            if (str == null) {
                str = "";
            }
            this.f207157d = 1;
            if (((nx.l) o1Var).Na(context, str, this.f207160g, this) == aVar) {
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
