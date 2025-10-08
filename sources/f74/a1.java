package f74;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.pigeon.ting.CommentInputRequest;
import com.tencent.pigeon.ting.TingCommentApi;
import com.tencent.pigeon.ting.TingMusicCommentCallBack;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;

/* loaded from: classes11.dex */
public final class a1 implements TingCommentApi, FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener {

    /* renamed from: d, reason: collision with root package name */
    public TingMusicCommentCallBack f226586d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f226587e = oh5.h.a(z0.f227125d);

    public final l74.f a() {
        return (l74.f) ((oh5.n) this.f226587e).getValue();
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        return false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        binding.addActivityResultListener(this);
        l74.f fVarA = a();
        Activity activity = binding.getActivity();
        fVarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommentController", "attachActivity " + activity, null);
        fVarA.f296464a = activity;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingCommentApi.Companion companion = TingCommentApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingCommentApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f226586d = new TingMusicCommentCallBack(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        l74.f fVarA = a();
        fVarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommentController", "release", null);
        fVarA.f296464a = null;
        fVarA.f296474k = null;
        fVarA.e();
        com.tencent.mm.ui.tools.z3 z3Var = fVarA.f296465b;
        if (z3Var != null) {
            z3Var.d();
        }
        fVarA.f296465b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        l74.f fVarA = a();
        fVarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommentController", "release", null);
        fVarA.f296464a = null;
        fVarA.f296474k = null;
        fVarA.e();
        com.tencent.mm.ui.tools.z3 z3Var = fVarA.f296465b;
        if (z3Var != null) {
            z3Var.d();
        }
        fVarA.f296465b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f226586d = null;
        TingCommentApi.Companion companion = TingCommentApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingCommentApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        binding.addActivityResultListener(this);
        l74.f fVarA = a();
        Activity activity = binding.getActivity();
        fVarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommentController", "attachActivity " + activity, null);
        fVarA.f296464a = activity;
    }

    @Override // com.tencent.pigeon.ting.TingCommentApi
    public void showCommentInputView(CommentInputRequest request, di5.l callback) {
        FinderCommentInfo finderCommentInfo;
        byte[] commentInfo;
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (a().f296474k == null) {
            a().f296474k = new y0(this);
        }
        l74.f fVarA = a();
        fVarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommentController", "showCommentInputView keyboardShowing: " + fVarA.f296466c + ", show: " + request.getShow(), null);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        try {
            commentInfo = request.getCommentInfo();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingCommentController", e16, "getReplyCommentInfo exception", new Object[0]);
        }
        if (commentInfo != null) {
            finderCommentInfo = new FinderCommentInfo();
            finderCommentInfo.parseFrom(commentInfo);
        } else {
            finderCommentInfo = null;
        }
        Boolean showInputBar = request.getShowInputBar();
        boolean zBooleanValue = showInputBar != null ? showInputBar.booleanValue() : false;
        boolean z16 = !fVarA.f296472i && zBooleanValue;
        fVarA.f296472i = zBooleanValue;
        Boolean disableShowKeyboard = request.getDisableShowKeyboard();
        fVarA.f296473j = disableShowKeyboard != null ? disableShowKeyboard.booleanValue() : false;
        if (fVarA.f() && kotlin.jvm.internal.o.b(request.getShow(), Boolean.TRUE)) {
            FinderCommentInfo finderCommentInfo2 = fVarA.f296471h;
            if ((finderCommentInfo2 == null || finderCommentInfo == null || finderCommentInfo2.getCommentId() == 0 || finderCommentInfo2.getCommentId() != finderCommentInfo.getCommentId()) ? false : true) {
                return;
            } else {
                c0Var.f292771d = false;
            }
        } else if (!fVarA.f() && kotlin.jvm.internal.o.b(request.getShow(), Boolean.FALSE) && !zBooleanValue) {
            fVarA.e();
            return;
        }
        fVarA.f296471h = finderCommentInfo;
        ((rd5.t0) rd5.t0.f344539d).B(new l74.d(request, c0Var, fVarA, z16, finderCommentInfo, callback));
    }
}
