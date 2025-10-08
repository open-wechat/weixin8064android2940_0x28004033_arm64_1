package y62;

import com.tencent.mm.protocal.protobuf.FinderMedia;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class sf extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431692d;

    /* renamed from: e */
    public final /* synthetic */ ag f431693e;

    /* renamed from: f */
    public final /* synthetic */ FinderMedia f431694f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(ag agVar, FinderMedia finderMedia, Continuation continuation) {
        super(2, continuation);
        this.f431693e = agVar;
        this.f431694f = finderMedia;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sf(this.f431693e, this.f431694f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((sf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431692d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ag agVar = this.f431693e;
            com.tencent.mm.sdk.platformtools.m2.j(agVar.f430229m, "[continuePost] mainjob step2", null);
            md2.k4 k4Var = md2.k4.f304092a;
            tb2.e liveRoomData = agVar.getStore().getLiveRoomData();
            rf rfVar = new rf(agVar, this.f431694f);
            this.f431692d = 1;
            if (k4Var.t2(liveRoomData, rfVar, this) == aVar) {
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
