package o44;

import android.app.Activity;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f316500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Activity activity, Continuation continuation) {
        super(2, continuation);
        this.f316500d = activity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f316500d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Activity activity = this.f316500d;
        u7.h(activity, activity.getString(R.string.k68));
        return f0.f319900a;
    }
}
