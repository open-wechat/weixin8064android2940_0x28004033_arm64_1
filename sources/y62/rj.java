package y62;

import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rj extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431633d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f431634e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f431634e = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rj(this.f431634e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((rj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431633d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hd2.t tVar = hd2.t.f260675a;
            hd2.h hVar = hd2.h.f260629f;
            this.f431633d = 1;
            if (tVar.c(hVar, this.f431634e, this) == aVar) {
                return aVar;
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
