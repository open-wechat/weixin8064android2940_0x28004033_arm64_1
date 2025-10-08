package eq0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes12.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f223084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f223085e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Continuation continuation) {
        super(2, continuation);
        this.f223085e = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f223085e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223084d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar = this.f223085e;
            String str = iVar.f223096g;
            int i17 = iVar.f223095f;
            this.f223084d = 1;
            if (i.a(iVar, str, i17, this) == aVar) {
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
