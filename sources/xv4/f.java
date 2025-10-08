package xv4;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public Object f427909d;

    /* renamed from: e */
    public int f427910e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f427911f;

    /* renamed from: g */
    public final /* synthetic */ j f427912g;

    /* renamed from: h */
    public final /* synthetic */ String f427913h;

    /* renamed from: i */
    public final /* synthetic */ String f427914i;

    /* renamed from: m */
    public final /* synthetic */ boolean f427915m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(di5.l lVar, j jVar, String str, String str2, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f427911f = lVar;
        this.f427912g = jVar;
        this.f427913h = str;
        this.f427914i = str2;
        this.f427915m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f427911f, this.f427912g, this.f427913h, this.f427914i, this.f427915m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427910e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.l lVar2 = this.f427911f;
            this.f427909d = lVar2;
            this.f427910e = 1;
            Object objFa = this.f427912g.fa(this.f427913h, this.f427914i, this.f427915m, this);
            if (objFa == aVar) {
                return aVar;
            }
            lVar = lVar2;
            obj = objFa;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (di5.l) this.f427909d;
            ResultKt.throwOnFailure(obj);
        }
        lVar.invoke(obj);
        return f0.f319900a;
    }
}
