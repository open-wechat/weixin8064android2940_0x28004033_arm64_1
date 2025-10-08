package ua5;

import com.tencent.mm.zoomimage.ZoomImageView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.d;
import oh5.f0;
import vh5.l;

/* loaded from: classes14.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f371692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ZoomImageView f371693e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ZoomImageView zoomImageView, Continuation continuation) {
        super(2, continuation);
        this.f371693e = zoomImageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f371693e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f371692d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ZoomImageView zoomImageView = this.f371693e;
            e3 e3Var = zoomImageView.getZoomable().Q;
            a aVar2 = new a(zoomImageView);
            this.f371692d = 1;
            if (((g3) e3Var).a(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new d();
    }
}
