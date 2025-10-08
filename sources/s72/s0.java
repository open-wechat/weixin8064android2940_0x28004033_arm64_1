package s72;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.id;
import wq4.jp1;
import wq4.qh2;
import wq4.xa1;

/* loaded from: classes2.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353302d;

    /* renamed from: e */
    public final /* synthetic */ v0 f353303e;

    /* renamed from: f */
    public final /* synthetic */ id f353304f;

    /* renamed from: g */
    public final /* synthetic */ boolean f353305g;

    /* renamed from: h */
    public final /* synthetic */ boolean f353306h;

    /* renamed from: i */
    public final /* synthetic */ xa1 f353307i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, id idVar, boolean z16, boolean z17, xa1 xa1Var, Continuation continuation) {
        super(2, continuation);
        this.f353303e = v0Var;
        this.f353304f = idVar;
        this.f353305g = z16;
        this.f353306h = z17;
        this.f353307i = xa1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f353303e, this.f353304f, this.f353305g, this.f353306h, this.f353307i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strE;
        Context context;
        FinderItem feedObject;
        FinderObject finderObject;
        byte[] bArr;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353302d;
        v0 v0Var = this.f353303e;
        int iQ = 0;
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
            qh2Var.set(3, this.f353307i);
            com.tencent.mm.modelbase.i iVarD = qh2Var.d();
            this.f353302d = 1;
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
        com.tencent.mm.sdk.platformtools.m2.j(v0Var.f353392e, "[likeDanmaku] errCode:" + fVar.f66521b + ", errType:" + fVar.f66520a, null);
        if (!fVar.b()) {
            id idVar = this.f353304f;
            boolean z16 = this.f353305g;
            idVar.z(z16);
            idVar.c(this.f353306h);
            if (z16) {
                iQ = idVar.q() + 1;
            } else {
                int iQ2 = idVar.q() - 1;
                if (iQ2 >= 0) {
                    iQ = iQ2;
                }
            }
            idVar.u(iQ);
        }
        return oh5.f0.f319900a;
    }
}
