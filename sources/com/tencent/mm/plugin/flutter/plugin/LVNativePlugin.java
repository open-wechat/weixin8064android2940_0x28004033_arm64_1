package com.tencent.mm.plugin.flutter.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import bv4.n0;
import com.google.protobuf.y6;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlutterContainer;
import com.tencent.mm.plugin.finder.viewmodel.component.na0;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.pigeon.mega_video.MegaMainFeedListContext;
import com.tencent.pigeon.mega_video.MegaVideoCommCallback;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import com.tencent.pigeon.mega_video.MegaVideoNativeApi;
import d05.z;
import gf5.l30;
import gf5.sl;
import gf5.u30;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import mr2.u;
import rd5.t0;
import sq2.k;
import xq2.r;
import xq2.s;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/flutter/plugin/LVNativePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "Lcom/tencent/pigeon/mega_video/MegaVideoNativeApi;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LVNativePlugin implements FlutterPlugin, ActivityAware, v, MegaVideoNativeApi, PluginRegistry.ActivityResultListener {

    /* renamed from: d, reason: collision with root package name */
    public Context f129099d;

    /* renamed from: e, reason: collision with root package name */
    public Activity f129100e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f129101f;

    /* renamed from: g, reason: collision with root package name */
    public MegaVideoCommCallback f129102g;

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void didGetGestureEvent(boolean z16) {
        MegaVideoFlutterContainer megaVideoFlutterContainer;
        MegaVideoFlutterContainer megaVideoFlutterContainer2;
        if (z16) {
            WeakReference weakReference = this.f129101f;
            if (weakReference == null || (megaVideoFlutterContainer2 = (MegaVideoFlutterContainer) weakReference.get()) == null) {
                return;
            }
            megaVideoFlutterContainer2.f113973d = true;
            return;
        }
        WeakReference weakReference2 = this.f129101f;
        if (weakReference2 == null || (megaVideoFlutterContainer = (MegaVideoFlutterContainer) weakReference2.get()) == null) {
            return;
        }
        megaVideoFlutterContainer.f113973d = false;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public MegaMainFeedListContext getInitMainFeedListContext() {
        return null;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public Boolean isStarred(String str, long j16) {
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = str;
        multiTaskInfo.field_type = 25;
        return Boolean.valueOf(((p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0266  */
    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void markStar(com.tencent.pigeon.mega_video.MegaVideoFeedInfo r21, byte[] r22, long r23, com.tencent.pigeon.mega_video.LVSnapshotInfo r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.flutter.plugin.LVNativePlugin.markStar(com.tencent.pigeon.mega_video.MegaVideoFeedInfo, byte[], long, com.tencent.pigeon.mega_video.LVSnapshotInfo):void");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void minimize(long j16) {
        m2.j("MicroMsg.LVNativePlugin", "minimize playerId " + j16, null);
        Activity activity = this.f129100e;
        MegaVideoFlutterActivity megaVideoFlutterActivity = activity instanceof MegaVideoFlutterActivity ? (MegaVideoFlutterActivity) activity : null;
        if (megaVideoFlutterActivity != null) {
            c1 c1VarA = z.f207384a.a(megaVideoFlutterActivity).a(u.class);
            o.f(c1VarA, "get(...)");
            u.F3((u) c1VarA, false, false, false, Long.valueOf(j16), 7, null);
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        return false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.LVNativePlugin", "onAttachedToActivity", null);
        this.f129100e = binding.getActivity();
        binding.addActivityResultListener(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        this.f129102g = new MegaVideoCommCallback(binaryMessenger, null, 2, null);
        this.f129099d = binding.getApplicationContext();
        MegaVideoNativeApi.Companion companion = MegaVideoNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        MegaVideoNativeApi.Companion.setUp$default(companion, binaryMessenger2, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        m2.j("MicroMsg.LVNativePlugin", "onDetachedFromActivity", null);
        this.f129100e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f129100e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        MegaVideoNativeApi.Companion companion = MegaVideoNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        MegaVideoNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f129102g = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f129100e = binding.getActivity();
        binding.addActivityResultListener(this);
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void openFeedPlayerDetail(String checkroomTicket, byte[] openParamsBytes) {
        u30 from;
        l30 l30VarB;
        sl slVarB;
        o.g(checkroomTicket, "checkroomTicket");
        o.g(openParamsBytes, "openParamsBytes");
        try {
            from = new u30().parseFrom(openParamsBytes);
        } catch (y6 unused) {
            from = null;
        }
        u30 u30Var = from;
        if (k.f357968a.a(ah0.v.t((u30Var == null || (l30VarB = u30Var.b()) == null || (slVarB = l30VarB.b()) == null) ? 0L : slVarB.f244312d))) {
            c0 c0Var = new c0();
            c0Var.f292771d = u30Var != null ? u30Var.f244857g : false;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            h0 h0Var = new h0();
            h0Var.f292782d = new Bundle();
            l.d(y0.b(), null, null, new r(u30Var != null ? u30Var.f244870w : false, h0Var, this, linkedHashMap, checkroomTicket, c0Var, u30Var, null), 3, null);
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void openKitchen(long j16, MegaVideoFeedInfo megaVideoFeedInfo, Map params) {
        o.g(params, "params");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void openWatchLaterList(String ticket) {
        o.g(ticket, "ticket");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("checkroom_ticket", ticket);
        m2.j("MicroMsg.LVNativePlugin", "openWatchLaterList ticket ".concat(ticket), null);
        Activity activity = this.f129100e;
        if (activity != null) {
            qq2.h0 h0Var = (qq2.h0) ((n00.o) n0.c(n00.o.class));
            h0Var.getClass();
            m2.j("MicroMsg.MegaVideoUniversalService", "jumpWatchLaterUI ", null);
            l.d(h0Var.f339054m, null, null, new qq2.c0(h0Var, linkedHashMap, activity, null), 3, null);
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void removeStar(String str, long j16) {
        bv4.m mVarC = n0.c(l0.class);
        o.f(mVarC, "getService(...)");
        l0.T6((l0) mVarC, str, 25, false, 4, null);
        Activity activity = this.f129100e;
        if (activity != null) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(activity);
            b4Var.d(R.string.nfq);
            b4Var.c();
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void setOnceOrientation(long j16) {
        Activity activity;
        int i16 = (int) j16;
        if (i16 != 0) {
            if (i16 == 1 && (activity = this.f129100e) != null) {
                activity.setRequestedOrientation(0);
                return;
            }
            return;
        }
        Activity activity2 = this.f129100e;
        if (activity2 == null) {
            return;
        }
        activity2.setRequestedOrientation(1);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void showLastExitFeedHint(MegaVideoFeedInfo feed) {
        o.g(feed, "feed");
        ((t0) t0.f344539d).a(new s(feed));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void showSharePanel(MegaVideoFeedInfo feed, long j16) {
        o.g(feed, "feed");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void updatePlaySessionId(String playSessionId, long j16) {
        o.g(playSessionId, "playSessionId");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoNativeApi
    public void updateStarInfo(String startId) {
        o.g(startId, "startId");
        Activity activity = this.f129100e;
        if (activity == null) {
            return;
        }
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((na0) zVar.a((AppCompatActivity) activity).a(na0.class)).getClass();
    }
}
