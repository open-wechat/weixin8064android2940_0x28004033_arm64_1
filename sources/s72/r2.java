package s72;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;
import wq4.ri1;
import wq4.s52;

/* loaded from: classes2.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353284d;

    /* renamed from: e */
    public final /* synthetic */ n3 f353285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(n3 n3Var, Continuation continuation) {
        super(2, continuation);
        this.f353285e = n3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f353285e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objV;
        FinderItem feedObject;
        String userName;
        FinderItem feedObject2;
        FinderObject feedObject3;
        jp1 liveInfo;
        FinderItem feedObject4;
        com.tencent.mm.protobuf.g byteString;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353284d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            n3 n3Var = this.f353285e;
            BaseFinderFeed baseFinderFeed = n3Var.f369882d.f369889h;
            long j16 = 0;
            long id6 = (baseFinderFeed == null || (feedObject4 = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject4.getId();
            u42.g gVar = n3Var.f369882d;
            BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
            if (baseFinderFeed2 != null && (feedObject2 = baseFinderFeed2.getFeedObject()) != null && (feedObject3 = feedObject2.getFeedObject()) != null && (liveInfo = feedObject3.getLiveInfo()) != null) {
                j16 = liveInfo.getLong(0);
            }
            BaseFinderFeed baseFinderFeed3 = gVar.f369889h;
            String str = (baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null || (userName = feedObject.getUserName()) == null) ? "" : userName;
            this.f353284d = 1;
            ((f12.a1) qaVar).getClass();
            objV = uk2.i3.f373753a.v(id6, j16, 2, str, this);
            if (objV == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objV = obj;
        }
        s52 s52Var = (s52) objV;
        ri1 ri1Var = new ri1();
        byte[] bArrG = (s52Var == null || (byteString = s52Var.getByteString(1)) == null) ? null : byteString.g();
        if (bArrG != null) {
            try {
                ri1Var.parseFrom(bArrG);
                return ri1Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        return null;
    }
}
