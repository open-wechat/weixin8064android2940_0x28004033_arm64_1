package kf1;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout;
import com.tencent.mm.ui.nk;
import com.tencent.pigeon.ting.FinderProfileFollowScene;
import com.tencent.pigeon.ting.FinderProfileTabType;
import com.tencent.pigeon.ting.TingInsertedContentApi;
import com.tencent.pigeon.ting.TingInsertedContentCallBack;
import dz0.w6;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import pp2.f5;

/* loaded from: classes14.dex */
public final class n implements FlutterPlugin, TingInsertedContentApi, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f289054d;

    /* renamed from: e, reason: collision with root package name */
    public TingInsertedContentCallBack f289055e;

    public final int a(double d16) {
        Activity activity = this.f289054d;
        Object systemService = activity != null ? activity.getSystemService("window") : null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Point point = new Point();
        if (defaultDisplay != null) {
            defaultDisplay.getRealSize(point);
        }
        int i16 = point.y;
        return this.f289054d != null ? (int) ((i16 * d16) - nk.c(r1)) : (int) (i16 * d16);
    }

    @Override // com.tencent.pigeon.ting.TingInsertedContentApi
    public void closeProfileDialog() throws Resources.NotFoundException {
        Activity activity = this.f289054d;
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) activity).a(qf1.c0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            qf1.v vVar = ((qf1.c0) c1VarA).f336449f;
            if (vVar != null) {
                int i16 = BizAudioPlayerDraggableLayout.f86974u;
                vVar.j(vVar.edgeAttached, true);
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        Activity activity = p06.getActivity();
        this.f289054d = activity;
        kotlin.jvm.internal.o.d(activity);
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) activity).a(qf1.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((qf1.c0) c1VarA).f336455o.add(new m(this));
        jf1.a aVar = cf1.a0.f23297i;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        TingInsertedContentApi.Companion companion = TingInsertedContentApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingInsertedContentApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f289055e = new TingInsertedContentCallBack(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f289054d = null;
        jf1.a aVar = cf1.a0.f23297i;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        TingInsertedContentApi.Companion companion = TingInsertedContentApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingInsertedContentApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f289055e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // com.tencent.pigeon.ting.TingInsertedContentApi
    public void showBizProfileDialog(String userName, double d16, byte[] listenItemData, long j16, String str, di5.l callback) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(listenItemData, "listenItemData");
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f289054d;
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", userName);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("Contact_Scene", (int) j16);
            if (str == null) {
                str = "";
            }
            intent.putExtra("Contact_Scene_Note", str);
            intent.putExtra("biz_dialog_show_header_bar", false);
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) activity).a(qf1.c0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((qf1.c0) c1VarA).B3(intent, a(d16), qf1.w.f336493e);
        }
    }

    @Override // com.tencent.pigeon.ting.TingInsertedContentApi
    public void showFinderProfileDialog(String userName, double d16, byte[] listenItemData, long j16, long j17, String str, long j18, di5.l callback) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(listenItemData, "listenItemData");
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f289054d;
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra("finder_username", userName);
            int i16 = (int) j17;
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(37, 42, i16, intent);
            intent.putExtra("key_enter_profile_type", 42);
            if (j16 == FinderProfileTabType.TYPE_CATEGORY.ordinal()) {
                intent.putExtra("key_enter_profile_tab", 7);
            } else if (j16 == FinderProfileTabType.TYPE_MUSIC.ordinal()) {
                intent.putExtra("key_enter_profile_tab", 6);
            } else if (j16 == FinderProfileTabType.TYPE_AUDIO.ordinal()) {
                intent.putExtra("key_enter_profile_tab", 8);
            }
            int i17 = 0;
            if (!(str == null || wk5.n0.K(str))) {
                intent.putExtra("key_extra_info", str);
            }
            intent.putExtra("key_from_comment_scene", i16);
            if (j18 == FinderProfileFollowScene.TYPE_PLAYER_AUDIO.ordinal()) {
                i17 = 15;
            } else if (j18 == FinderProfileFollowScene.TYPE_PLAYER_MUSIC.ordinal()) {
                i17 = 14;
            }
            intent.putExtra("key_from_follow_scene", i17);
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) activity).a(qf1.c0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((qf1.c0) c1VarA).B3(intent, a(d16), qf1.w.f336492d);
        }
    }
}
