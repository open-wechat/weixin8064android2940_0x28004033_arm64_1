package pv;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.pigeon.biz.BizMediaApi;
import com.tencent.pigeon.biz.BizStartCdnUploadReq;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes8.dex */
public final class u0 implements BizMediaApi, FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f331004d;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f331004d = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizMediaApi.Companion companion = BizMediaApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizMediaApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f331004d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f331004d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizMediaApi.Companion companion = BizMediaApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizMediaApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f331004d = binding.getActivity();
    }

    @Override // com.tencent.pigeon.biz.BizMediaApi
    public void selectPhoto(long j16, boolean z16, boolean z17, long j17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        dv.l lVar = dv.l.f216220a;
        Context context = this.f331004d;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        lVar.a(context, (int) j17, (int) j16, z17, new s0(this, callback), false);
    }

    @Override // com.tencent.pigeon.biz.BizMediaApi
    public void uploadCommentPic(BizStartCdnUploadReq req, di5.l callback) {
        LifecycleScope lifecycleScope;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(callback, "callback");
        t0 t0Var = new t0(callback);
        dm.l lVar = new dm.l();
        lVar.field_mediaId = req.getMediaId();
        Long appType = req.getAppType();
        lVar.field_appType = appType != null ? (int) appType.longValue() : 0;
        lVar.f214951h = 3;
        Long fileType = req.getFileType();
        lVar.field_fileType = fileType != null ? (int) fileType.longValue() : 0;
        lVar.field_fullpath = req.getFullPath();
        lVar.field_thumbpath = req.getThumbPath();
        lVar.N = req.getCustom_header();
        rg0.b bVar = rg0.j1.b().f345549g;
        if (bVar == null || (lifecycleScope = bVar.f345451e) == null) {
            return;
        }
        us4.i.d(lifecycleScope, null, new fk1.a(lVar, t0Var, req, null), 1, null);
    }
}
