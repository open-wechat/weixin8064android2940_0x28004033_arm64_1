package x72;

import com.tencent.mm.plugin.finder.assist.y3;
import com.tencent.mm.plugin.finder.live.view.k0;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f421229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f421230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f421231f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z16, k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f421230e = z16;
        this.f421231f = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f421230e, this.f421231f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f421229d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y3 y3Var = y3.f97199a;
            this.f421229d = 1;
            obj = y3Var.a(524288, this.f421230e, this.f421231f, this);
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
