package com.tencent.mm.feature.brandservice.flutter.model;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import androidx.lifecycle.v;
import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz_base.BizFinderLivePlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizFinderLivePlayersManager;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import com.tencent.pigeon.biz_base.BizTLTextureInfo;
import com.tencent.pigeon.biz_base.FinderLivePlayInfo;
import di5.l;
import gf5.md0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import pv.h;
import pv.m3;
import s00.x0;
import sb5.d;
import v00.q;
import xh0.t;
import xh0.w;
import xh0.y;
import y00.l0;
import yh0.c;
import yh0.i;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/feature/brandservice/flutter/model/FlutterBizFinderLivePlayerPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "Lcom/tencent/pigeon/biz_base/BizFinderLivePlayersManager;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterBizFinderLivePlayerPlugin implements FlutterPlugin, ActivityAware, v, BizFinderLivePlayersManager {

    /* renamed from: e, reason: collision with root package name */
    public BizFinderLivePlayersCallbackApi f62125e;

    /* renamed from: f, reason: collision with root package name */
    public MMActivity f62126f;

    /* renamed from: g, reason: collision with root package name */
    public TextureRegistry f62127g;

    /* renamed from: p, reason: collision with root package name */
    public boolean f62133p;

    /* renamed from: d, reason: collision with root package name */
    public final String f62124d = "MicroMsg.FlutterBizFinderLivePlayerPlugin";

    /* renamed from: h, reason: collision with root package name */
    public final Map f62128h = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final Map f62129i = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f62130m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public final Map f62131n = new ConcurrentHashMap();

    /* renamed from: o, reason: collision with root package name */
    public final Set f62132o = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    public final md0 f62134q = md0.MMFinder_GetComment_Scene_MPFlowList;

    public final void a(FinderLivePlayInfo finderLivePlayInfo, w wVar, long j16) {
        m mVarC = n0.c(x0.class);
        o.f(mVarC, "getService(...)");
        x0 x0Var = (x0) mVarC;
        String finder_export_id = finderLivePlayInfo.getFinder_export_id();
        if (finder_export_id == null) {
            finder_export_id = "";
        }
        x0.kf(x0Var, 0L, "", 65, 2, "", true, null, 0L, null, false, false, finder_export_id, null, 0, 10176, null).j().K(new pv.m(this, j16, wVar));
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderLivePlayersManager
    public void createPlayer(FinderLivePlayInfo finderLivePlayInfo, boolean z16, long j16, l result) {
        o.g(finderLivePlayInfo, "finderLivePlayInfo");
        o.g(result, "result");
        MMActivity mMActivity = this.f62126f;
        String str = this.f62124d;
        if (mMActivity == null) {
            m2.e(str, "create player but activity is null", null);
            Result.Companion companion = Result.INSTANCE;
            result.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new NullPointerException("activity is null")))));
            return;
        }
        if (this.f62127g == null) {
            m2.e(str, "create player but textureRegistry is null", null);
            Result.Companion companion2 = Result.INSTANCE;
            result.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new NullPointerException("textureRegistry is null")))));
            return;
        }
        l0 l0Var = (l0) n0.c(l0.class);
        MMActivity mMActivity2 = this.f62126f;
        o.d(mMActivity2);
        w wVarAa = ((q) l0Var).aa(mMActivity2);
        TextureRegistry textureRegistry = this.f62127g;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = textureRegistry != null ? textureRegistry.createSurfaceTexture() : null;
        o.d(surfaceTextureEntryCreateSurfaceTexture);
        t tVar = (t) wVarAa;
        tVar.D(true);
        tVar.G(y.f423706s, 17);
        d dVar = tVar.f423677f;
        if (dVar != null) {
            dVar.f354646h = new h(this);
        }
        tVar.K(0);
        SurfaceTexture surfaceTexture = surfaceTextureEntryCreateSurfaceTexture.surfaceTexture();
        Long containerWidth = finderLivePlayInfo.getContainerWidth();
        int iLongValue = containerWidth != null ? (int) containerWidth.longValue() : 0;
        Long containerHeight = finderLivePlayInfo.getContainerHeight();
        surfaceTexture.setDefaultBufferSize(iLongValue, containerHeight != null ? (int) containerHeight.longValue() : 0);
        Long containerWidth2 = finderLivePlayInfo.getContainerWidth();
        int iLongValue2 = containerWidth2 != null ? (int) containerWidth2.longValue() : 0;
        Long containerHeight2 = finderLivePlayInfo.getContainerHeight();
        int iLongValue3 = containerHeight2 != null ? (int) containerHeight2.longValue() : 0;
        yh0.o oVar = ((i) ((c) wVarAa).m()).f436889b;
        if (oVar != null) {
            oVar.w7(surfaceTexture, iLongValue2, iLongValue3);
        }
        BizTLPlayerInfo bizTLPlayerInfo = new BizTLPlayerInfo(new BizTLTextureInfo(Long.valueOf(surfaceTextureEntryCreateSurfaceTexture.id()), null, null, 6, null), Long.valueOf(this.f62130m.incrementAndGet()));
        StringBuilder sb6 = new StringBuilder("createPlayer: ");
        Long playerId = bizTLPlayerInfo.getPlayerId();
        o.d(playerId);
        sb6.append(playerId.longValue());
        m2.j(str, sb6.toString(), null);
        Map map = this.f62128h;
        Long playerId2 = bizTLPlayerInfo.getPlayerId();
        o.d(playerId2);
        map.put(playerId2, new m3(wVarAa, finderLivePlayInfo));
        Map map2 = this.f62129i;
        Long playerId3 = bizTLPlayerInfo.getPlayerId();
        o.d(playerId3);
        map2.put(playerId3, surfaceTextureEntryCreateSurfaceTexture);
        tVar.E(new pv.l(this, bizTLPlayerInfo, finderLivePlayInfo));
        result.invoke(Result.m310boximpl(Result.m311constructorimpl(bizTLPlayerInfo)));
        if (z16) {
            Long playerId4 = bizTLPlayerInfo.getPlayerId();
            o.d(playerId4);
            a(finderLivePlayInfo, wVarAa, playerId4.longValue());
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderLivePlayersManager
    public void destroy(long j16) {
        w wVar;
        Map map = this.f62128h;
        m3 m3Var = (m3) ((LinkedHashMap) map).get(Long.valueOf(j16));
        if (m3Var != null && (wVar = m3Var.f330931a) != null) {
            w.s(wVar, false, false, false, 6, null);
            ((t) wVar).x();
        }
        map.remove(Long.valueOf(j16));
        Map map2 = this.f62129i;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = (TextureRegistry.SurfaceTextureEntry) ((LinkedHashMap) map2).get(Long.valueOf(j16));
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        map2.remove(Long.valueOf(j16));
        ((HashSet) this.f62132o).remove(Long.valueOf(j16));
        ((ConcurrentHashMap) this.f62131n).remove(Long.valueOf(j16));
        m2.j(this.f62124d, "destroy player " + j16, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j(this.f62124d, "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        this.f62126f = mMActivity;
        MMActivity mMActivity2 = mMActivity instanceof MMActivity ? mMActivity : null;
        if (mMActivity2 == null || (lifecycle = mMActivity2.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j(this.f62124d, "onAttachedToEngine", null);
        BizFinderLivePlayersManager.Companion companion = BizFinderLivePlayersManager.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizFinderLivePlayersManager.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f62127g = binding.getTextureRegistry();
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f62125e = new BizFinderLivePlayersCallbackApi(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        MMActivity mMActivity = this.f62126f;
        sb6.append(mMActivity != null ? Boolean.valueOf(mMActivity.isFinishing()) : null);
        m2.j(this.f62124d, sb6.toString(), null);
        MMActivity mMActivity2 = this.f62126f;
        if (!(mMActivity2 instanceof MMActivity)) {
            mMActivity2 = null;
        }
        if (mMActivity2 != null && (lifecycle = mMActivity2.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f62126f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f62126f = null;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivityForConfigChanges playerKeepers.size = ");
        Map map = this.f62128h;
        sb6.append(map.size());
        m2.j(this.f62124d, sb6.toString(), null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((LinkedHashMap) map).keySet());
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            destroy(((Number) it.next()).longValue());
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        StringBuilder sb6 = new StringBuilder("onDetachedFromEngine playerKeepers.size = ");
        Map map = this.f62128h;
        sb6.append(map.size());
        m2.j(this.f62124d, sb6.toString(), null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((LinkedHashMap) map).keySet());
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            destroy(((Number) it.next()).longValue());
        }
        BizFinderLivePlayersManager.Companion companion = BizFinderLivePlayersManager.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizFinderLivePlayersManager.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f62125e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        Activity activity = binding.getActivity();
        this.f62126f = activity instanceof MMActivity ? (MMActivity) activity : null;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
        o.g(source, "source");
        o.g(event, "event");
        String str = this.f62124d;
        m2.j(str, "onStateChanged() event = " + event, null);
        if (event == androidx.lifecycle.m.ON_START) {
            this.f62133p = true;
        }
        if (event == androidx.lifecycle.m.ON_STOP) {
            this.f62133p = false;
            Map map = this.f62131n;
            if (!((ConcurrentHashMap) map).isEmpty()) {
                for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        m2.j(str, "stop when onStop: " + ((Number) entry.getKey()).longValue(), null);
                        stop(((Number) entry.getKey()).longValue());
                    }
                }
            }
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderLivePlayersManager
    public void play(long j16) {
        String str = this.f62124d;
        m2.j(str, "play: " + j16, null);
        if (!this.f62133p) {
            m2.s(str, "try play when background, playerId: " + j16, null);
            return;
        }
        m3 m3Var = (m3) ((LinkedHashMap) this.f62128h).get(Long.valueOf(j16));
        if (m3Var != null) {
            ((HashSet) this.f62132o).add(Long.valueOf(j16));
            a(m3Var.f330932b, m3Var.f330931a, j16);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderLivePlayersManager
    public void stop(long j16) {
        w wVar;
        m2.j(this.f62124d, "stop: " + j16, null);
        m3 m3Var = (m3) ((LinkedHashMap) this.f62128h).get(Long.valueOf(j16));
        if (m3Var == null || (wVar = m3Var.f330931a) == null) {
            return;
        }
        ((HashSet) this.f62132o).remove(Long.valueOf(j16));
        w.s(wVar, false, false, false, 6, null);
        ((ConcurrentHashMap) this.f62131n).put(Long.valueOf(j16), Boolean.FALSE);
    }
}
