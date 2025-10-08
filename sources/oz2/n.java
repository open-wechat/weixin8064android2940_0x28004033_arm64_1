package oz2;

import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f323373d;

    /* renamed from: e */
    public final /* synthetic */ AbsLabelUserDialog f323374e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AbsLabelUserDialog absLabelUserDialog, Continuation continuation) {
        super(2, continuation);
        this.f323374e = absLabelUserDialog;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f323374e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f323373d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f323373d = 1;
            if (this.f323374e.E(this) == aVar) {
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
