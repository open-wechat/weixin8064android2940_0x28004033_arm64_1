package ia0;

import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f268688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(long j16, Continuation continuation) {
        super(2, continuation);
        this.f268688d = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f268688d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x0 x0Var = (x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Toast.makeText(a3.f181960a, "insert complete cost=" + this.f268688d + "ms", 0).show();
        return oh5.f0.f319900a;
    }
}
