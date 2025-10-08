package kf1;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.z3;
import com.tencent.pigeon.ting.CommentInputRequest;
import com.tencent.pigeon.ting.TingCommentApi;
import com.tencent.pigeon.ting.TingMusicCommentCallBack;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;

/* loaded from: classes11.dex */
public final class i implements TingCommentApi, FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener {

    /* renamed from: d, reason: collision with root package name */
    public TingMusicCommentCallBack f289037d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f289038e = oh5.h.a(a.f289002d);

    public final ff1.f a() {
        return (ff1.f) ((oh5.n) this.f289038e).getValue();
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        return false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        binding.addActivityResultListener(this);
        ff1.f fVarA = a();
        Activity activity = binding.getActivity();
        fVarA.getClass();
        m2.j("MicroMsg.BizCommentController", "attachActivity " + activity, null);
        fVarA.f228650a = activity;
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
        this.f289037d = new TingMusicCommentCallBack(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        ff1.f fVarA = a();
        fVarA.getClass();
        m2.j("MicroMsg.BizCommentController", "release", null);
        fVarA.f228650a = null;
        fVarA.f228660k = null;
        fVarA.e();
        z3 z3Var = fVarA.f228651b;
        if (z3Var != null) {
            z3Var.d();
        }
        fVarA.f228651b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        ff1.f fVarA = a();
        fVarA.getClass();
        m2.j("MicroMsg.BizCommentController", "release", null);
        fVarA.f228650a = null;
        fVarA.f228660k = null;
        fVarA.e();
        z3 z3Var = fVarA.f228651b;
        if (z3Var != null) {
            z3Var.d();
        }
        fVarA.f228651b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f289037d = null;
        TingCommentApi.Companion companion = TingCommentApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingCommentApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        binding.addActivityResultListener(this);
        ff1.f fVarA = a();
        Activity activity = binding.getActivity();
        fVarA.getClass();
        m2.j("MicroMsg.BizCommentController", "attachActivity " + activity, null);
        fVarA.f228650a = activity;
    }

    @Override // com.tencent.pigeon.ting.TingCommentApi
    public void showCommentInputView(CommentInputRequest request, di5.l callback) {
        FinderCommentInfo finderCommentInfo;
        byte[] commentInfo;
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (a().f228660k == null) {
            a().f228660k = new h(this);
        }
        ff1.f fVarA = a();
        fVarA.getClass();
        m2.j("MicroMsg.BizCommentController", "showCommentInputView keyboardShowing: " + fVarA.f228652c + ", show: " + request.getShow(), null);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        try {
            commentInfo = request.getCommentInfo();
        } catch (Exception e16) {
            m2.n("MicroMsg.BizCommentController", e16, "getReplyCommentInfo exception", new Object[0]);
        }
        if (commentInfo != null) {
            finderCommentInfo = new FinderCommentInfo();
            finderCommentInfo.parseFrom(commentInfo);
        } else {
            finderCommentInfo = null;
        }
        Boolean showInputBar = request.getShowInputBar();
        boolean zBooleanValue = showInputBar != null ? showInputBar.booleanValue() : false;
        boolean z16 = !fVarA.f228658i && zBooleanValue;
        fVarA.f228658i = zBooleanValue;
        Boolean disableShowKeyboard = request.getDisableShowKeyboard();
        fVarA.f228659j = disableShowKeyboard != null ? disableShowKeyboard.booleanValue() : false;
        if (fVarA.f() && kotlin.jvm.internal.o.b(request.getShow(), Boolean.TRUE)) {
            FinderCommentInfo finderCommentInfo2 = fVarA.f228657h;
            if ((finderCommentInfo2 == null || finderCommentInfo == null || finderCommentInfo2.getCommentId() == 0 || finderCommentInfo2.getCommentId() != finderCommentInfo.getCommentId()) ? false : true) {
                return;
            } else {
                c0Var.f292771d = false;
            }
        } else if (!fVarA.f() && kotlin.jvm.internal.o.b(request.getShow(), Boolean.FALSE) && !zBooleanValue) {
            fVarA.e();
            return;
        }
        fVarA.f228657h = finderCommentInfo;
        ((rd5.t0) rd5.t0.f344539d).B(new ff1.d(request, c0Var, fVarA, z16, finderCommentInfo, callback));
    }
}
