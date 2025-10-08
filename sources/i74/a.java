package i74;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import wk5.n0;

/* loaded from: classes9.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingAudioPushConfigLogic f268075d;

    public a(TingAudioPushConfigLogic tingAudioPushConfigLogic) {
        this.f268075d = tingAudioPushConfigLogic;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean zY = n0.y(activity.getClass().getName(), ".ui.transmit.SelectConversationUI", false);
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268075d;
        tingAudioPushConfigLogic.C = zY;
        tingAudioPushConfigLogic.D = activity instanceof TingFlutterActivity;
        tingAudioPushConfigLogic.B = ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).ga(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String name = activity.getClass().getName();
        boolean z16 = n0.y(name, ".ui.transmit.SelectConversationUI", false) || n0.y(name, "WXEntryActivity", false) || n0.y(name, "UIEntryStub", false);
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268075d;
        tingAudioPushConfigLogic.C = z16;
        tingAudioPushConfigLogic.D = activity instanceof TingFlutterActivity;
        tingAudioPushConfigLogic.B = ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).ga(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}
