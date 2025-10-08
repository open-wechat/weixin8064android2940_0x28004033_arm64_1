package r44;

import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, Continuation continuation) {
        super(2, continuation);
        this.f342001d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f342001d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Toast.makeText(a3.f181960a, this.f342001d, 1).show();
        return oh5.f0.f319900a;
    }
}
