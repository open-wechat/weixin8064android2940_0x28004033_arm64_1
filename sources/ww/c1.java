package ww;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.y2;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.to;
import wq4.uo;
import wq4.vo;

/* loaded from: classes4.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f417665d;

    /* renamed from: e */
    public final /* synthetic */ long f417666e;

    /* renamed from: f */
    public final /* synthetic */ int f417667f;

    /* renamed from: g */
    public final /* synthetic */ f1 f417668g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(long j16, int i16, f1 f1Var, Continuation continuation) {
        super(2, continuation);
        this.f417666e = j16;
        this.f417667f = i16;
        this.f417668g = f1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f417666e, this.f417667f, this.f417668g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f417665d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("[doCgi] syncKey = ");
            long j16 = this.f417666e;
            sb6.append(j16);
            sb6.append(", scene = ");
            int i17 = this.f417667f;
            sb6.append(i17);
            m2.j("MMTypingFeatureService", sb6.toString(), null);
            uo uoVar = new uo();
            uoVar.f411808d = j16;
            uoVar.f411809e = i17;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 17849;
            lVar.f66576c = "/cgi-bin/micromsg-bin/bypinfosynctypingcontactticket";
            lVar.f66574a = uoVar;
            lVar.f66575b = new vo();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            this.f417665d = 1;
            obj = ch0.h.b(iVar, this);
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
            StringBuilder sb7 = new StringBuilder("[doCgi] callback Success synckey_value = ");
            sb7.append(((vo) fVar.f66523d).f412687e);
            sb7.append(" , synclistSiez = ");
            LinkedList linkedList = ((vo) fVar.f66523d).f412688f;
            sb7.append(linkedList != null ? new Integer(linkedList.size()) : null);
            sb7.append(", continue = ");
            sb7.append(((vo) fVar.f66523d).f412686d);
            m2.j("MMTypingFeatureService", sb7.toString(), null);
            LinkedList<to> linkedList2 = ((vo) fVar.f66523d).f412688f;
            f1 f1Var = this.f417668g;
            if (linkedList2 != null) {
                for (to toVar : linkedList2) {
                    try {
                        ((r4) ((oh5.n) f1Var.f417685d).getValue()).D(toVar.f410894d, toVar.f410895e.g());
                        kotlin.jvm.internal.o.f(Arrays.toString(toVar.f410895e.g()), "toString(...)");
                    } catch (Throwable th6) {
                        m2.n("MMTypingFeatureService", th6, "mmkv  encode err", new Object[0]);
                    }
                }
            }
            rg0.j1.u().d().x(y2.USERINFO_BYP_INFO_KEY_LONG_SYNC, new Long(((vo) fVar.f66523d).f412687e));
            vo voVar = (vo) fVar.f66523d;
            if (voVar.f412686d != 0) {
                f1.aa(f1Var, voVar.f412687e, 4);
            }
        }
        return oh5.f0.f319900a;
    }
}
