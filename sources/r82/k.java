package r82;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import zd2.d4;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f343239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f343239e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f343239e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343238d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q qVar = this.f343239e;
            Context contextB3 = qVar.B3();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(contextB3);
            b4Var.f198353c = qVar.B3().getString(((d4) qVar.business(d4.class)).o4() ? R.string.dsk : R.string.dst);
            b4Var.c();
            this.f343238d = 1;
            if (kotlinx.coroutines.j1.b(30000L, this) == aVar) {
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
