package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLitePackageListUI;
import com.tencent.mm.plugin.backup.roambackup.w1;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes7.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f229253d;

    /* renamed from: e */
    public final /* synthetic */ RoamLitePackageListUI f229254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(RoamLitePackageListUI roamLitePackageListUI, Continuation continuation) {
        super(2, continuation);
        this.f229254e = roamLitePackageListUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f229254e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229253d;
        RoamLitePackageListUI roamLitePackageListUI = this.f229254e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
                this.f229253d = 1;
                obj = q0Var.f(true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((g3) roamLitePackageListUI.f87284e).i(new q((ArrayList) obj));
        } catch (w1 e16) {
            i2 i2Var = roamLitePackageListUI.f87284e;
            String message = e16.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            ((g3) i2Var).i(new o(message));
        }
        return oh5.f0.f319900a;
    }
}
