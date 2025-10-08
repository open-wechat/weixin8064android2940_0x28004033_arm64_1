package a01;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f37d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f38e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f39f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f40g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f41h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f42i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(kotlinx.coroutines.flow.j jVar, int i16, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f38e = jVar;
        this.f39f = i16;
        this.f40g = str;
        this.f41h = str2;
        this.f42i = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f38e, this.f39f, this.f40g, this.f41h, this.f42i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f37d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = new a(this.f39f, this.f40g, this.f41h, this.f42i);
            this.f37d = 1;
            if (this.f38e.a(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
