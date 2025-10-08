package bs0;

import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f17617d;

    /* renamed from: e */
    public final /* synthetic */ MMMusicManager f17618e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MMMusicManager mMMusicManager, Continuation continuation) {
        super(2, continuation);
        this.f17618e = mMMusicManager;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f17618e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f17617d;
        MMMusicManager mMMusicManager = this.f17618e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rs0.h hVar = mMMusicManager.f65642m;
            if (hVar != null) {
                this.f17617d = 1;
                if (hVar.d(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mMMusicManager.f65642m = null;
        return oh5.f0.f319900a;
    }
}
