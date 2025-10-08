package com.tencent.mm.feature.brandecs.flutter;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import androidx.lifecycle.v;
import av.r;
import bv4.m;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz_base.BizFinderLivePlayersCallbackApi;
import com.tencent.pigeon.biz_base.BizFinderLivePlayersManager;
import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import com.tencent.pigeon.biz_base.BizTLTextureInfo;
import com.tencent.pigeon.biz_base.FinderLivePlayInfo;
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
import lu.g;
import lu.k;
import lu.l;
import s00.x0;
import sb5.d;
import v00.q;
import wq4.b02;
import wq4.jp1;
import xh0.t;
import xh0.w;
import xh0.y;
import y00.l0;
import yh0.c;
import yh0.i;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/feature/brandecs/flutter/FlutterBrsFinderLivePlayerPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "Lcom/tencent/pigeon/biz_base/BizFinderLivePlayersManager;", "<init>", "()V", "plugin-brandecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterBrsFinderLivePlayerPlugin implements FlutterPlugin, ActivityAware, v, BizFinderLivePlayersManager {

    /* renamed from: e, reason: collision with root package name */
    public BizFinderLivePlayersCallbackApi f62110e;

    /* renamed from: f, reason: collision with root package name */
    public MMActivity f62111f;

    /* renamed from: g, reason: collision with root package name */
    public TextureRegistry f62112g;

    /* renamed from: p, reason: collision with root package name */
    public boolean f62118p;

    /* renamed from: d, reason: collision with root package name */
    public final String f62109d = "MicroMsg.FlutterBrsFinderLivePlayerPlugin";

    /* renamed from: h, reason: collision with root package name */
    public final Map f62113h = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final Map f62114i = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f62115m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public final Map f62116n = new ConcurrentHashMap();

    /* renamed from: o, reason: collision with root package name */
    public final Set f62117o = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    public final md0 f62119q = md0.MMFinder_GetComment_Scene_LiveCard_FromBS;

    public final void a(FinderLivePlayInfo finderLivePlayInfo, w wVar, long j16) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f62116n;
        boolean z16 = (concurrentHashMap.containsKey(Long.valueOf(j16)) && o.b(concurrentHashMap.get(Long.valueOf(j16)), Boolean.TRUE)) ? false : true;
        r rVar = (r) n0.c(r.class);
        String finder_export_id = finderLivePlayInfo.getFinder_export_id();
        if (finder_export_id == null) {
            finder_export_id = "";
        }
        rVar.getClass();
        FinderObject finderObject = (FinderObject) rVar.f9472d.get(finder_export_id);
        String str = this.f62109d;
        if (finderObject == null || !z16) {
            m2.s(str, "handle stop cached play playerId: " + j16 + ", playerStatusMap.containsKey(playerId): " + concurrentHashMap.containsKey(Long.valueOf(j16)) + ", playerStatusMap[playerId]: " + concurrentHashMap.get(Long.valueOf(j16)) + " cachedFeed:" + finderObject, null);
        } else {
            jp1 liveInfo = finderObject.getLiveInfo();
            if (liveInfo != null) {
                HashSet hashSet = (HashSet) this.f62117o;
                if (!hashSet.contains(Long.valueOf(j16))) {
                    m2.s(str, "try start play after stop or destroy has been called, playerId: " + j16, null);
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j16));
                    b02 b02Var = new b02();
                    b02Var.set(0, this.f62119q.toString());
                    ((t) wVar).N(liveInfo, b02Var);
                    concurrentHashMap.put(Long.valueOf(j16), Boolean.TRUE);
                    return;
                }
            }
        }
        m mVarC = n0.c(x0.class);
        o.f(mVarC, "getService(...)");
        x0 x0Var = (x0) mVarC;
        String finder_export_id2 = finderLivePlayInfo.getFinder_export_id();
        x0.kf(x0Var, 0L, "", 65, 2, "", true, null, 0L, null, false, false, finder_export_id2 == null ? "" : finder_export_id2, null, 0, 10176, null).j().K(new l(this, j16, finderLivePlayInfo, wVar));
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderLivePlayersManager
    public void createPlayer(FinderLivePlayInfo finderLivePlayInfo, boolean z16, long j16, di5.l result) {
        o.g(finderLivePlayInfo, "finderLivePlayInfo");
        o.g(result, "result");
        MMActivity mMActivity = this.f62111f;
        String str = this.f62109d;
        if (mMActivity == null) {
            m2.e(str, "create player but activity is null", null);
            Result.Companion companion = Result.INSTANCE;
            result.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new NullPointerException("activity is null")))));
            return;
        }
        if (this.f62112g == null) {
            m2.e(str, "create player but textureRegistry is null", null);
            Result.Companion companion2 = Result.INSTANCE;
            result.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new NullPointerException("textureRegistry is null")))));
            return;
        }
        l0 l0Var = (l0) n0.c(l0.class);
        MMActivity mMActivity2 = this.f62111f;
        o.d(mMActivity2);
        w wVarAa = ((q) l0Var).aa(mMActivity2);
        TextureRegistry textureRegistry = this.f62112g;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = textureRegistry != null ? textureRegistry.createSurfaceTexture() : null;
        o.d(surfaceTextureEntryCreateSurfaceTexture);
        t tVar = (t) wVarAa;
        tVar.D(true);
        tVar.G(y.f423706s, 22);
        d dVar = tVar.f423677f;
        if (dVar != null) {
            dVar.f354646h = new g(this);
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
        BizTLPlayerInfo bizTLPlayerInfo = new BizTLPlayerInfo(new BizTLTextureInfo(Long.valueOf(surfaceTextureEntryCreateSurfaceTexture.id()), null, null, 6, null), Long.valueOf(this.f62115m.incrementAndGet()));
        StringBuilder sb6 = new StringBuilder("createPlayer: ");
        Long playerId = bizTLPlayerInfo.getPlayerId();
        o.d(playerId);
        sb6.append(playerId.longValue());
        m2.j(str, sb6.toString(), null);
        Map map = this.f62113h;
        Long playerId2 = bizTLPlayerInfo.getPlayerId();
        o.d(playerId2);
        map.put(playerId2, new lu.m(wVarAa, finderLivePlayInfo));
        Map map2 = this.f62114i;
        Long playerId3 = bizTLPlayerInfo.getPlayerId();
        o.d(playerId3);
        map2.put(playerId3, surfaceTextureEntryCreateSurfaceTexture);
        tVar.E(new k(this, bizTLPlayerInfo, finderLivePlayInfo));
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
        Map map = this.f62113h;
        lu.m mVar = (lu.m) ((LinkedHashMap) map).get(Long.valueOf(j16));
        if (mVar != null && (wVar = mVar.f300546a) != null) {
            w.s(wVar, false, false, false, 6, null);
            ((t) wVar).x();
        }
        map.remove(Long.valueOf(j16));
        Map map2 = this.f62114i;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = (TextureRegistry.SurfaceTextureEntry) ((LinkedHashMap) map2).get(Long.valueOf(j16));
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        map2.remove(Long.valueOf(j16));
        ((HashSet) this.f62117o).remove(Long.valueOf(j16));
        ((ConcurrentHashMap) this.f62116n).remove(Long.valueOf(j16));
        m2.j(this.f62109d, "destroy player " + j16, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j(this.f62109d, "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        this.f62111f = mMActivity;
        MMActivity mMActivity2 = mMActivity instanceof MMActivity ? mMActivity : null;
        if (mMActivity2 == null || (lifecycle = mMActivity2.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j(this.f62109d, "onAttachedToEngine", null);
        BizFinderLivePlayersManager.Companion companion = BizFinderLivePlayersManager.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizFinderLivePlayersManager.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f62112g = binding.getTextureRegistry();
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f62110e = new BizFinderLivePlayersCallbackApi(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        MMActivity mMActivity = this.f62111f;
        sb6.append(mMActivity != null ? Boolean.valueOf(mMActivity.isFinishing()) : null);
        m2.j(this.f62109d, sb6.toString(), null);
        MMActivity mMActivity2 = this.f62111f;
        if (!(mMActivity2 instanceof MMActivity)) {
            mMActivity2 = null;
        }
        if (mMActivity2 != null && (lifecycle = mMActivity2.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f62111f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f62111f = null;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivityForConfigChanges playerKeepers.size = ");
        Map map = this.f62113h;
        sb6.append(map.size());
        m2.j(this.f62109d, sb6.toString(), null);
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
        Map map = this.f62113h;
        sb6.append(map.size());
        m2.j(this.f62109d, sb6.toString(), null);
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
        this.f62110e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        Activity activity = binding.getActivity();
        this.f62111f = activity instanceof MMActivity ? (MMActivity) activity : null;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
        o.g(source, "source");
        o.g(event, "event");
        String str = this.f62109d;
        m2.j(str, "onStateChanged() event = " + event, null);
        if (event == androidx.lifecycle.m.ON_START) {
            this.f62118p = true;
        }
        if (event == androidx.lifecycle.m.ON_STOP) {
            this.f62118p = false;
            Map map = this.f62116n;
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
        String str = this.f62109d;
        m2.j(str, "play: " + j16, null);
        if (!this.f62118p) {
            m2.s(str, "try play when background, playerId: " + j16, null);
            return;
        }
        lu.m mVar = (lu.m) ((LinkedHashMap) this.f62113h).get(Long.valueOf(j16));
        if (mVar != null) {
            ((HashSet) this.f62117o).add(Long.valueOf(j16));
            a(mVar.f300547b, mVar.f300546a, j16);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizFinderLivePlayersManager
    public void stop(long j16) {
        w wVar;
        m2.j(this.f62109d, "stop: " + j16, null);
        lu.m mVar = (lu.m) ((LinkedHashMap) this.f62113h).get(Long.valueOf(j16));
        if (mVar == null || (wVar = mVar.f300546a) == null) {
            return;
        }
        ((HashSet) this.f62117o).remove(Long.valueOf(j16));
        w.s(wVar, false, false, false, 6, null);
        ((ConcurrentHashMap) this.f62116n).put(Long.valueOf(j16), Boolean.FALSE);
    }
}
