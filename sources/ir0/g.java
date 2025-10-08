package ir0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BaseScopePluginLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import xq0.k7;
import xq0.z3;

/* loaded from: classes6.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f272112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f272113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f272112d = iVar;
        this.f272113e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f272112d, this.f272113e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z3 z3Var = this.f272112d.f272119e;
        if (z3Var == null) {
            return null;
        }
        List newData = this.f272113e;
        kotlin.jvm.internal.o.g(newData, "newData");
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) z3Var.f426865a.get();
        if (shootComposingPluginLayout != null) {
            o0 o0Var = p1.f293214a;
            BaseScopePluginLayout.y(shootComposingPluginLayout, kotlinx.coroutines.internal.b0.f293133a, null, new k7(shootComposingPluginLayout, newData, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
