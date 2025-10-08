package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f229275d;

    /* renamed from: e */
    public final /* synthetic */ RoamLiteTaskDetailUI f229276e;

    /* renamed from: f */
    public final /* synthetic */ jh1.j0 f229277f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f229278g;

    /* renamed from: h */
    public final /* synthetic */ jh1.i0 f229279h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(RoamLiteTaskDetailUI roamLiteTaskDetailUI, jh1.j0 j0Var, com.tencent.wechat.aff.affroam.q0 q0Var, jh1.i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f229276e = roamLiteTaskDetailUI;
        this.f229277f = j0Var;
        this.f229278g = q0Var;
        this.f229279h = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f229276e, this.f229277f, this.f229278g, this.f229279h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229275d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f229275d = 1;
            if (RoamLiteTaskDetailUI.L6(this.f229276e, this.f229277f, this.f229278g, this.f229279h, this) == aVar) {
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
