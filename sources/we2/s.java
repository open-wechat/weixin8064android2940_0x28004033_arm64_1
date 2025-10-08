package we2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import sf2.j5;

/* loaded from: classes.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f391408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f391410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m82.h hVar, Continuation continuation, String str, j5 j5Var) {
        super(2, continuation);
        this.f391408d = hVar;
        this.f391409e = str;
        this.f391410f = j5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f391408d, continuation, this.f391409e, this.f391410f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j(this.f391409e, "addSeeLater success " + this.f391410f, null);
        return oh5.f0.f319900a;
    }
}
