package xq0;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426453d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j6(this.f426453d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426453d;
        kotlin.jvm.internal.o.g(shootComposingPluginLayout, "<this>");
        mr0.c cVar = mr0.c.f306290a;
        Context context = shootComposingPluginLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Activity activityA = cVar.a(context);
        if (activityA == null) {
            return null;
        }
        if (!activityA.isFinishing() && !activityA.isDestroyed()) {
            if (!shootComposingPluginLayout.getLoadingDialog().isShowing()) {
                shootComposingPluginLayout.getLoadingDialog().show();
            }
            shootComposingPluginLayout.getLoadingDialog().b(null);
        }
        return oh5.f0.f319900a;
    }
}
