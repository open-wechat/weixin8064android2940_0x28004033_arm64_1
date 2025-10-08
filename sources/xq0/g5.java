package xq0;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426382d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g5(this.f426382d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g5 g5Var = (g5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426382d;
        shootComposingPluginLayout.getLoadingDialog().dismiss();
        if (shootComposingPluginLayout.getContext() instanceof MMRecordUI) {
            Context context = shootComposingPluginLayout.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
            ((MMRecordUI) context).Q6();
        } else {
            Context context2 = shootComposingPluginLayout.getContext();
            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
            if (activity != null) {
                activity.finish();
            }
        }
        return oh5.f0.f319900a;
    }
}
