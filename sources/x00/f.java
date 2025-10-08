package x00;

import android.content.Context;
import bd0.p1;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public Object f419105d;

    /* renamed from: e */
    public int f419106e;

    /* renamed from: f */
    public final /* synthetic */ h f419107f;

    /* renamed from: g */
    public final /* synthetic */ Context f419108g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f419107f = hVar;
        this.f419108g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f419107f, this.f419108g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419106e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hVar = this.f419107f;
            this.f419105d = hVar;
            this.f419106e = 1;
            obj = h.a(hVar, "mine_page", null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            hVar = (h) this.f419105d;
            ResultKt.throwOnFailure(obj);
        }
        this.f419105d = null;
        this.f419106e = 2;
        if (h.b(hVar, (p1) obj, this.f419108g, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
