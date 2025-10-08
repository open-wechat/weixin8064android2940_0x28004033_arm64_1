package xh1;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f423725d;

    /* renamed from: e */
    public final /* synthetic */ k f423726e;

    /* renamed from: f */
    public final /* synthetic */ View f423727f;

    /* renamed from: g */
    public final /* synthetic */ yh1.b f423728g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar, View view, yh1.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f423726e = kVar;
        this.f423727f = view;
        this.f423728g = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f423726e, this.f423727f, this.f423728g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f423725d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f423725d = 1;
            k.a(this.f423726e, this.f423727f, this.f423728g, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
