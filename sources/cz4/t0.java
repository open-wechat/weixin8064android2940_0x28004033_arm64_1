package cz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.conv.FinderConvSearchFeedFragment;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f207237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f207238e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f207237d = v0Var;
        this.f207238e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f207237d, this.f207238e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v0 v0Var = this.f207237d;
        AppCompatActivity activity = v0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        q00.e eVar = v0Var.f207252r;
        if (eVar != null) {
            ((FinderConvSearchFeedFragment) eVar).d0(str, this.f207238e);
        }
        return oh5.f0.f319900a;
    }
}
