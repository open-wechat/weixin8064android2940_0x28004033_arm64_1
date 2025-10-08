package b92;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dj1;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ka2.w f13361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dj1 f13362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f13363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ka2.w wVar, dj1 dj1Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f13361d = wVar;
        this.f13362e = dj1Var;
        this.f13363f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f13361d, this.f13362e, this.f13363f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        LiveMutableData liveMutableData = ((h62.t) this.f13361d.P0(h62.t.class)).f259306n;
        String string = this.f13363f.getString(R.string.djc);
        dj1 dj1Var = this.f13362e;
        dj1Var.set(2, string);
        dj1Var.set(3, 0);
        liveMutableData.postValue(dj1Var);
        return oh5.f0.f319900a;
    }
}
