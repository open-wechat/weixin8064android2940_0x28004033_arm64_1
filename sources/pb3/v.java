package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f326488f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f326489g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f326490h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MvvmList mvvmList, Object obj, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f326487e = mvvmList;
        this.f326488f = obj;
        this.f326489g = i16;
        this.f326490h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f326487e, this.f326488f, this.f326489g, this.f326490h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326486d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j(this.f326487e.c(), "check load more", null);
            MvvmList mvvmList = this.f326487e;
            if (mvvmList.f143237m) {
                m2.j(mvvmList.c(), "already loading", null);
            } else {
                int i17 = mvvmList.f143247w.get();
                Object obj2 = this.f326488f;
                int i18 = this.f326489g;
                di5.l lVar = this.f326490h;
                this.f326486d = 1;
                if (mvvmList.h(i17, obj2, i18, lVar, this) == aVar) {
                    return aVar;
                }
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
