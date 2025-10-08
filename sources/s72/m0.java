package s72;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.fd;
import wq4.jp1;
import wq4.qh2;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353122d;

    /* renamed from: e */
    public final /* synthetic */ v0 f353123e;

    /* renamed from: f */
    public final /* synthetic */ fd f353124f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(v0 v0Var, fd fdVar, Continuation continuation) {
        super(2, continuation);
        this.f353123e = v0Var;
        this.f353124f = fdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f353123e, this.f353124f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String strE;
        Context context;
        FinderItem feedObject;
        FinderObject finderObject;
        byte[] bArr;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353122d;
        v0 v0Var = this.f353123e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qh2 qh2Var = new qh2();
            qh2Var.set(1, g32.i4.f235504a.a(6888));
            v42.d dVar = (v42.d) v0Var.B3(v42.d.class);
            qh2Var.set(2, (dVar == null || (bArr = ((b2) dVar).f352821x) == null) ? null : new com.tencent.mm.protobuf.g(bArr, 0, bArr.length));
            u42.g gVar = v0Var.f369882d;
            BaseFinderFeed baseFinderFeed = gVar.f369889h;
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (finderObject = feedObject.getFinderObject()) != null) {
                qh2Var.set(5, Long.valueOf(finderObject.getId()));
                qh2Var.set(6, finderObject.getObjectNonceId());
                jp1 liveInfo = finderObject.getLiveInfo();
                qh2Var.set(4, Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L));
            }
            qh2Var.set(7, 2);
            c75.s0 s0Var = gVar.f369890i;
            if (s0Var == null || (context = s0Var.f20431e) == null || (strE = np2.c.e(context)) == null) {
                strE = "";
            }
            qh2Var.set(8, strE);
            qh2Var.set(3, i62.m0.f267338w.a(this.f353124f));
            com.tencent.mm.modelbase.i iVarD = qh2Var.d();
            this.f353122d = 1;
            obj = ch0.h.b(iVarD, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.b()) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.daj);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, string, l0.f353093a);
        }
        com.tencent.mm.sdk.platformtools.m2.j(v0Var.f353392e, "[complainDanmaku] errCode:" + fVar.f66521b + ", errType:" + fVar.f66520a, null);
        return oh5.f0.f319900a;
    }
}
