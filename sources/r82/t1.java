package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f343315f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f343316g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f343317h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(o2 o2Var, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f343314e = o2Var;
        this.f343315f = str;
        this.f343316g = str2;
        this.f343317h = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f343314e, this.f343315f, this.f343316g, this.f343317h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343313d;
        String str = this.f343316g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f343313d = 1;
            obj = this.f343314e.f4(this.f343315f, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        vq1 vq1Var = (vq1) obj;
        if (vq1Var != null) {
            ld2.w1.e(vq1Var, str, this.f343317h);
        }
        return oh5.f0.f319900a;
    }
}
