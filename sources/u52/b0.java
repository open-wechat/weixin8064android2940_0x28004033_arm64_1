package u52;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f370069e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f370069e = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f370069e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        jp1 liveInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370068d;
        c0 c0Var = this.f370069e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f370068d = 1;
            obj = c0.b(c0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderObject finderObject = (FinderObject) obj;
        if (finderObject != null) {
            jp1 liveInfo2 = finderObject.getLiveInfo();
            Long l16 = null;
            Long l17 = liveInfo2 != null ? new Long(liveInfo2.getLong(0)) : null;
            FinderItem finderItem = c0Var.f370078g;
            if (finderItem != null && (liveInfo = finderItem.getLiveInfo()) != null) {
                l16 = new Long(liveInfo.getLong(0));
            }
            if (!kotlin.jvm.internal.o.b(l17, l16)) {
                c0Var.f370078g = FinderItem.Companion.a(finderObject, 0);
            }
        }
        c0Var.d();
        return f0.f319900a;
    }
}
