package u75;

import android.content.res.Resources;
import com.tencent.mm.R;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityPluginBinding f370951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o6 f370952e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(ActivityPluginBinding activityPluginBinding, o6 o6Var, Continuation continuation) {
        super(2, continuation);
        this.f370951d = activityPluginBinding;
        this.f370952e = o6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f5(this.f370951d, this.f370952e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f5 f5Var = (f5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
        tw4.e1.B(this.f370951d.getActivity(), resources.getString(R.string.hhn), resources.getString(R.string.gv_), resources.getString(R.string.kct), resources.getString(R.string.f46425vi), false, new d5(this.f370952e), e5.f370937d);
        return oh5.f0.f319900a;
    }
}
