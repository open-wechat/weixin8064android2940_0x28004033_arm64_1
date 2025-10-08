package r82;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.aq1;
import wq4.tq1;

/* loaded from: classes3.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343256e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343256e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f343256e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList linkedList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343255d;
        o2 o2Var = this.f343256e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k72.r0 r0Var = (k72.r0) o2Var.controller(k72.r0.class);
            if (r0Var != null) {
                this.f343255d = 1;
                obj = r0Var.S3(2, 0, false, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        aq1 aq1Var = (aq1) obj;
        if (aq1Var != null) {
            StringBuilder sb6 = new StringBuilder("updateLocalSingInfo success, version: ");
            sb6.append(aq1Var.f394996e);
            sb6.append(" listInfo: ");
            tq1 tq1Var = aq1Var.f394995d;
            sb6.append((tq1Var == null || (linkedList = tq1Var.f410945d) == null) ? null : new Integer(linkedList.size()));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
            if (aq1Var.f394995d != null && aq1Var.f394996e > 0) {
                ae2.g gVarE4 = o2Var.e4();
                LinkedList to_sing_list = aq1Var.f394995d.f410945d;
                kotlin.jvm.internal.o.f(to_sing_list, "to_sing_list");
                gVarE4.J3("updateLocalSingInfo", to_sing_list, aq1Var.f394996e);
            }
        }
        return oh5.f0.f319900a;
    }
}
