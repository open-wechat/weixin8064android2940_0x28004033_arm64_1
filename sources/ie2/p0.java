package ie2;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.kd1;

/* loaded from: classes3.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f269568d;

    /* renamed from: e */
    public final /* synthetic */ q0 f269569e;

    /* renamed from: f */
    public final /* synthetic */ TextView f269570f;

    /* renamed from: g */
    public final /* synthetic */ long f269571g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f269572h;

    /* renamed from: i */
    public final /* synthetic */ kd1 f269573i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, TextView textView, long j16, com.tencent.mm.plugin.finder.live.view.k0 k0Var, kd1 kd1Var, Continuation continuation) {
        super(2, continuation);
        this.f269569e = q0Var;
        this.f269570f = textView;
        this.f269571g = j16;
        this.f269572h = k0Var;
        this.f269573i = kd1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f269569e, this.f269570f, this.f269571g, this.f269572h, this.f269573i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f269568d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q0 q0Var = this.f269569e;
            TextView textView = this.f269570f;
            long j16 = this.f269571g;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f269572h;
            String string = this.f269573i.getString(7);
            if (string == null) {
                string = "";
            }
            this.f269568d = 1;
            obj = q0.e(q0Var, textView, j16, k0Var, string, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
