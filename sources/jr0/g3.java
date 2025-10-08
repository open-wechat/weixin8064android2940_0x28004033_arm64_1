package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f282596d;

    /* renamed from: e */
    public final /* synthetic */ z7 f282597e;

    /* renamed from: f */
    public final /* synthetic */ String f282598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(z7 z7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f282597e = z7Var;
        this.f282598f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g3(this.f282597e, this.f282598f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        zj0.p0 p0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282596d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f282597e.f283111s != v.f282944f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "clearMusic >> but state is " + this.f282597e.f283111s, null);
                return null;
            }
            zj0.p0 p0Var2 = this.f282597e.H;
            if (p0Var2 == null) {
                bool = null;
                if (!kotlin.jvm.internal.o.b(bool, Boolean.TRUE) && (p0Var = this.f282597e.H) != null) {
                    return p0Var.P(this.f282598f);
                }
            }
            String str = this.f282598f;
            f3 f3Var = f3.f282571a;
            this.f282596d = 1;
            obj = p0Var2.D(str, f3Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        bool = (Boolean) obj;
        return !kotlin.jvm.internal.o.b(bool, Boolean.TRUE) ? null : null;
    }
}
