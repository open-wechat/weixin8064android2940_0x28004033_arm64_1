package f74;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.ting.TingWecoinApi;
import com.tencent.pigeon.ting.TingWecoinSubscribeRequest;
import gf5.f00;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public final class c3 implements TingWecoinApi, FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener {

    /* renamed from: d */
    public MMActivity f226635d;

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        return false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        binding.addActivityResultListener(this);
        Activity activity = binding.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f226635d = (MMActivity) activity;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingWecoinApi.Companion companion = TingWecoinApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingWecoinApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f226635d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingWecoinApi.Companion companion = TingWecoinApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingWecoinApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        binding.addActivityResultListener(this);
        Activity activity = binding.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f226635d = (MMActivity) activity;
    }

    @Override // com.tencent.pigeon.ting.TingWecoinApi
    public void showWecoinSubscribeView(TingWecoinSubscribeRequest request, di5.l callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (this.f226635d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterTingWecoinPlugin", "showWecoinSubscribeView activity null", null);
            return;
        }
        try {
            f00 from = new f00().parseFrom(request.getJoinInfo());
            TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest = new TingMemberShipSubscribeRequest();
            tingMemberShipSubscribeRequest.f50564e = from;
            String sessionId = request.getSessionId();
            if (sessionId == null) {
                sessionId = "";
            }
            tingMemberShipSubscribeRequest.f50566g = sessionId;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterTingWecoinPlugin", "showWecoinSubscribeView joinInfo.jumpType: " + from.f239785e, null);
            MMActivity mMActivity = this.f226635d;
            kotlin.jvm.internal.o.d(mMActivity);
            com.tencent.mm.plugin.ting.uic.j0 j0Var = (com.tencent.mm.plugin.ting.uic.j0) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.ting.uic.j0.class);
            MMActivity mMActivity2 = this.f226635d;
            kotlin.jvm.internal.o.d(mMActivity2);
            b3 b3Var = new b3(callback);
            j0Var.getClass();
            j0Var.D3();
            ((v74.z) ((oh5.n) j0Var.f164800d).getValue()).d(mMActivity2, tingMemberShipSubscribeRequest, from, new com.tencent.mm.plugin.ting.uic.g0(j0Var, tingMemberShipSubscribeRequest, b3Var));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FlutterTingWecoinPlugin", th6, "showWecoinSubscribeView exception", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(th6))));
        }
    }
}
