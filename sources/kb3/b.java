package kb3;

import com.tencent.mm.plugin.mv.ui.widget.MvFrameListView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ib3.i f288173e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cc4.a f288174f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MvFrameListView f288175g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ib3.i iVar, cc4.a aVar, MvFrameListView mvFrameListView, Continuation continuation) {
        super(2, continuation);
        this.f288173e = iVar;
        this.f288174f = aVar;
        this.f288175g = mvFrameListView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f288173e, this.f288174f, this.f288175g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288172d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ib3.i iVar = this.f288173e;
            iVar.getClass();
            cc4.a track = this.f288174f;
            kotlin.jvm.internal.o.g(track, "track");
            kotlinx.coroutines.flow.e eVar = new kotlinx.coroutines.flow.e(iVar.a(track).f269188e.e(), false, null, 0, null, 28, null);
            a aVar2 = new a(track, this.f288175g);
            this.f288172d = 1;
            if (eVar.a(aVar2, this) == aVar) {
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
