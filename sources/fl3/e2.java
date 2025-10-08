package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterWeUIDemoUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f231345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterWeUIDemoUI f231346e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231346e = repairerFlutterWeUIDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f231346e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231345d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI = this.f231346e;
            bd0.p1 p1Var = repairerFlutterWeUIDemoUI.f;
            if (p1Var != null) {
                this.f231345d = 1;
                if (p1Var.h(repairerFlutterWeUIDemoUI, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
