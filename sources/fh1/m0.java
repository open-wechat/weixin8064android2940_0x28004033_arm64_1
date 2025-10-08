package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f229270d;

    /* renamed from: e */
    public final /* synthetic */ RoamLiteTaskDetailUI f229271e;

    /* renamed from: f */
    public final /* synthetic */ jh1.f0 f229272f;

    /* renamed from: g */
    public final /* synthetic */ float f229273g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(RoamLiteTaskDetailUI roamLiteTaskDetailUI, jh1.f0 f0Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f229271e = roamLiteTaskDetailUI;
        this.f229272f = f0Var;
        this.f229273g = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f229271e, this.f229272f, this.f229273g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229270d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f229270d = 1;
            WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
            if (this.f229271e.R6(this.f229272f, this.f229273g, this) == aVar) {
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
