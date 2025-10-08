package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.live.view.BaseLivePluginLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveCustomBgImageView;
import com.tencent.mm.plugin.finder.live.widget.jw;
import com.tencent.mm.plugin.finder.live.widget.ml;
import com.tencent.mm.plugin.finder.live.widget.n40;
import com.tencent.mm.plugin.finder.live.widget.pl;
import com.tencent.mm.plugin.finder.live.widget.ql;
import com.tencent.mm.plugin.finder.live.widget.rl;
import com.tencent.mm.plugin.finder.live.widget.sl;
import com.tencent.mm.plugin.finder.live.widget.tl;
import com.tencent.mm.plugin.finder.live.widget.wl;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.cr1;
import wq4.cu2;
import wq4.mz3;
import wq4.th1;
import x52.nl;
import y62.at;
import y62.xd;

/* loaded from: classes3.dex */
public abstract class k0 extends BaseLivePluginLayout implements kc, f50.j, zb2.a, androidx.lifecycle.y {
    public static final f Companion;
    private static final String TAG;
    private final long CLEAR_RECOVERY_SCREEN_DURATION;
    private final n82.b activityScope;
    private com.tencent.mm.ui.widget.dialog.g0 alertDialog;
    private boolean audienPreloadCDNLiveConfig;
    public tb2.e buContext;
    private boolean checkMiniWin;
    private final ViewGroup commonTopContentRoot;
    private je2.a confettiBitmapManager;
    private int curNetworkQuality;
    private int curNetworkType;
    private String currentAppId;
    public xd2.m data;
    private final oh5.g emptyReuseFrameLayout$delegate;
    private g externalCallback;
    private boolean finishActivityNotReleaseLive;
    private boolean isManualClosed;
    private boolean isScreenClear;
    private int lastLiveMode;
    private int lastLiveState;
    private int lastLiveSubMode;
    private LinkedList<l92.a> lastMicCoverData;
    private JSONObject lastMicData;
    private final ArrayList<xd2.p> lastMicUserList;
    private int lastOrientation;
    private xd2.p lastPkMicUser;
    private JSONArray lastRoomPkMicUserList;
    private l92.d lastSEIMicCoverData;
    private boolean lastScreenShareMore;
    private int lastSeiMode;
    private int lastUIState;
    private int lastVoiceMode;
    private final oh5.g lazyInitPluginMap$delegate;
    private androidx.lifecycle.b0 lifeCycleRegistry;
    private final wl loadingTipWidget;
    private boolean miniWinPermission;
    private boolean onJumpHalfActivity;
    private final s onNetworkChange;
    private f50.k orientationEventListener;
    private ValueAnimator pluginAlphaModifyAnim;
    private final RelativeLayout previewRoot;
    private ld2.e2 requestLayoutCounter;
    private qb2.ha rotationHelper;
    private ValueAnimator screenClearAnim;
    private ValueAnimator screenRecoveryAnim;
    private n82.c securityDataScope;
    private jw statisticsWidget;
    private qb2.dd tempFinderLiveAssistant;
    private String tempRoomLog;
    private final Fragment uicFragment;
    private n82.b viewScope;
    private final oh5.g warnningCountWidget$delegate;

    static {
        f fVar = new f(null);
        Companion = fVar;
        TAG = "Finder.FinderBaseLivePluginLayout@" + fVar.hashCode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, Fragment fragment, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.uicFragment = fragment;
        this.lazyInitPluginMap$delegate = oh5.h.a(o.f110174d);
        this.tempRoomLog = "";
        this.currentAppId = "";
        this.curNetworkQuality = 1;
        this.curNetworkType = -1;
        this.lastOrientation = -1;
        this.loadingTipWidget = new wl(this);
        View viewFindViewById = findViewById(R.id.fh8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.previewRoot = (RelativeLayout) viewFindViewById;
        this.commonTopContentRoot = (ViewGroup) findViewById(R.id.c8f);
        this.warnningCountWidget$delegate = oh5.h.a(new j0(this));
        this.lifeCycleRegistry = new androidx.lifecycle.b0(this);
        this.activityScope = new n82.b((MMActivity) context, "activityScope");
        this.viewScope = new n82.b(this, "viewScope");
        this.securityDataScope = new n82.c(this, "securityDataScope");
        this.lastMicUserList = new ArrayList<>();
        nl nlVar = nl.f420402a;
        this.audienPreloadCDNLiveConfig = ((Number) ((o32.g) ((oh5.n) nl.Z1).getValue()).p()).intValue() == 0;
        this.lastLiveState = -1;
        this.lastUIState = -1;
        this.rotationHelper = new qb2.ha(new WeakReference((MMFinderUI) context));
        this.CLEAR_RECOVERY_SCREEN_DURATION = 300L;
        this.emptyReuseFrameLayout$delegate = oh5.h.a(new m(context));
        this.requestLayoutCounter = new ld2.e2();
        this.onNetworkChange = new s(this);
    }

    public static final void access$dispatchValueAnimator(k0 k0Var, float f16) {
        for (aj0.a aVar : k0Var.getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                if (iVar.o()) {
                    iVar.e1(f16);
                }
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = k0Var.getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.e0(liveRoomControllerStore, f16));
    }

    public static final void access$networkChange(k0 k0Var, int i16) {
        k0Var.getClass();
        vi0.g.f381984a.e("NetWorkChange");
        Iterator<T> it = k0Var.getPluginList().iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).E0(i16);
        }
        ni0.s sVarQ0 = qb2.nc.f334681a.q0();
        if (sVarQ0 != null) {
            boolean zIsLiveStarted = k0Var.isLiveStarted();
            boolean z16 = ((zd2.x6) k0Var.business(zd2.x6.class)).f444335i.size() > 0;
            int i17 = com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreVisitor", "onNetworkChange status:" + i16 + ",isLiveStart:" + zIsLiveStarted + ",haveMultiStream:" + z16 + ", netType:" + i17, null);
            if (zIsLiveStarted) {
                sh0.u uVar = sVarQ0.G1;
                if (uVar.f() || i17 == -1 || z16) {
                    return;
                }
                sh0.u.p(uVar, sVarQ0.I1, null, 2, null);
                sh0.i iVar = sVarQ0.A;
                if (iVar != null) {
                    sh0.i.a(iVar, 11, null, 2, null);
                }
            }
        }
    }

    public static final void access$onScreenClearEnd(k0 k0Var) {
        for (aj0.a aVar : k0Var.getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                iVar.h0(true);
                if (iVar.o()) {
                    iVar.c1(true);
                }
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = k0Var.getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.f0(liveRoomControllerStore));
    }

    public static final void access$onScreenClearStart(k0 k0Var) {
        for (aj0.a aVar : k0Var.getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                iVar.r(true);
                if (iVar.o()) {
                    iVar.d1(true);
                }
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = k0Var.getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.g0(liveRoomControllerStore));
    }

    public static final void access$onScreenRecoveryEnd(k0 k0Var) {
        for (aj0.a aVar : k0Var.getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                iVar.h0(false);
                if (iVar.o()) {
                    iVar.c1(false);
                }
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = k0Var.getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.h0(liveRoomControllerStore));
    }

    public static final void access$onScreenRecoveryStart(k0 k0Var) {
        for (aj0.a aVar : k0Var.getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                iVar.r(false);
                if (iVar.o()) {
                    iVar.d1(false);
                }
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = k0Var.getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.i0(liveRoomControllerStore));
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.finder.live.view.h access$seiHandleResult(com.tencent.mm.plugin.finder.live.view.k0 r17, int r18, int r19, int r20, int r21, org.json.JSONObject r22, float r23, oh5.l r24) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.k0.access$seiHandleResult(com.tencent.mm.plugin.finder.live.view.k0, int, int, int, int, org.json.JSONObject, float, oh5.l):com.tencent.mm.plugin.finder.live.view.h");
    }

    public static final void access$showStatistics(k0 k0Var) {
        vh0.e eVar = ((zd2.c2) k0Var.business(zd2.c2.class)).f443635f;
        if (!md2.j4.f304079a.E() || eVar == null) {
            return;
        }
        ((zd2.c2) k0Var.business(zd2.c2.class)).getClass();
        if (!zd2.c2.f443634h) {
            k0Var.hideStatistics();
            return;
        }
        e0 e0Var = new e0(k0Var, eVar);
        ((rd5.t0) rd5.t0.f344539d).g(new fk2.i1(e0Var));
    }

    public static final void access$updateMicSeatUserPos(k0 k0Var, LinkedList linkedList) {
        Object next;
        k0Var.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(((zd2.d4) k0Var.business(zd2.d4.class)).M3());
        arrayList.addAll(((zd2.d4) k0Var.business(zd2.d4.class)).L3());
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            l92.a aVar = (l92.a) it.next();
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, aVar.b())) {
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) next;
            if (pVar != null) {
                pVar.f422741w = aVar.f296807b.f296835e;
            }
        }
    }

    public static /* synthetic */ boolean fillBlurBg$default(k0 k0Var, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillBlurBg");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return k0Var.fillBlurBg(str, z16);
    }

    public static /* synthetic */ Rect getFocusedViewRect$default(k0 k0Var, oh5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFocusedViewRect");
        }
        if ((i16 & 1) != 0) {
            lVar = null;
        }
        return k0Var.n(lVar);
    }

    private final HashMap<String, di5.a> getLazyInitPluginMap() {
        return (HashMap) this.lazyInitPluginMap$delegate.getValue();
    }

    public static /* synthetic */ Rect getPlayerViewRect$default(k0 k0Var, int i16, int i17, oh5.l lVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlayerViewRect");
        }
        if ((i18 & 4) != 0) {
            lVar = null;
        }
        return k0Var.o(i16, i17, lVar);
    }

    private final qa2.l getSEIRenderMode() {
        return isScreenShareMode() ? md2.k4.f304092a.B1() ? qa2.l.f334075f : qa2.l.f334074e : qa2.l.f334073d;
    }

    public static /* synthetic */ Rect getTrtcPlayerViewRect$default(k0 k0Var, int i16, int i17, oh5.l lVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTrtcPlayerViewRect");
        }
        if ((i18 & 4) != 0) {
            lVar = null;
        }
        return k0Var.p(i16, i17, lVar);
    }

    public static /* synthetic */ void hideLoadingLayer$default(k0 k0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideLoadingLayer");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        k0Var.hideLoadingLayer(z16);
    }

    public static /* synthetic */ boolean notifySEIMicUserChange$default(k0 k0Var, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, oh5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifySEIMicUserChange");
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 16) != 0) {
            lVar = null;
        }
        return k0Var.notifySEIMicUserChange(jSONObject, jSONObject2, jSONObject3, z17, lVar);
    }

    public static /* synthetic */ void reset$default(k0 k0Var, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reset");
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        k0Var.reset(z16, z17);
    }

    public static /* synthetic */ void showProgressWithBlurBg$default(k0 k0Var, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showProgressWithBlurBg");
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        k0Var.showProgressWithBlurBg(str);
    }

    public static /* synthetic */ void showTipWithBlurBg$default(k0 k0Var, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTipWithBlurBg");
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        k0Var.showTipWithBlurBg(str, str2);
    }

    public static /* synthetic */ void showTipWithBlurBgAction$default(k0 k0Var, String str, String str2, String str3, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTipWithBlurBgAction");
        }
        if ((i16 & 8) != 0) {
            aVar = null;
        }
        k0Var.showTipWithBlurBgAction(str, str2, str3, aVar);
    }

    public static /* synthetic */ void showVerificationLayerInfo$default(k0 k0Var, String str, String str2, String str3, boolean z16, boolean z17, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showVerificationLayerInfo");
        }
        k0Var.showVerificationLayerInfo(str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? false : z16, (i16 & 16) != 0 ? true : z17, (i16 & 32) == 0 ? lVar : null);
    }

    public void activate(xd2.m config, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(config, "config");
        this.checkMiniWin = false;
    }

    public final void applyLiveScene(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "applyLiveScene liveScene:" + i16, null);
        zd2.v0 v0Var = (zd2.v0) business(zd2.v0.class);
        if (i16 != v0Var.V1) {
            com.tencent.mm.sdk.platformtools.m2.j(v0Var.f444143f, "liveMode " + i16, null);
        }
        v0Var.V1 = i16;
        for (aj0.a aVar : getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                aVar.K0(((com.tencent.mm.plugin.finder.live.plugin.i) aVar).f106922i);
            }
        }
    }

    public void applyState(int i16, boolean z16, int i17, boolean z17, Bundle bundle) {
        Iterator<T> it = getPluginList().iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).q0(i16, i17, bundle);
        }
    }

    public void bindData(xd2.m data) {
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "bind view:" + hashCode() + "  liveId:" + data.f422690d.f64540e, null);
        setData(data);
        setBuContext(data.f422691e);
        ((zd2.d2) business(zd2.d2.class)).f443686f = new WeakReference(this);
        h();
        zd2.v0 v0Var = (zd2.v0) business(zd2.v0.class);
        v0Var.getClass();
        v0Var.C3 = ((Number) ((o32.g) ((oh5.n) nl.f420420c1).getValue()).p()).intValue() == 1;
        v0Var.D3 = ((Number) ((o32.g) ((oh5.n) nl.f420428d1).getValue()).p()).intValue() == 1;
        ((qe2.z2) business(qe2.z2.class)).T3();
        wl wlVar = this.loadingTipWidget;
        tb2.e liveData = getBuContext();
        wlVar.getClass();
        kotlin.jvm.internal.o.g(liveData, "liveData");
        wlVar.f113544m = liveData;
    }

    public <T extends androidx.lifecycle.c1> T business(Class<T> bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        return (T) getBuContext().a(bu5);
    }

    public void callbackSEIData(int i16, mz3 mz3Var) {
    }

    public final boolean changeScreenToLandscape() {
        MMFinderUI mMFinderUI;
        xd xdVar;
        Resources resources;
        Configuration configuration;
        if (!((zd2.v0) business(zd2.v0.class)).M6()) {
            return false;
        }
        qb2.ha haVar = this.rotationHelper;
        WeakReference weakReference = haVar.f334457a;
        MMFinderUI mMFinderUI2 = (MMFinderUI) weakReference.get();
        Integer numValueOf = (mMFinderUI2 == null || (resources = mMFinderUI2.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf == null || numValueOf.intValue() != 1 || (mMFinderUI = (MMFinderUI) weakReference.get()) == null) {
            return false;
        }
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(mMFinderUI);
        String str = haVar.f334458b;
        if (!zYa) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "changeScreenToLandscape requestPermission", null);
            haVar.f334460d = kotlinx.coroutines.l.d(mMFinderUI.getUICScope(), null, null, new qb2.ea(haVar, mMFinderUI, null), 3, null);
            return false;
        }
        k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null && (xdVar = (xd) k0Var.getController(xd.class)) != null) {
            xdVar.Q3("changeScreenToLandscape");
        }
        mMFinderUI.S6(true);
        mMFinderUI.setRequestedOrientation(0);
        StringBuilder sb6 = new StringBuilder("changeScreenToLandscape curOrientation:");
        sb6.append(numValueOf);
        sb6.append(",requestOrientation:");
        MMFinderUI mMFinderUI3 = (MMFinderUI) weakReference.get();
        sb6.append(mMFinderUI3 != null ? Integer.valueOf(mMFinderUI3.getRequestedOrientation()) : null);
        sb6.append(",change:true");
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "disableAutoRotation", null);
        haVar.f334459c = false;
        return true;
    }

    public final boolean changeScreenToPortrait() {
        if (((zd2.v0) business(zd2.v0.class)).M6()) {
            return this.rotationHelper.b();
        }
        return false;
    }

    public final n82.c checkActiveAndGet() {
        if (!kotlinx.coroutines.y0.h(this.securityDataScope)) {
            n82.c cVar = this.securityDataScope;
            this.securityDataScope = new n82.c(cVar.f309391d, cVar.f309392e);
        }
        return this.securityDataScope;
    }

    public boolean checkFinishWhenDiffTask(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!(getContext() instanceof MMFinderUI) || kotlin.jvm.internal.o.b(getContext().getClass(), activity.getClass())) {
            return false;
        }
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        MMFinderUI mMFinderUI = (MMFinderUI) context;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "checkFinishWhenDiffTask activity: " + activity + " context: " + mMFinderUI + ", context.state: " + mMFinderUI.getLifecycle().b(), null);
        if (mMFinderUI.getLifecycle().b() != androidx.lifecycle.n.DESTROYED) {
            if (isLiveStarted()) {
                this.finishActivityNotReleaseLive = true;
            }
            mMFinderUI.finish();
        }
        return true;
    }

    public final void checkPauseStateWhenLiveStart() {
        cr1 cr1Var = ((zd2.v0) business(zd2.v0.class)).M4;
        String str = TAG;
        StringBuilder sb6 = new StringBuilder("checkPauseStateWhenLiveStart FinderLiveLayerShowInfo:");
        sb6.append(cr1Var != null ? Integer.valueOf(cr1Var.getInteger(0)) : null);
        sb6.append(", ");
        sb6.append(cr1Var != null ? Integer.valueOf(cr1Var.getInteger(2)) : null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        if (cr1Var != null) {
            updateLayerShowInfo(cr1Var, true);
            ((zd2.v0) business(zd2.v0.class)).M4 = null;
        }
    }

    public final void clearMicData() {
        this.lastRoomPkMicUserList = null;
        this.lastPkMicUser = null;
        this.lastMicUserList.clear();
        setCurrentMicData(new JSONObject());
        setAnchorSEIMsg(new JSONObject());
    }

    public final void disableRatation() {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "disableOritation", null);
        f50.k kVar = this.orientationEventListener;
        if (kVar != null) {
            kVar.disable();
        }
        f50.k kVar2 = this.orientationEventListener;
        if (kVar2 != null) {
            ((v63.d) kVar2).f379358g = null;
        }
        this.orientationEventListener = null;
    }

    public final void enableAutoRotation() {
        if (((zd2.v0) business(zd2.v0.class)).M6()) {
            qb2.ha haVar = this.rotationHelper;
            com.tencent.mm.sdk.platformtools.m2.j(haVar.f334458b, "enableAutoRotation", null);
            haVar.f334459c = true;
        }
    }

    public final void enableRotation() {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "enableOritation", null);
        if (((zd2.v0) business(zd2.v0.class)).M6()) {
            if (this.orientationEventListener == null) {
                f50.m mVar = (f50.m) bv4.n0.c(f50.m.class);
                Context context = getContext();
                ((e50.k) mVar).getClass();
                this.orientationEventListener = new v63.d(context, 2);
            }
            f50.k kVar = this.orientationEventListener;
            if (kVar != null) {
                ((v63.d) kVar).f379358g = this;
            }
            if (kVar != null) {
                ((v63.d) kVar).enable();
            }
        }
    }

    public final boolean fillBlurBg(String str, boolean z16) {
        return this.loadingTipWidget.b(str, z16);
    }

    public void finish() {
        if (getContext() instanceof MMFinderUI) {
            this.isManualClosed = true;
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
            ((MMFinderUI) context).finish();
        }
    }

    public final void forceScreenToLandscape() {
        if (changeScreenToLandscape()) {
            disableRatation();
            ((zd2.v0) business(zd2.v0.class)).J5(true);
            ((zd2.v0) business(zd2.v0.class)).E1 = false;
        }
    }

    public final void forceScreenToPortrait() {
        disableRatation();
        if (changeScreenToPortrait()) {
            ((zd2.v0) business(zd2.v0.class)).J5(true);
            ((zd2.v0) business(zd2.v0.class)).E1 = false;
        }
    }

    public View genRootViewByStub(int i16, View root) {
        kotlin.jvm.internal.o.g(root, "root");
        View viewInflate = ((ViewStub) root.findViewById(i16)).inflate();
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final n82.b getActivityScope() {
        return this.activityScope;
    }

    public final JSONObject getAnchorSEIMsg() {
        return ((zd2.p2) business(zd2.p2.class)).f443995y;
    }

    public final boolean getAudienPreloadCDNLiveConfig() {
        return this.audienPreloadCDNLiveConfig;
    }

    public final String getBgInfo() {
        wl wlVar = this.loadingTipWidget;
        StringBuilder sb6 = new StringBuilder("blurBgView:");
        ImageView imageView = wlVar.f113535d;
        sb6.append(imageView.getElevation());
        sb6.append('-');
        sb6.append(imageView.getVisibility() == 0);
        sb6.append(";loading:");
        ViewGroup viewGroup = wlVar.f113545n;
        sb6.append(viewGroup.getElevation());
        sb6.append('-');
        sb6.append(viewGroup.getVisibility() == 0);
        sb6.append(",root:");
        ViewGroup viewGroup2 = wlVar.f113532a;
        sb6.append(viewGroup2.getAlpha());
        sb6.append("-root:");
        sb6.append(viewGroup2.getVisibility() == 0);
        return sb6.toString();
    }

    public final tb2.e getBuContext() {
        tb2.e eVar = this.buContext;
        if (eVar != null) {
            return eVar;
        }
        kotlin.jvm.internal.o.o("buContext");
        throw null;
    }

    public final boolean getCheckMiniWin() {
        return this.checkMiniWin;
    }

    public final ViewGroup getCommonTopContentRoot() {
        return this.commonTopContentRoot;
    }

    public final je2.a getConfettiBitmapManager() {
        return this.confettiBitmapManager;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public <T extends LiveRoomController> T getController(Class<T> modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return (T) getData().f422692f.controller(modelClass);
    }

    public final int getCurNetworkQuality() {
        return this.curNetworkQuality;
    }

    public final int getCurNetworkType() {
        return this.curNetworkType;
    }

    public final String getCurrentAppId() {
        return this.currentAppId;
    }

    public final JSONObject getCurrentMicData() {
        return ((zd2.p2) business(zd2.p2.class)).f443994x;
    }

    public final xd2.m getData() {
        xd2.m mVar = this.data;
        if (mVar != null) {
            return mVar;
        }
        kotlin.jvm.internal.o.o("data");
        throw null;
    }

    public final FrameLayout getEmptyReuseFrameLayout() {
        return (FrameLayout) this.emptyReuseFrameLayout$delegate.getValue();
    }

    public final g getExternalCallback() {
        return this.externalCallback;
    }

    public final qb2.dd getFinderLiveAssistant() {
        return qb2.nc.f334681a.j(this);
    }

    public final boolean getFinishActivityNotReleaseLive() {
        return this.finishActivityNotReleaseLive;
    }

    public final JSONObject getFullSEIData() {
        return ((zd2.p2) business(zd2.p2.class)).f443996z;
    }

    public final int getLastLiveState() {
        return this.lastLiveState;
    }

    public final JSONObject getLastMicData() {
        return this.lastMicData;
    }

    public final ArrayList<xd2.p> getLastMicUserList() {
        return this.lastMicUserList;
    }

    public final int getLastOrientation() {
        return this.lastOrientation;
    }

    public final xd2.p getLastPkMicUser() {
        return this.lastPkMicUser;
    }

    public final JSONArray getLastRoomPkMicUserList() {
        return this.lastRoomPkMicUserList;
    }

    public final int getLastUIState() {
        return this.lastUIState;
    }

    public final androidx.lifecycle.b0 getLifeCycleRegistry() {
        return this.lifeCycleRegistry;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.lifeCycleRegistry;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public abstract /* synthetic */ int getLiveRole();

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public aj0.c getLiveStatus() {
        return this;
    }

    public final wl getLoadingTipWidget() {
        return this.loadingTipWidget;
    }

    public final boolean getMiniWinPermission() {
        return this.miniWinPermission;
    }

    public final boolean getOnJumpHalfActivity() {
        return this.onJumpHalfActivity;
    }

    public final f50.k getOrientationEventListener() {
        return this.orientationEventListener;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public <T extends com.tencent.mm.plugin.finder.live.plugin.i> T getPlugin(Class<T> modelClass) {
        di5.a aVar;
        T t16;
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        synchronized (getPluginList()) {
            for (aj0.a aVar2 : getPluginList()) {
                if (modelClass.isInstance(aVar2)) {
                    return (T) aVar2;
                }
            }
            String str = "Finder.Live:" + modelClass.getCanonicalName();
            if (!getLazyInitPluginMap().containsKey(str) || (aVar = getLazyInitPluginMap().get(str)) == null || (t16 = (T) aVar.invoke()) == null) {
                return null;
            }
            getLazyInitPluginMap().remove(str);
            if (modelClass.isInstance(t16)) {
                getPluginList().add(t16);
                com.tencent.mm.sdk.platformtools.m2.j(TAG, "lazy init plugin with key:" + str, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(TAG, "lazy init plugin with key:" + str + " create error!", null);
            }
            return t16;
        }
    }

    public final List<aj0.a> getPlugins() {
        return getPluginList();
    }

    public final RelativeLayout getPreviewRoot() {
        return this.previewRoot;
    }

    public final n82.c getSecurityDataScope() {
        return this.securityDataScope;
    }

    public final jw getStatisticsWidget() {
        return this.statisticsWidget;
    }

    public abstract ei0.v0 getTRTCLiveCore();

    public final qb2.dd getTempFinderLiveAssistant() {
        return this.tempFinderLiveAssistant;
    }

    public final String getTempRoomLog() {
        return this.tempRoomLog;
    }

    public final Fragment getUicFragment() {
        return this.uicFragment;
    }

    public final int getVideoSpaceHeight() {
        at atVar = (at) getData().f422692f.controller(at.class);
        if (atVar != null) {
            return atVar.f430256q;
        }
        return 0;
    }

    public final n82.b getViewScope() {
        return this.viewScope;
    }

    public final n40 getWarnningCountWidget() {
        return (n40) this.warnningCountWidget$delegate.getValue();
    }

    public final void goGetLuckMoney(Activity activity, String str, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() || !z16) {
            com.tencent.mm.sdk.platformtools.m2.s(TAG, "goGetLuckMoney redPacketId:" + str + " enableGetLuckMoney:" + z16 + " return for isTeenMode", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "goGetLuckMoney redPacketId:" + str, null);
        if (str != null) {
            int i16 = md2.k4.f304092a.A1() ? 1 : 2;
            qb2.dd finderLiveAssistant = getFinderLiveAssistant();
            if (finderLiveAssistant != null) {
                long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
                long j17 = ((zd2.x0) business(zd2.x0.class)).f444313m;
                String nonceId = ((zd2.x0) business(zd2.x0.class)).f444321u;
                byte[] bArr = ((zd2.x0) business(zd2.x0.class)).f444314n;
                List listC = ph5.b0.c(str);
                hc hcVar = new hc(new WeakReference(this), new WeakReference(activity));
                qb2.e4 e4Var = (qb2.e4) finderLiveAssistant;
                kotlin.jvm.internal.o.g(nonceId, "nonceId");
                ma5.g gVarJ = new rb2.u0(j16, j17, nonceId, bArr, i16, listC).j();
                gVarJ.K(new qb2.y1(hcVar));
                if (e4Var.J() == null || !(e4Var.J() instanceof MMActivity)) {
                    return;
                }
                Context contextJ = e4Var.J();
                kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) contextJ);
            }
        }
    }

    public final void h() {
        if (this.lifeCycleRegistry.f7280c == androidx.lifecycle.n.DESTROYED) {
            this.lifeCycleRegistry = new androidx.lifecycle.b0(this);
            this.viewScope = new n82.b(this, "viewScope");
        }
        this.lifeCycleRegistry.i(androidx.lifecycle.n.RESUMED);
    }

    public final void handleRecvLuckyMoneyErr(int i16) {
        ah0.v.V(new n(i16, this));
    }

    public void hideLoadingLayer(boolean z16) {
        wl wlVar = this.loadingTipWidget;
        wlVar.f113536e.removeCallbacks(wlVar.f113546o);
        tb2.e eVar = wlVar.f113544m;
        wlVar.b(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444185n : null, false);
        if (wlVar.f113534c == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            wlVar.f113534c = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.addUpdateListener(new pl(wlVar));
                valueAnimatorOfFloat.addListener(new ql(wlVar));
            }
        }
        if (z16) {
            ValueAnimator valueAnimator = wlVar.f113534c;
            if (valueAnimator != null) {
                valueAnimator.start();
                return;
            }
            return;
        }
        wlVar.c();
        wl.d(wlVar, false, 1, null);
        wlVar.f113535d.setElevation(wlVar.f113532a.getContext().getResources().getDimensionPixelSize(R.dimen.a3y));
        wlVar.f113538g.setVisibility(8);
        wlVar.f113540i.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView = wlVar.f113542k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ViewGroup viewGroup = wlVar.f113545n;
        viewGroup.setVisibility(8);
        viewGroup.setBackgroundColor(Color.parseColor("#99000000"));
        viewGroup.setClickable(false);
    }

    public final void hideProgress() {
        this.loadingTipWidget.c();
    }

    public final void hideStatistics() {
        jw jwVar = this.statisticsWidget;
        if (jwVar != null) {
            jwVar.f112235a.setVisibility(8);
            jwVar.f112236b.setVisibility(8);
        }
    }

    public void initLogic(LiveConfig config, boolean z16) {
        kotlin.jvm.internal.o.g(config, "config");
    }

    public final boolean isDestroyed() {
        if (getContext() == null || !(getContext() instanceof Activity)) {
            return false;
        }
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).isDestroyed();
    }

    public final boolean isInLinkMic() {
        JSONArray jSONArray = this.lastRoomPkMicUserList;
        int length = jSONArray != null ? jSONArray.length() : 0;
        int size = ((zd2.d4) business(zd2.d4.class)).f443714w.size();
        boolean z16 = ((zd2.d4) business(zd2.d4.class)).f443706s.size() > 0;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "isInLinkMic size roomPkUserList: " + length + " audienceListSize: " + size + " curLinkMicUser: " + z16, null);
        return length > 0 || size > 0 || z16;
    }

    public final boolean isLiveFinished() {
        return ((zd2.v0) business(zd2.v0.class)).Q4();
    }

    public final boolean isLiveStarted() {
        return ((zd2.v0) business(zd2.v0.class)).W4();
    }

    public final boolean isManualClosed() {
        return this.isManualClosed;
    }

    public final boolean isScreenClear() {
        return this.isScreenClear;
    }

    public boolean isScreenShareMode() {
        vh0.p pVar;
        ei0.v0 tRTCLiveCore = getTRTCLiveCore();
        return (tRTCLiveCore == null || (pVar = tRTCLiveCore.D) == null || !pVar.f381735i) ? false : true;
    }

    public boolean isSwipeBack() {
        zp2.v0 v0Var = zp2.v0.f446720a;
        kotlin.jvm.internal.o.f(getContext(), "getContext(...)");
        if (!bv4.n0.h(y00.x0.class)) {
            return false;
        }
        s.e.a(bv4.n0.c(y00.x0.class));
        throw null;
    }

    public void keyboardChange(boolean z16, int i16) {
        for (aj0.a aVar : getPluginList()) {
            if (aVar.u0() == 0) {
                aVar.w0(z16, i16);
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.f(liveRoomControllerStore, z16, i16));
    }

    public final LinkedHashMap m(LinkedList linkedList, Rect rect) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i16 = rect.top;
        if ((linkedList != null ? linkedList.size() : 0) <= 0) {
            String str = ((zd2.x0) business(zd2.x0.class)).f444316p.f411178n;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put(str, new Rect(0, 0, iWidth, iHeight));
        } else if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                l92.a aVar = (l92.a) it.next();
                l92.h hVar = aVar.f296807b;
                float f16 = hVar.f13002a;
                float f17 = hVar.f13003b;
                float f18 = iWidth;
                float f19 = i16;
                float f26 = iHeight;
                linkedHashMap.put(aVar.b(), new Rect(fi5.d.b(f16 * f18), fi5.d.b((f17 * f26) + f19), fi5.d.b((f16 + hVar.f13004c) * f18), fi5.d.b(f19 + ((f17 + hVar.f13005d) * f26))));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "genMicRectMap rectMap:" + linkedHashMap, null);
        return linkedHashMap;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void mount() {
        super.mount();
        h();
        rg0.j1.n().a(this.onNetworkChange);
        xi0.k.f423962a = this;
        zb2.h hVar = zb2.h.f443354a;
        zb2.h.f443361h = new WeakReference(this);
        d72.y yVar = d72.y.f208552a;
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        yVar.i(liveRoomControllerStore, new d72.p(liveRoomControllerStore, this));
        wl wlVar = this.loadingTipWidget;
        ImageView imageView = wlVar.f113535d;
        FinderLiveCustomBgImageView finderLiveCustomBgImageView = imageView instanceof FinderLiveCustomBgImageView ? (FinderLiveCustomBgImageView) imageView : null;
        if (finderLiveCustomBgImageView != null) {
            finderLiveCustomBgImageView.setOnDrawableChangedListener((ml) ((oh5.n) wlVar.f113547p).getValue());
        }
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            LiveRoomControllerStore liveRoomControllerStore2 = getData().f422692f;
            kotlin.jvm.internal.o.g(liveRoomControllerStore2, "<this>");
            yVar.i(liveRoomControllerStore2, new d72.d0(liveRoomControllerStore2));
        }
    }

    public final Rect n(oh5.l lVar) {
        View viewL;
        View viewW1;
        int iIntValue = lVar != null ? ((Number) lVar.f319907d).intValue() : nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        int iIntValue2 = lVar != null ? ((Number) lVar.f319908e).intValue() : nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        ViewGroup.LayoutParams layoutParams = this.previewRoot.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.height = iIntValue2;
            layoutParams2.topMargin = 0;
            layoutParams2.width = iIntValue;
        }
        ka2.w wVar = (ka2.w) getPlugin(ka2.w.class);
        ViewGroup.LayoutParams layoutParams3 = (wVar == null || (viewW1 = wVar.w1()) == null) ? null : viewW1.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.height = iIntValue2;
            layoutParams4.setMargins(0, 0, 0, 0);
            layoutParams4.width = iIntValue;
        }
        ka2.w wVar2 = (ka2.w) getPlugin(ka2.w.class);
        ViewGroup.LayoutParams layoutParams5 = (wVar2 == null || (viewL = wVar2.x1().l()) == null) ? null : viewL.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 != null) {
            layoutParams6.setMargins(0, 0, 0, 0);
        }
        ViewGroup viewGroup = this.commonTopContentRoot;
        ViewGroup.LayoutParams layoutParams7 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams8 = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            layoutParams8.height = iIntValue2;
            layoutParams8.topMargin = 0;
            layoutParams8.width = iIntValue;
        }
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "getFocusedViewRect width: " + iIntValue + " height: " + iIntValue2, null);
        return new Rect(0, 0, iIntValue, iIntValue2);
    }

    public final boolean needMiniWindow() {
        return ((zd2.v0) business(zd2.v0.class)).E1;
    }

    public final boolean needRemoveActivity() {
        return ((zd2.v0) business(zd2.v0.class)).F1;
    }

    public final void notify2ChangeCommentHeight(View view, String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        if (isLandscape()) {
            return;
        }
        if (view != null) {
            view.post(new p(view, tag, this));
        } else {
            post(new q(tag, this));
        }
    }

    public final void notifyFullSeiDataChange(String userId, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(userId, "userId");
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new h72.j(liveRoomControllerStore, userId, jSONObject));
    }

    public boolean notifySEIMicUserChange(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, oh5.l lVar) {
        JSONObject jSONObject4;
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new h72.l(liveRoomControllerStore, jSONObject, jSONObject2, jSONObject3));
        if (jSONObject2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "notifyRoomPKMicUserChange: micData is null!", null);
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("list");
        String str = ((zd2.x0) business(zd2.x0.class)).f444316p.f411178n;
        if (str == null) {
            str = "";
        }
        boolean zB = qa2.r.f334077a.b(str, jSONObject2, this.lastSEIMicCoverData);
        boolean z17 = this.lastScreenShareMore != isScreenShareMode();
        int iOptInt = jSONObject3 != null ? jSONObject3.optInt("as") : 0;
        boolean z18 = this.lastVoiceMode != iOptInt;
        String strOptString = jSONObject != null ? jSONObject.optString("lm") : null;
        String str2 = strOptString != null ? strOptString : "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            jSONObject4 = new JSONObject();
        } else {
            try {
                jSONObject4 = new JSONObject(str2);
            } catch (JSONException unused) {
                jSONObject4 = new JSONObject();
            }
        }
        int iOptInt2 = jSONObject4.optInt("lm");
        int iOptInt3 = jSONObject4.optInt("lsm");
        boolean z19 = iOptInt2 != this.lastLiveMode;
        boolean z26 = iOptInt3 != this.lastLiveSubMode;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "notifyRoomPKMicUserChange diffLiveMode: " + z19 + " diffLiveSubMode: " + z26 + " diffScreenShareMode: " + z17 + " diffVoiceModeChange: " + z18 + " diffSeiDataChange: " + zB + " forceUpdate:" + z16 + ", micData: " + jSONObject2 + " lastMicData:" + this.lastMicData, null);
        if (!zB && !z16 && !z17 && !z18 && !z19 && !z26) {
            return false;
        }
        if (!(str.length() > 0)) {
            return false;
        }
        ah0.v.V(new r(this, jSONObject2, iOptInt2, iOptInt3, jSONArrayOptJSONArray, iOptInt, lVar, z18, z16));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x005c, code lost:
    
        if ((th0.q.Q1 != null) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect o(int r10, int r11, oh5.l r12) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.k0.o(int, int, oh5.l):android.graphics.Rect");
    }

    public void onAcceptBattleTimeout() {
    }

    public void onAcceptLiveMicSizeCheck(xi0.a info) {
        kotlin.jvm.internal.o.g(info, "info");
        String str = TAG;
        StringBuilder sb6 = new StringBuilder("onAcceptLiveMicSizeCheck: self: ");
        sb6.append(((zd2.v0) business(zd2.v0.class)).k5());
        sb6.append(" userId: ");
        String str2 = info.f423935c;
        sb6.append(str2);
        sb6.append(" audienceSize: ");
        sb6.append(((zd2.d4) business(zd2.d4.class)).f443714w.size());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (com.tencent.mm.sdk.platformtools.x8.D0(((zd2.v0) business(zd2.v0.class)).k5(), str2) && ((zd2.d4) business(zd2.d4.class)).f443714w.size() == 0 && kotlin.jvm.internal.o.b(((zd2.k4) business(zd2.k4.class)).f443879m.getValue(), Boolean.FALSE)) {
            int iF0 = md2.k4.F0(md2.k4.f304092a, 0, 0, 3, null);
            int i16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
            int width = (int) (getWidth() / 1.2244898f);
            ViewGroup.LayoutParams layoutParams = this.previewRoot.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.height = width;
                layoutParams2.topMargin = iF0;
                layoutParams2.width = i16;
            }
            ViewGroup viewGroup = this.commonTopContentRoot;
            Object layoutParams3 = viewGroup != null ? viewGroup.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.height = width;
                layoutParams4.topMargin = iF0;
                layoutParams4.width = i16;
            }
        }
    }

    @Override // zb2.a
    public void onAcceptMicTimeout(String str) {
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onActivityResult,requestCode:" + i16 + ",resultCode:" + i17, null);
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.g(liveRoomControllerStore, i16, i17, intent));
    }

    @Override // xi0.g
    public void onAnchorCallInterruption(boolean z16) {
        qb2.sc scVar = qb2.sc.f334915a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "notify anchor call interruption change: " + z16, null);
        Iterator it = qb2.sc.f334922h.entrySet().iterator();
        while (it.hasNext()) {
            ((di5.l) ((Map.Entry) it.next()).getValue()).invoke(Boolean.valueOf(z16));
        }
    }

    @Override // xi0.g
    public void onAnchorConnectionChange(boolean z16) {
        qb2.sc scVar = qb2.sc.f334915a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "notify anchor connection change", null);
        Iterator it = qb2.sc.f334921g.entrySet().iterator();
        while (it.hasNext()) {
            ((di5.l) ((Map.Entry) it.next()).getValue()).invoke(Boolean.valueOf(z16));
        }
    }

    @Override // zb2.a
    public void onApplyBattleTimeout() {
    }

    public void onApplyLiveMic(xi0.b info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void onApplyMicTimeout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ld2.e2 e2Var = this.requestLayoutCounter;
        if (e2Var != null) {
            e2Var.getClass();
        }
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public boolean onBackPress() {
        boolean zOnBackPress;
        boolean zOnBackPress2 = super.onBackPress();
        if (zOnBackPress2) {
            return zOnBackPress2;
        }
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        synchronized (liveRoomControllerStore) {
            Iterator<T> it = liveRoomControllerStore.getControllers().iterator();
            do {
                zOnBackPress = false;
                if (!it.hasNext()) {
                    return false;
                }
                Object obj = (LiveRoomController) it.next();
                d72.e eVar = obj instanceof d72.e ? (d72.e) obj : null;
                if (eVar != null) {
                    zOnBackPress = eVar.onBackPress();
                }
            } while (!zOnBackPress);
            return true;
        }
    }

    public void onBanLiveComment(xi0.c info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void onCloseApplyLiveMic(xi0.d info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void onCloseLive(xi0.e info) {
        kotlin.jvm.internal.o.g(info, "info");
        throw null;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        for (aj0.a aVar : getPluginList()) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i ? (com.tencent.mm.plugin.finder.live.plugin.i) aVar : null;
            if (iVar != null) {
                iVar.f1(newConfig);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ld2.e2 e2Var = this.requestLayoutCounter;
        if (e2Var != null) {
            e2Var.getClass();
        }
    }

    public final void onLandscapeAction(int i16, int i17, Bundle bundle, Object obj) {
        if (!isLandscape()) {
            forceScreenToLandscape();
            return;
        }
        ((zd2.v0) business(zd2.v0.class)).J5(false);
        ((zd2.v0) business(zd2.v0.class)).E1 = true;
        int i18 = bundle != null && bundle.containsKey("ACTION_POST_LANDSCAPE_DELAY") ? bundle.getInt("ACTION_POST_LANDSCAPE_DELAY") : 0;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onLandscapeAction action:" + bundle + ", orientation:" + getContext().getResources().getConfiguration().orientation + ",delayMs:" + i18, null);
        for (aj0.a aVar : getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                if (i18 > 0) {
                    ((com.tencent.mm.plugin.finder.live.plugin.i) aVar).j1(bundle, i18);
                } else {
                    ((com.tencent.mm.plugin.finder.live.plugin.i) aVar).i1(bundle);
                }
            }
        }
    }

    public abstract void onLiveEventCallback(int i16, Bundle bundle);

    public void onLiveMicSucc(xi0.j info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void onNewIntent(Intent intent) {
        for (aj0.a aVar : getPluginList()) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i ? (com.tencent.mm.plugin.finder.live.plugin.i) aVar : null;
            if (iVar != null) {
                iVar.k1(intent);
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.h(liveRoomControllerStore, intent));
    }

    public void onOnlineLiveList(xi0.n info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        MMFinderUI mMFinderUI;
        Resources resources;
        Configuration configuration;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "#setNewGuide inSideBarStatus, return", null);
            return;
        }
        int i17 = ((zd2.v0) business(zd2.v0.class)).f444181m2;
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "onOrientationChange init orientaion:" + i16, null);
            ((zd2.v0) business(zd2.v0.class)).X5(i16);
            return;
        }
        if (i17 != i16) {
            if (i16 != 0) {
                Context context2 = getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                bd2.q qVar = ((bd2.v) zVar.a((AppCompatActivity) context2).a(bd2.v.class)).f14522f;
                if (qVar != null) {
                    qVar.j();
                }
            }
            enableAutoRotation();
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "onOrientationChange lastRotationFromSensor:" + i17 + ",cur orientation:" + i16, null);
            ((zd2.v0) business(zd2.v0.class)).X5(i16);
        }
        qb2.ha haVar = this.rotationHelper;
        String str = haVar.f334458b;
        if (haVar.f334459c) {
            try {
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n(str, th6, "checkSystemAutoRotation", new Object[0]);
            }
            boolean z16 = Settings.System.getInt(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver(), "accelerometer_rotation") == 1;
            if (z16) {
                kotlinx.coroutines.q2 q2Var = haVar.f334460d;
                if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "onOrientationChange permissionJob isActive", null);
                    return;
                }
                if (i16 != 90 && i16 != 270) {
                    haVar.b();
                    return;
                }
                boolean z17 = i16 == 90;
                WeakReference weakReference = haVar.f334457a;
                MMFinderUI mMFinderUI2 = (MMFinderUI) weakReference.get();
                Integer numValueOf = (mMFinderUI2 == null || (resources = mMFinderUI2.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
                if (numValueOf == null || numValueOf.intValue() != 1 || (mMFinderUI = (MMFinderUI) weakReference.get()) == null) {
                    return;
                }
                if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(mMFinderUI)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "changeScreenToUserLandscape requestPermission", null);
                    haVar.f334460d = kotlinx.coroutines.l.d(mMFinderUI.getUICScope(), null, null, new qb2.fa(haVar, mMFinderUI, null), 3, null);
                    return;
                }
                mMFinderUI.S6(true);
                if (z17) {
                    mMFinderUI.setRequestedOrientation(8);
                } else {
                    mMFinderUI.setRequestedOrientation(0);
                }
                StringBuilder sb6 = new StringBuilder("changeScreenToUserLandscape curOrientation:");
                sb6.append(numValueOf);
                sb6.append(",requestOrientation:");
                MMFinderUI mMFinderUI3 = (MMFinderUI) weakReference.get();
                sb6.append(mMFinderUI3 != null ? Integer.valueOf(mMFinderUI3.getRequestedOrientation()) : null);
                sb6.append(",change:true");
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                com.tencent.mm.sdk.platformtools.m2.j(haVar.f334458b, "disableAutoRotation", null);
                haVar.f334459c = false;
            }
        }
    }

    @Override // xi0.g
    public void onPkMicLiveRoomImgChanged(th1 contract) {
        kotlin.jvm.internal.o.g(contract, "contract");
        ka2.w wVar = (ka2.w) getPlugin(ka2.w.class);
        if (wVar != null) {
            if (!(wVar.u0() == 0)) {
                wVar = null;
            }
            if (wVar != null) {
                wVar.x1().s(contract);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public void onPluginAlphaModify(float f16, float f17) {
        ValueAnimator valueAnimator = this.pluginAlphaModifyAnim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f16, f17).setDuration(this.CLEAR_RECOVERY_SCREEN_DURATION);
        duration.addListener(new t(f16, f17));
        duration.addUpdateListener(new u(this));
        duration.setInterpolator(new DecelerateInterpolator());
        this.pluginAlphaModifyAnim = duration;
        duration.start();
    }

    public final void onPortraitAction(int i16, int i17, Bundle bundle, Object obj) {
        if (isLandscape()) {
            forceScreenToPortrait();
            return;
        }
        ((zd2.v0) business(zd2.v0.class)).J5(false);
        ((zd2.v0) business(zd2.v0.class)).E1 = true;
        int i18 = bundle != null && bundle.containsKey("ACTION_POST_PORTRAIT_DELAY") ? bundle.getInt("ACTION_POST_PORTRAIT_DELAY") : 0;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onPortraitAction action:" + bundle + ", orientation:" + getContext().getResources().getConfiguration().orientation + ",delayMs:" + i18, null);
        for (aj0.a aVar : getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                if (i18 > 0) {
                    ((com.tencent.mm.plugin.finder.live.plugin.i) aVar).B(bundle, obj, i18);
                } else {
                    ((com.tencent.mm.plugin.finder.live.plugin.i) aVar).l1(bundle, obj);
                }
            }
        }
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (string == null) {
            string = "";
        }
        Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
        if (!kotlin.jvm.internal.o.b(string, "PORTRAIT_ACTION_PRODUCT_REPLAY_VIEW") || bundle2 == null) {
            return;
        }
        long j16 = bundle2.getLong("KEY_PROMOTE_ID", 0L);
        cu2 cu2Var = new cu2();
        cu2Var.parseFrom(bundle2.getByteArray("KEY_PROMOTE_ITEM"));
        int i19 = bundle2.getInt("KEY_PROMOTE_SOURCE", 0);
        String string2 = bundle2.getString("KEY_PROMOTE_JUMP_ID", "");
        String str = string2 == null ? "" : string2;
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.l1(context, getBuContext(), j16, cu2Var, i19, "", str);
    }

    @Override // zb2.a
    public void onRandomMatchTimeout() {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public void onScreenClear(boolean z16) {
        for (aj0.a aVar : getPluginList()) {
            if ((aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) && ((com.tencent.mm.plugin.finder.live.plugin.i) aVar).o()) {
                String str = TAG;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(aVar.name());
                sb6.append(" screen switch, visibility:");
                sb6.append(aVar.f3734d.getVisibility());
                sb6.append(", cacheVisibility:");
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                sb6.append(iVar.f106922i);
                sb6.append(", clear:");
                sb6.append(z16);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                iVar.f106923m = z16 ? 8 : 65535;
            }
        }
        if (z16) {
            this.isScreenClear = true;
            if (this.screenClearAnim == null) {
                ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(this.CLEAR_RECOVERY_SCREEN_DURATION);
                duration.addListener(new i(this));
                duration.addUpdateListener(new j(this));
                duration.setInterpolator(new DecelerateInterpolator());
                this.screenClearAnim = duration;
            }
            ValueAnimator valueAnimator = this.screenClearAnim;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.screenClearAnim;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
                return;
            }
            return;
        }
        this.isScreenClear = false;
        if (this.screenRecoveryAnim == null) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.CLEAR_RECOVERY_SCREEN_DURATION);
            duration2.addListener(new k(this));
            duration2.addUpdateListener(new l(this));
            ValueAnimator valueAnimator3 = this.screenRecoveryAnim;
            if (valueAnimator3 != null) {
                valueAnimator3.setInterpolator(new AccelerateInterpolator());
            }
            this.screenRecoveryAnim = duration2;
        }
        ValueAnimator valueAnimator4 = this.screenRecoveryAnim;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = this.screenRecoveryAnim;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public boolean onSwipeBack() {
        if (super.onSwipeBack()) {
            return false;
        }
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        synchronized (liveRoomControllerStore) {
            for (Object obj : liveRoomControllerStore.getControllers()) {
                d72.e eVar = obj instanceof d72.e ? (d72.e) obj : null;
                if (eVar != null ? eVar.onSwipeBack() : false) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect p(int r17, int r18, oh5.l r19) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.k0.p(int, int, oh5.l):android.graphics.Rect");
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void pause() {
        super.pause();
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.i(liveRoomControllerStore));
    }

    public final void processFinderLiveLayerShowInfo(cr1 cr1Var) {
        boolean zW4 = ((zd2.v0) business(zd2.v0.class)).W4();
        String str = TAG;
        StringBuilder sb6 = new StringBuilder("processFinderLiveLayerShowInfo FinderLiveLayerShowInfo:");
        sb6.append(cr1Var != null ? Integer.valueOf(cr1Var.getInteger(0)) : null);
        sb6.append(", ");
        sb6.append(cr1Var != null ? Integer.valueOf(cr1Var.getInteger(2)) : null);
        sb6.append(", liveStart:");
        sb6.append(zW4);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (cr1Var != null) {
            if (zW4) {
                updateLayerShowInfo(cr1Var, true);
            } else {
                ((zd2.v0) business(zd2.v0.class)).M4 = cr1Var;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public qb2.dd provideFinderLiveAssistant() {
        return getFinderLiveAssistant();
    }

    public void registerLazyInitPluginTask(String key, di5.a task) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(task, "task");
        if (getLazyInitPluginMap().containsKey(key)) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, key.concat(" has been register!"), null);
        } else {
            getLazyInitPluginMap().put(key, task);
        }
    }

    public abstract void release();

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        ld2.e2 e2Var = this.requestLayoutCounter;
        if (e2Var != null) {
            e2Var.getClass();
        }
    }

    public void reset(boolean z16, boolean z17) {
        if (z16) {
            return;
        }
        aj0.b bVar = aj0.b.T2;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_UPDATE_BY_ROLE_CHANGE", z17);
        statusChange(bVar, bundle);
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void resume() {
        super.resume();
        this.checkMiniWin = false;
        ((zd2.v0) business(zd2.v0.class)).E1 = true;
        ((zd2.v0) business(zd2.v0.class)).F1 = false;
        ((zd2.v0) business(zd2.v0.class)).J5(false);
        ((zd2.v0) business(zd2.v0.class)).T4 = false;
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.j(liveRoomControllerStore));
    }

    @Override // com.tencent.mm.plugin.finder.live.view.kc
    public ViewGroup rootView() {
        return getParent();
    }

    public final void setAnchorSEIMsg(JSONObject jSONObject) {
        ((zd2.p2) business(zd2.p2.class)).f443995y = jSONObject;
    }

    public final void setAudienPreloadCDNLiveConfig(boolean z16) {
        this.audienPreloadCDNLiveConfig = z16;
    }

    public final void setBuContext(tb2.e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.buContext = eVar;
    }

    public final void setCheckMiniWin(boolean z16) {
        this.checkMiniWin = z16;
    }

    public final void setConfettiBitmapManager(je2.a aVar) {
        this.confettiBitmapManager = aVar;
    }

    public final void setCurNetworkQuality(int i16) {
        this.curNetworkQuality = i16;
    }

    public final void setCurNetworkType(int i16) {
        this.curNetworkType = i16;
    }

    public final void setCurrentAppId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.currentAppId = str;
    }

    public final void setCurrentMicData(JSONObject jSONObject) {
        ((zd2.p2) business(zd2.p2.class)).f443994x = jSONObject;
    }

    public final void setData(xd2.m mVar) {
        kotlin.jvm.internal.o.g(mVar, "<set-?>");
        this.data = mVar;
    }

    public final void setExternalCallback(g gVar) {
        this.externalCallback = gVar;
    }

    public final void setFinishActivityNotReleaseLive(boolean z16) {
        this.finishActivityNotReleaseLive = z16;
    }

    public final void setFullSEIData(JSONObject jSONObject) {
        ((zd2.p2) business(zd2.p2.class)).f443996z = jSONObject;
    }

    public final void setLastLiveState(int i16) {
        this.lastLiveState = i16;
    }

    public final void setLastMicData(JSONObject jSONObject) {
        this.lastMicData = jSONObject;
    }

    public final void setLastOrientation(int i16) {
        this.lastOrientation = i16;
    }

    public final void setLastPkMicUser(xd2.p pVar) {
        this.lastPkMicUser = pVar;
    }

    public final void setLastRoomPkMicUserList(JSONArray jSONArray) {
        this.lastRoomPkMicUserList = jSONArray;
    }

    public final void setLastUIState(int i16) {
        this.lastUIState = i16;
    }

    public final void setLifeCycleRegistry(androidx.lifecycle.b0 b0Var) {
        kotlin.jvm.internal.o.g(b0Var, "<set-?>");
        this.lifeCycleRegistry = b0Var;
    }

    public final void setManualClosed(boolean z16) {
        this.isManualClosed = z16;
    }

    public final void setMiniWinPermission(boolean z16) {
        this.miniWinPermission = z16;
    }

    public final void setOnJumpHalfActivity(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "minitest set onJumpHalfActivity " + z16, null);
        this.onJumpHalfActivity = z16;
    }

    public final void setOrientationEventListener(f50.k kVar) {
        this.orientationEventListener = kVar;
    }

    public final void setSecurityDataScope(n82.c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.securityDataScope = cVar;
    }

    public final void setStatisticsWidget(jw jwVar) {
        this.statisticsWidget = jwVar;
    }

    public final void setTempFinderLiveAssistant(qb2.dd ddVar) {
        this.tempFinderLiveAssistant = ddVar;
        String strA = ddVar != null ? qb2.ed.a(ddVar) : null;
        if (strA == null) {
            strA = "";
        }
        this.tempRoomLog = strA;
    }

    public final void setTempRoomLog(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.tempRoomLog = str;
    }

    public final void setViewScope(n82.b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<set-?>");
        this.viewScope = bVar;
    }

    public final boolean showAlertDialog(Activity activity, String str, String str2, String str3) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.alertDialog;
        if (kotlin.jvm.internal.o.b(g0Var != null ? Boolean.valueOf(g0Var.isShowing()) : null, Boolean.TRUE) || isDestroyed() || str2 == null) {
            return false;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
        if (str == null || str.length() == 0) {
            r1Var.g(str2);
        } else {
            r1Var.t(str);
            r1Var.g(str2);
        }
        String string = activity.getResources().getString(R.string.d3z);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (str3 == null || str3.length() == 0) {
            str3 = string;
        }
        r1Var.a(false);
        r1Var.n(str3);
        r1Var.l(y.f110396a);
        r1Var.e(z.f110432d);
        r1Var.o();
        this.alertDialog = r1Var.f198589c;
        return true;
    }

    public final void showBlurBg() {
        ValueAnimator valueAnimator;
        wl wlVar = this.loadingTipWidget;
        ValueAnimator valueAnimator2 = wlVar.f113534c;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = wlVar.f113534c) != null) {
            valueAnimator.end();
        }
        wlVar.f113535d.setElevation(wlVar.f113532a.getContext().getResources().getDimensionPixelSize(R.dimen.a3z));
        wlVar.f113538g.setVisibility(8);
        wlVar.f113540i.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView = wlVar.f113542k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        wl.d(wlVar, false, 1, null);
    }

    public void showBlurBgWithTimeCount(String username, String tip) {
        ValueAnimator valueAnimator;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(tip, "tip");
        wl wlVar = this.loadingTipWidget;
        wlVar.getClass();
        ValueAnimator valueAnimator2 = wlVar.f113534c;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = wlVar.f113534c) != null) {
            valueAnimator.end();
        }
        wlVar.f113545n.setVisibility(0);
        wlVar.b(username, true);
        ViewGroup viewGroup = wlVar.f113532a;
        float dimensionPixelSize = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.a3z);
        ImageView imageView = wlVar.f113535d;
        imageView.setElevation(dimensionPixelSize);
        imageView.setForeground(viewGroup.getContext().getResources().getDrawable(R.color.UN_BW_0_Alpha_0_3));
        View view = wlVar.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showBlurBgWithTimeCount", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showBlurBgWithTimeCount", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wlVar.f113537f.setVisibility(8);
        TextView textView = wlVar.f113538g;
        textView.setVisibility(0);
        wlVar.f113540i.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView2 = wlVar.f113542k;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        textView.setText(tip);
        wlVar.e();
        viewGroup.requestLayout();
        if (md2.k4.f304092a.A1()) {
            wlVar.a();
        }
    }

    public final void showCenterCustomizeToast(String msg, int i16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        ah0.v.V(new b0(this, msg, i16));
    }

    public final void showDebugToast(String content) {
        kotlin.jvm.internal.o.g(content, "content");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public final void showProgress() {
        wl wlVar = this.loadingTipWidget;
        wlVar.f113545n.setVisibility(0);
        ViewGroup viewGroup = wlVar.f113532a;
        wlVar.f113535d.setElevation(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.a3y));
        View view = wlVar.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wlVar.f113537f.setVisibility(8);
        wlVar.f113538g.setVisibility(8);
        wlVar.f113540i.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView = wlVar.f113542k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        wl.d(wlVar, false, 1, null);
        viewGroup.requestLayout();
    }

    public final void showProgressWithBlurBg(String str) {
        wl wlVar = this.loadingTipWidget;
        wlVar.f113545n.setVisibility(0);
        ViewGroup viewGroup = wlVar.f113532a;
        wlVar.f113535d.setElevation(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.a3z));
        View view = wlVar.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showProgressWithBlurBg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showProgressWithBlurBg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wlVar.f113537f.setVisibility(8);
        wlVar.f113538g.setVisibility(8);
        wlVar.f113540i.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView = wlVar.f113542k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        wl.d(wlVar, false, 1, null);
        viewGroup.requestLayout();
    }

    public final void showProgressWithTips(String tips) {
        kotlin.jvm.internal.o.g(tips, "tips");
        wl wlVar = this.loadingTipWidget;
        wlVar.getClass();
        wlVar.f113545n.setVisibility(0);
        ViewGroup viewGroup = wlVar.f113532a;
        wlVar.f113535d.setElevation(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.a3y));
        View view = wlVar.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showProgressWithTips", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showProgressWithTips", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = wlVar.f113537f;
        textView.setVisibility(0);
        textView.setText(tips);
        wlVar.f113538g.setVisibility(8);
        wlVar.f113540i.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView2 = wlVar.f113542k;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        wl.d(wlVar, false, 1, null);
        viewGroup.requestLayout();
    }

    public final void showTipWithBlurBg(String str, String tip) {
        ValueAnimator valueAnimator;
        kotlin.jvm.internal.o.g(tip, "tip");
        wl wlVar = this.loadingTipWidget;
        wlVar.getClass();
        ValueAnimator valueAnimator2 = wlVar.f113534c;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = wlVar.f113534c) != null) {
            valueAnimator.end();
        }
        wlVar.f113545n.setVisibility(0);
        wlVar.b(str, true);
        ViewGroup viewGroup = wlVar.f113532a;
        wlVar.f113535d.setElevation(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.a3z));
        View view = wlVar.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showTipWithBlurBg", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showTipWithBlurBg", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wlVar.f113537f.setVisibility(8);
        wlVar.f113541j.setVisibility(8);
        TextView textView = wlVar.f113542k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = wlVar.f113538g;
        textView2.setVisibility(0);
        textView2.setText(tip);
        wlVar.f113540i.setVisibility(8);
        wl.d(wlVar, false, 1, null);
        viewGroup.requestLayout();
    }

    public void showTipWithBlurBgAction(String username, String tip, String actionTxt, di5.a aVar) {
        tb2.e buContext;
        ValueAnimator valueAnimator;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(tip, "tip");
        kotlin.jvm.internal.o.g(actionTxt, "actionTxt");
        wl wlVar = this.loadingTipWidget;
        wlVar.getClass();
        ValueAnimator valueAnimator2 = wlVar.f113534c;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = wlVar.f113534c) != null) {
            valueAnimator.end();
        }
        ViewGroup viewGroup = wlVar.f113545n;
        viewGroup.setVisibility(0);
        wlVar.b(username, true);
        ViewGroup viewGroup2 = wlVar.f113532a;
        wlVar.f113535d.setElevation(viewGroup2.getContext().getResources().getDimensionPixelSize(R.dimen.a3z));
        View view = wlVar.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showTipWithBlurBgAction", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "showTipWithBlurBgAction", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wlVar.f113537f.setVisibility(8);
        TextView textView = wlVar.f113538g;
        textView.setVisibility(0);
        textView.setText(tip);
        wlVar.f113541j.setVisibility(8);
        TextView textView2 = wlVar.f113542k;
        if (textView2 != null) {
            textView2.setOnClickListener(new rl(aVar));
        }
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (textView2 != null) {
            textView2.setText(actionTxt);
        }
        wlVar.e();
        wlVar.f113540i.setVisibility(8);
        viewGroup.setClickable(false);
        viewGroup2.requestLayout();
        k0 k0Var = qb2.nc.f334687d;
        if ((k0Var == null || (buContext = k0Var.getBuContext()) == null || !md2.k4.f304092a.D1(buContext)) ? false : true) {
            viewGroup.setBackground(null);
        }
    }

    public final void showVerificationLayerInfo(String title, String str, String str2, boolean z16, boolean z17, di5.l lVar) {
        ValueAnimator valueAnimator;
        kotlin.jvm.internal.o.g(title, "title");
        wl wlVar = this.loadingTipWidget;
        wlVar.getClass();
        ValueAnimator valueAnimator2 = wlVar.f113534c;
        boolean z18 = true;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = wlVar.f113534c) != null) {
            valueAnimator.end();
        }
        ViewGroup viewGroup = wlVar.f113545n;
        viewGroup.setVisibility(0);
        wlVar.c();
        ImageView imageView = wlVar.f113535d;
        ViewGroup viewGroup2 = wlVar.f113532a;
        if (z17) {
            wlVar.b(null, true);
            imageView.setElevation(viewGroup2.getContext().getResources().getDimensionPixelSize(R.dimen.a3z));
        } else {
            imageView.setElevation(viewGroup2.getContext().getResources().getDimensionPixelSize(R.dimen.a3y));
        }
        TextView textView = wlVar.f113538g;
        textView.setVisibility(0);
        textView.setText(title);
        boolean z19 = str == null || str.length() == 0;
        TextView textView2 = wlVar.f113540i;
        if (z19) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str);
        }
        wl.d(wlVar, false, 1, null);
        if (str2 != null && str2.length() != 0) {
            z18 = false;
        }
        TextView textView3 = wlVar.f113542k;
        if (!z18) {
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setText(str2);
            }
        } else if (textView3 != null) {
            textView3.setVisibility(8);
        }
        if (lVar != null && textView3 != null) {
            textView3.setOnClickListener(new sl(lVar));
        }
        if (z16) {
            viewGroup.setOnClickListener(tl.f113220d);
        } else {
            viewGroup.setClickable(false);
        }
        viewGroup2.requestLayout();
        if (md2.k4.f304092a.A1()) {
            wlVar.a();
        }
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void start() {
        super.start();
        ((zd2.v0) business(zd2.v0.class)).E1 = true;
        ((zd2.v0) business(zd2.v0.class)).F1 = false;
        ((zd2.v0) business(zd2.v0.class)).J5(false);
        ((zd2.v0) business(zd2.v0.class)).T4 = false;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        ah0.v.V(new g0(this, status, bundle));
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void stop() {
        super.stop();
        ah0.v.J(null, h0.f109982d);
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void unMount() {
        d72.y yVar = d72.y.f208552a;
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        yVar.i(liveRoomControllerStore, new d72.x(liveRoomControllerStore, this));
        super.unMount();
        this.lifeCycleRegistry.i(androidx.lifecycle.n.DESTROYED);
        xi0.k.f423962a = null;
        rg0.j1.n().d(this.onNetworkChange);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "unMount " + getBuContext(), null);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.alertDialog;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        wl wlVar = this.loadingTipWidget;
        com.tencent.mm.sdk.platformtools.e4 e4Var = wlVar.f113548q;
        if (e4Var != null) {
            e4Var.d();
        }
        ViewGroup viewGroup = wlVar.f113545n;
        viewGroup.setVisibility(8);
        viewGroup.setBackgroundColor(Color.parseColor("#99000000"));
        ImageView imageView = wlVar.f113535d;
        FinderLiveCustomBgImageView finderLiveCustomBgImageView = imageView instanceof FinderLiveCustomBgImageView ? (FinderLiveCustomBgImageView) imageView : null;
        if (finderLiveCustomBgImageView != null) {
            finderLiveCustomBgImageView.setOnDrawableChangedListener(null);
        }
        release();
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f334793h.post(new qb2.i9(false, p9Var));
        ValueAnimator valueAnimator = this.pluginAlphaModifyAnim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public <T extends com.tencent.mm.plugin.finder.live.plugin.i> void unregisterPlugin(Class<T> modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        synchronized (getPluginList()) {
            CopyOnWriteArrayList<aj0.a> pluginList = getPluginList();
            com.tencent.mm.plugin.finder.live.plugin.i iVar = null;
            if (!(!pluginList.isEmpty())) {
                pluginList = null;
            }
            if (pluginList != null) {
                Iterator<T> it = pluginList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    aj0.a aVar = (aj0.a) it.next();
                    if (modelClass.isInstance(aVar)) {
                        iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                        break;
                    }
                }
            }
            getPluginList().remove(iVar);
        }
    }

    public final void updateLayerShowInfo(cr1 layerShowInfo, boolean z16) {
        kotlin.jvm.internal.o.g(layerShowInfo, "layerShowInfo");
        ((zd2.v0) business(zd2.v0.class)).V6(layerShowInfo, z16, new i0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateVerificationButtonState(java.lang.CharSequence r4, boolean r5) {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.live.widget.wl r0 = r3.loadingTipWidget
            r1 = 0
            if (r4 == 0) goto L11
            r0.getClass()
            int r2 = r4.length()
            if (r2 != 0) goto Lf
            goto L11
        Lf:
            r2 = r1
            goto L12
        L11:
            r2 = 1
        L12:
            android.widget.TextView r0 = r0.f113542k
            if (r2 == 0) goto L1f
            if (r0 != 0) goto L19
            goto L31
        L19:
            r4 = 8
            r0.setVisibility(r4)
            goto L31
        L1f:
            if (r0 != 0) goto L22
            goto L25
        L22:
            r0.setVisibility(r1)
        L25:
            if (r0 != 0) goto L28
            goto L2b
        L28:
            r0.setText(r4)
        L2b:
            if (r0 != 0) goto L2e
            goto L31
        L2e:
            r0.setEnabled(r5)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.k0.updateVerificationButtonState(java.lang.CharSequence, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateVerificationCountDownTip(java.lang.CharSequence r4) {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.live.widget.wl r0 = r3.loadingTipWidget
            r1 = 0
            if (r4 == 0) goto L11
            r0.getClass()
            int r2 = r4.length()
            if (r2 != 0) goto Lf
            goto L11
        Lf:
            r2 = r1
            goto L12
        L11:
            r2 = 1
        L12:
            android.widget.TextView r0 = r0.f113541j
            if (r2 == 0) goto L1c
            r4 = 8
            r0.setVisibility(r4)
            goto L22
        L1c:
            r0.setVisibility(r1)
            r0.setText(r4)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.k0.updateVerificationCountDownTip(java.lang.CharSequence):void");
    }

    public void x() {
        finish();
    }
}
