package pb3;

import com.tencent.mm.plugin.mvvmlist.MMSearchLiveList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMSearchLiveList f326413e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f326414f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MMSearchLiveList mMSearchLiveList, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f326413e = mMSearchLiveList;
        this.f326414f = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f326413e, this.f326414f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326412d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMSearchLiveList mMSearchLiveList = this.f326413e;
            kotlinx.coroutines.flow.j jVarA = mMSearchLiveList.A.a(mMSearchLiveList.f143234g, new v0(this.f326414f, mMSearchLiveList.f143247w.get(), 0, mMSearchLiveList.f143232e.f326460b));
            e eVar = new e(mMSearchLiveList);
            this.f326412d = 1;
            if (jVarA.a(eVar, this) == aVar) {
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
