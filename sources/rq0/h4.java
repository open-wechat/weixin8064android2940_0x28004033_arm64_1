package rq0;

import android.app.Activity;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h4 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f347993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f347994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f347995f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(c5 c5Var, int i16, int[] iArr, Continuation continuation) {
        super(1, continuation);
        this.f347993d = c5Var;
        this.f347994e = i16;
        this.f347995f = iArr;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new h4(this.f347993d, this.f347994e, this.f347995f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h4 h4Var = (h4) create((Continuation) obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Activity context = this.f347993d.getContext();
        int[] iArr = this.f347995f;
        mr0.q.a(context, this.f347994e, Arrays.copyOf(iArr, iArr.length));
        return oh5.f0.f319900a;
    }
}
