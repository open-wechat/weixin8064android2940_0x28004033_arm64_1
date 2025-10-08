package o44;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f316514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f316515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f316516f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MMFragmentActivity mMFragmentActivity, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f316515e = mMFragmentActivity;
        this.f316516f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f316515e, this.f316516f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f316514d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.TeenModeUtil", "checkTeenPwdForEnter", null);
            x xVar = x.f316524a;
            this.f316514d = 1;
            obj = x.a(xVar, this.f316515e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f316516f;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return f0.f319900a;
    }
}
