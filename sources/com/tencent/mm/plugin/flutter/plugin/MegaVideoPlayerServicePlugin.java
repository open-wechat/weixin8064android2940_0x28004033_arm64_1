package com.tencent.mm.plugin.flutter.plugin;

import android.app.Activity;
import android.opengl.EGL14;
import android.view.View;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.mega_video.MegaVideoPlayItem;
import com.tencent.pigeon.mega_video.MegaVideoPlayerCallbackApi;
import com.tencent.pigeon.mega_video.MegaVideoPlayerService;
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
import java.util.concurrent.atomic.AtomicInteger;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import pp2.k4;
import xq2.o0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/flutter/plugin/MegaVideoPlayerServicePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "Lcom/tencent/pigeon/mega_video/MegaVideoPlayerService;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MegaVideoPlayerServicePlugin implements FlutterPlugin, ActivityAware, v, MegaVideoPlayerService {

    /* renamed from: d, reason: collision with root package name */
    public Activity f129103d;

    /* renamed from: e, reason: collision with root package name */
    public TextureRegistry f129104e;

    /* renamed from: f, reason: collision with root package name */
    public MegaVideoPlayerCallbackApi f129105f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f129106g = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Map f129107h = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f129108i = new AtomicInteger(0);

    /* renamed from: m, reason: collision with root package name */
    public boolean f129109m;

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
        a.d(videoView, arrayList.toArray(), "com/tencent/mm/plugin/flutter/plugin/MegaVideoPlayerServicePlugin", "playInner", "(Lcom/tencent/mm/plugin/findersdk/api/IBaseFinderVideoView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        videoView.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(videoView, "com/tencent/mm/plugin/flutter/plugin/MegaVideoPlayerServicePlugin", "playInner", "(Lcom/tencent/mm/plugin/findersdk/api/IBaseFinderVideoView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoPlayerService
    public void createPlayerTexture(MegaVideoPlayItem playItem, boolean z16, long j16, l callback) {
        o.g(playItem, "playItem");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(y0.b(), null, null, new o0(playItem, j16, new WeakReference(this), callback, z16, null), 3, null);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoPlayerService
    public long getCurrentPlayMs(long j16) {
        k4 k4Var = (k4) ((LinkedHashMap) this.f129106g).get(Long.valueOf(j16));
        if (k4Var != null) {
            return k4Var.getCurrentPlayMs();
        }
        return 0L;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j("MicroMsg.MegaVideoPlayerServicePlugin", "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        this.f129103d = activity;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        this.f129109m = true;
        MegaVideoPlayerService.Companion companion = MegaVideoPlayerService.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        MegaVideoPlayerService.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f129105f = new MegaVideoPlayerCallbackApi(binaryMessenger2, null, 2, null);
        this.f129104e = binding.getTextureRegistry();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        Activity activity = this.f129103d;
        sb6.append(activity != null ? Boolean.valueOf(activity.isFinishing()) : null);
        m2.j("MicroMsg.MegaVideoPlayerServicePlugin", sb6.toString(), null);
        Activity activity2 = this.f129103d;
        MMActivity mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f129103d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f129103d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        MegaVideoPlayerService.Companion companion = MegaVideoPlayerService.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        MegaVideoPlayerService.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((LinkedHashMap) this.f129106g).keySet());
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            release(((Number) it.next()).longValue());
        }
        this.f129104e = binding.getTextureRegistry();
        this.f129105f = null;
        this.f129109m = false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f129103d = binding.getActivity();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoPlayerService
    public void pause(long j16) {
        k4 k4Var = (k4) ((LinkedHashMap) this.f129106g).get(Long.valueOf(j16));
        if (k4Var != null) {
            k4Var.pause();
            k4Var.setVideoViewFocused(false);
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoPlayerService
    public void play(long j16) {
        k4 k4Var = (k4) ((LinkedHashMap) this.f129106g).get(Long.valueOf(j16));
        if (k4Var != null) {
            a(k4Var);
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoPlayerService
    public void release(long j16) {
        Map map = this.f129106g;
        k4 k4Var = (k4) ((LinkedHashMap) map).get(Long.valueOf(j16));
        if (k4Var != null) {
            k4Var.stop();
            k4Var.setVideoViewFocused(false);
            k4Var.c();
            k4Var.b();
        }
        map.remove(Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("release texture  ");
        Map map2 = this.f129107h;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = (TextureRegistry.SurfaceTextureEntry) ((LinkedHashMap) map2).get(Long.valueOf(j16));
        sb6.append(surfaceTextureEntry != null ? Long.valueOf(surfaceTextureEntry.id()) : null);
        sb6.append("  nativeHandle=");
        sb6.append(EGL14.eglGetCurrentContext().getNativeHandle());
        sb6.append(" Tid=");
        sb6.append(Thread.currentThread().getId());
        m2.j("MicroMsg.MegaVideoPlayerServicePlugin", sb6.toString(), null);
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry2 = (TextureRegistry.SurfaceTextureEntry) ((LinkedHashMap) map2).get(Long.valueOf(j16));
        if (surfaceTextureEntry2 != null) {
            surfaceTextureEntry2.release();
        }
        map2.remove(Long.valueOf(j16));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoPlayerService
    public void stop(long j16) {
        k4 k4Var = (k4) ((LinkedHashMap) this.f129106g).get(Long.valueOf(j16));
        if (k4Var != null) {
            k4Var.stop();
            k4Var.setVideoViewFocused(false);
        }
    }
}
