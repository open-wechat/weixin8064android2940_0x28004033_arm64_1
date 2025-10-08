package y62;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.gi0;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class au extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju f430259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430260e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au(ju juVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f430259d = juVar;
        this.f430260e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new au(this.f430259d, this.f430260e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((au) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ju juVar = this.f430259d;
        boolean zIsEmpty = juVar.f431038m.isEmpty();
        oh5.f0 f0Var = oh5.f0.f319900a;
        kotlin.jvm.internal.h0 h0Var = this.f430260e;
        if (zIsEmpty) {
            juVar.f431038m.addAll((Collection) h0Var.f292782d);
            d72.b.M3(juVar, aj0.b.W4, null, 2, null);
            return f0Var;
        }
        juVar.f431038m.addAll((Collection) h0Var.f292782d);
        gi0 gi0Var = (gi0) juVar.E3(gi0.class);
        if (gi0Var == null) {
            return null;
        }
        gi0Var.u1((List) h0Var.f292782d);
        return f0Var;
    }
}
