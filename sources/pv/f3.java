package pv;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareApi;
import com.tencent.pigeon.biz.BizShareInfo;
import com.tencent.pigeon.biz.BizShareInfoType;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes7.dex */
public final class f3 implements BizShareApi, FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f330872d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f330873e = oh5.h.a(new d3(this));

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f330872d = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizShareApi.Companion companion = BizShareApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizShareApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f330872d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f330872d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizShareApi.Companion companion = BizShareApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizShareApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f330872d = binding.getActivity();
    }

    @Override // com.tencent.pigeon.biz.BizShareApi
    public void showShareMenu(BizShareInfo info, di5.l callback) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(callback, "callback");
        cv.e2 e2Var = cv.e2.f206205a;
        String str = (String) ((oh5.n) this.f330873e).getValue();
        kotlin.jvm.internal.o.f(str, "<get-imgCacheDirectory>(...)");
        cv.e2.f206207c = str;
        Activity activity = this.f330872d;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        e3 e3Var = new e3(callback);
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
        boolean z16 = false;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) mMActivity, 0, false);
        i1Var.f198464n = new cv.v1(mVar, mMActivity, i1Var);
        i1Var.f198479v = new cv.w1(mVar, i1Var);
        i1Var.f198477u = new cv.y1(mVar, e3Var, info, mMActivity);
        i1Var.f198461i = new cv.z1(info);
        Long shareType = info.getShareType();
        if (shareType != null && ((int) shareType.longValue()) == BizShareInfoType.TYPE_IMAGE.ordinal()) {
            z16 = true;
        }
        if (z16) {
            i1Var.f198463m = cv.a2.f206168d;
        }
        i1Var.f198469q = new cv.b2(e3Var, info, mMActivity);
        i1Var.f198475t = new cv.c2(e3Var, mMActivity, info);
        i1Var.u();
    }
}
