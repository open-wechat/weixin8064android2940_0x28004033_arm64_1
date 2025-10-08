package ko2;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;

/* loaded from: classes7.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f292668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f292670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(NoticeStatusView noticeStatusView, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f292669e = noticeStatusView;
        this.f292670f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f292669e, this.f292670f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f292668d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rv1 rv1Var = (rv1) this.f292670f.invoke();
            this.f292668d = 1;
            int i17 = NoticeStatusView.f124694w;
            if (this.f292669e.b(rv1Var, this) == aVar) {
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
