package ui3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373143d = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f373143d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l0 l0Var = (l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ImproveCameraKitPluginLayout improveCameraKitPluginLayout = this.f373143d;
        ki3.b recordPlugin = improveCameraKitPluginLayout.getRecordPlugin();
        if (recordPlugin != null) {
            recordPlugin.reset();
        }
        ki3.b recordPlugin2 = improveCameraKitPluginLayout.getRecordPlugin();
        if (recordPlugin2 != null) {
            recordPlugin2.d();
        }
        Context context = improveCameraKitPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        ((MMRecordUI) context).P6(true);
        return oh5.f0.f319900a;
    }
}
