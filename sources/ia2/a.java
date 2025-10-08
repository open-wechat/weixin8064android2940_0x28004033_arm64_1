package ia2;

import com.tencent.mm.view.MMPAGView;
import di5.p;
import hd2.t;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public int f268904d;

    /* renamed from: e */
    public final /* synthetic */ d f268905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Continuation continuation) {
        super(2, continuation);
        this.f268905e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f268905e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268904d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t tVar = t.f260675a;
            hd2.h hVar = hd2.h.f260638r;
            MMPAGView mMPAGView = this.f268905e.f268908a;
            this.f268904d = 1;
            if (tVar.d(hVar, mMPAGView, this) == aVar) {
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
