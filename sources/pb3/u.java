package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f326484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f326485g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MvvmList mvvmList, Object obj, int i16, Continuation continuation) {
        super(2, continuation);
        this.f326483e = mvvmList;
        this.f326484f = obj;
        this.f326485g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f326483e, this.f326484f, this.f326485g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326482d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j(this.f326483e.c(), "check load more", null);
            MvvmList mvvmList = this.f326483e;
            if (mvvmList.f143237m) {
                m2.j(mvvmList.c(), "already loading", null);
            } else {
                int i17 = mvvmList.f143247w.get();
                Object obj2 = this.f326484f;
                int i18 = this.f326485g;
                this.f326482d = 1;
                if (MvvmList.i(mvvmList, i17, obj2, i18, null, this, 8, null) == aVar) {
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
