package com.tencent.mm.feature.brandservice.flutter.model;

import android.app.Activity;
import android.opengl.EGL14;
import android.view.View;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz_base.BizFinderVidePlayersManager;
import com.tencent.pigeon.biz_base.BizFinderVideoPlayersCallbackApi;
import com.tencent.pigeon.biz_base.FinderVideoPlayInfo;
import di5.l;
import ie0.a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import pp2.k4;
import pv.n;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/feature/brandservice/flutter/model/FlutterBizFinderVideoPlayerPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "Lcom/tencent/pigeon/biz_base/BizFinderVidePlayersManager;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterBizFinderVideoPlayerPlugin implements FlutterPlugin, ActivityAware, v, BizFinderVidePlayersManager {

    /* renamed from: d, reason: collision with root package name */
    public Activity f62135d;

    /* renamed from: e, reason: collision with root package name */
    public TextureRegistry f62136e;

    /* renamed from: f, reason: collision with root package name */
    public BizFinderVideoPlayersCallbackApi f62137f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f62138g = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Map f62139h = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f62140i = new AtomicInteger(0);

    /* renamed from: m, reason: collision with root package name */
    public final Map f62141m = new ConcurrentHashMap();

    /* renamed from: n, reason: collision with root package name */
    public boolean f62142n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f62143o;

    public final void a(k4 k4Var) {
        k4Var.setVideoViewFocused(true);
        long currentStartPlayMs = k4Var.getCurrentStartPlayMs();
        if (currentStartPlayMs > 0) {
            k4Var.a((currentStartPlayMs * 1.0d) / 1000, false);
        }
        k4Var.setMute(true);
        k4.o(k4Var, null, 1, null);
        View videoView = k4Var.getVideoView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(videoView, arrayList.toArray(), "com/tencent/mm/feature/brandservice/flutter/model/FlutterBizFinderVideoPlayerPlugin", "playInner", "(Lcom/tencent/mm/plugin/findersdk/api/IBaseFinderVideoView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        videoView.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(videoView, "com/tencent/mm/feature/brandservice/flutter/model/FlutterBizFinderVideoPlayerPlugin", "playInner", "(Lcom/tencent/mm/plugin/findersdk/api/IBaseFinderVideoView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderVidePlayersManager
    public void createPlayer(FinderVideoPlayInfo finderVideoPlayInfo, boolean z16, long j16, l callback) {
        o.g(finderVideoPlayInfo, "finderVideoPlayInfo");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(y0.b(), null, null, new n(finderVideoPlayInfo, j16, this, new WeakReference(this), callback, z16, null), 3, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderVidePlayersManager
    public void destroy(long j16) {
        Map map = this.f62138g;
        k4 k4Var = (k4) ((LinkedHashMap) map).get(Long.valueOf(j16));
        if (k4Var != null) {
            k4Var.stop();
            k4Var.setVideoViewFocused(false);
            k4Var.c();
            k4Var.b();
        }
        map.remove(Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("release texture  ");
        Map map2 = this.f62139h;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = (TextureRegistry.SurfaceTextureEntry) ((LinkedHashMap) map2).get(Long.valueOf(j16));
        sb6.append(surfaceTextureEntry != null ? Long.valueOf(surfaceTextureEntry.id()) : null);
        sb6.append("  nativeHandle=");
        sb6.append(EGL14.eglGetCurrentContext().getNativeHandle());
        sb6.append(" Tid=");
        sb6.append(Thread.currentThread().getId());
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", sb6.toString(), null);
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry2 = (TextureRegistry.SurfaceTextureEntry) ((LinkedHashMap) map2).get(Long.valueOf(j16));
        if (surfaceTextureEntry2 != null) {
            surfaceTextureEntry2.release();
        }
        map2.remove(Long.valueOf(j16));
        ((ConcurrentHashMap) this.f62141m).remove(Long.valueOf(j16));
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderVidePlayersManager
    public long getCurrentPlayMs(long j16) {
        k4 k4Var = (k4) ((LinkedHashMap) this.f62138g).get(Long.valueOf(j16));
        if (k4Var != null) {
            return k4Var.getCurrentPlayMs();
        }
        return 0L;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        this.f62135d = activity;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "onAttachedToEngine", null);
        this.f62143o = true;
        BizFinderVidePlayersManager.Companion companion = BizFinderVidePlayersManager.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizFinderVidePlayersManager.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f62137f = new BizFinderVideoPlayersCallbackApi(binaryMessenger2, null, 2, null);
        this.f62136e = binding.getTextureRegistry();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        Activity activity = this.f62135d;
        sb6.append(activity != null ? Boolean.valueOf(activity.isFinishing()) : null);
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", sb6.toString(), null);
        Activity activity2 = this.f62135d;
        MMActivity mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f62135d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f62135d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "onDetachedFromEngine", null);
        BizFinderVidePlayersManager.Companion companion = BizFinderVidePlayersManager.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizFinderVidePlayersManager.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((LinkedHashMap) this.f62138g).keySet());
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            destroy(((Number) it.next()).longValue());
        }
        this.f62136e = binding.getTextureRegistry();
        this.f62137f = null;
        this.f62143o = false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f62135d = binding.getActivity();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "onStateChanged() event = " + event, null);
        if (event == m.ON_START) {
            this.f62142n = true;
        }
        if (event == m.ON_STOP) {
            this.f62142n = false;
            Map map = this.f62141m;
            if (!((ConcurrentHashMap) map).isEmpty()) {
                for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "pause when onStop: " + ((Number) entry.getKey()).longValue(), null);
                        pause(((Number) entry.getKey()).longValue());
                    }
                }
            }
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderVidePlayersManager
    public void pause(long j16) {
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "pause: " + j16, null);
        k4 k4Var = (k4) ((LinkedHashMap) this.f62138g).get(Long.valueOf(j16));
        if (k4Var != null) {
            k4Var.pause();
            k4Var.setVideoViewFocused(false);
            ((ConcurrentHashMap) this.f62141m).put(Long.valueOf(j16), Boolean.FALSE);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderVidePlayersManager
    public void play(long j16) {
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "play: " + j16, null);
        if (!this.f62142n) {
            m2.s("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "try play when background, playerId: " + j16, null);
            return;
        }
        Map map = this.f62141m;
        if (((ConcurrentHashMap) map).containsKey(Long.valueOf(j16))) {
            if (o.b(((ConcurrentHashMap) map).get(Long.valueOf(j16)), Boolean.TRUE)) {
                return;
            }
        }
        k4 k4Var = (k4) ((LinkedHashMap) this.f62138g).get(Long.valueOf(j16));
        if (k4Var != null) {
            a(k4Var);
            ((ConcurrentHashMap) map).put(Long.valueOf(j16), Boolean.TRUE);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderVidePlayersManager
    public void stop(long j16) {
        m2.j("MicroMsg.FlutterBizFinderVideoPlayerPlugin", "stop: " + j16, null);
        k4 k4Var = (k4) ((LinkedHashMap) this.f62138g).get(Long.valueOf(j16));
        if (k4Var != null) {
            k4Var.stop();
            k4Var.setVideoViewFocused(false);
            ((ConcurrentHashMap) this.f62141m).put(Long.valueOf(j16), Boolean.FALSE);
        }
    }
}
