package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ew extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430584d;

    /* renamed from: e, reason: collision with root package name */
    public int f430585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rw f430586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f430587g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(rw rwVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f430586f = rwVar;
        this.f430587g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ew(this.f430586f, this.f430587g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ew) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430585e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rw rwVar = this.f430586f;
            String str2 = rwVar.f431654m;
            StringBuilder sb6 = new StringBuilder("start download anim ");
            String str3 = this.f430587g;
            sb6.append(str3);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            if (x52.nl.f420402a.a(s65.x5.I1)) {
                yi.j jVarA = pe2.d.f326752a.a();
                String str4 = rwVar.f431654m;
                this.f430584d = str3;
                this.f430585e = 1;
                obj = ((cy0.m) jVarA).j(str3, str4, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                yi.j jVarA2 = pe2.d.f326752a.a();
                String str5 = rwVar.f431654m;
                this.f430584d = str3;
                this.f430585e = 2;
                obj = ((cy0.m) jVarA2).h(str3, str5, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            str = str3;
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f430584d;
            ResultKt.throwOnFailure(obj);
        }
        return new oh5.l(str, obj);
    }
}
