package g4;

import android.view.View;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y1 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public int f235971e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f235972f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f235973g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(View view, Continuation continuation) {
        super(2, continuation);
        this.f235973g = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y1 y1Var = new y1(this.f235973g, continuation);
        y1Var.f235972f = obj;
        return y1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y1) create((vk5.n) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3 = uh5.a.f373049d;
        int i16 = this.f235971e;
        View view = this.f235973g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vk5.n nVar = (vk5.n) this.f235972f;
            this.f235972f = nVar;
            this.f235971e = 1;
            nVar.b(view, this);
            return obj3;
        }
        Object obj4 = oh5.f0.f319900a;
        if (i16 == 1) {
            vk5.n nVar2 = (vk5.n) this.f235972f;
            ResultKt.throwOnFailure(obj);
            if (view instanceof ViewGroup) {
                v1 v1Var = new v1((ViewGroup) view, null);
                this.f235972f = null;
                this.f235971e = 2;
                nVar2.getClass();
                vk5.m mVar = new vk5.m();
                mVar.f384148g = uh5.f.a(v1Var, mVar, mVar);
                vk5.m mVar2 = (vk5.m) nVar2;
                if (mVar.hasNext()) {
                    mVar2.f384147f = mVar;
                    mVar2.f384145d = 2;
                    mVar2.f384148g = this;
                    obj2 = uh5.a.f373049d;
                } else {
                    obj2 = obj4;
                }
                if (obj2 != uh5.a.f373049d) {
                    obj2 = obj4;
                }
                if (obj2 == obj3) {
                    return obj3;
                }
            }
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj4;
    }
}
