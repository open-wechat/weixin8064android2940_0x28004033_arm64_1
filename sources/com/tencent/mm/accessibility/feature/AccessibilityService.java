package com.tencent.mm.accessibility.feature;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import bv4.n0;
import bv4.w;
import com.tencent.mm.accessibility.core.AccEvilServiceReporter;
import com.tencent.mm.accessibility.core.AccEvilTextChangeReporter;
import com.tencent.mm.accessibility.core.AccFakeInfoInstantReporter;
import com.tencent.mm.accessibility.core.AccInjectionInterceptReporter;
import com.tencent.mm.accessibility.core.AccInterceptActionReporter;
import com.tencent.mm.accessibility.core.AccReporter;
import com.tencent.mm.accessibility.core.AccServiceInfoReporter;
import com.tencent.mm.accessibility.core.AccTouchTimeReporter;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.booter.s;
import com.tencent.mm.repairer.config.global.RepairerConfigAccbilityDisableClick;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import cv4.b;
import h4.c;
import h4.d;
import iw1.d0;
import iw1.e0;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oy1.e;
import rd5.t0;
import rd5.u0;
import v55.y;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007\u00a2\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0014J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016R(\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/accessibility/feature/AccessibilityService;", "Lbv4/w;", "Lcom/tencent/mm/accessibility/feature/IAccessibilityService;", "", "value", "Loh5/f0;", "setIsTouchExplorationEnable", "enable", "onTouchExEnableChange", "Landroid/content/Context;", "context", "onCreate", "notifyReport", "onAccountInitialized", "onAccountReleased", "triggerOnCreate", "onPerformAccAction", "onClearNodeInfo", "onFakeNodeInfo", "onScreenShotDisable", "onEvilTextChange", "onInitNodeInfo", "needInterceptAccAction", "onInjectionIntercept", "Ljava/util/concurrent/Future;", "lastChangeTouchExFuture", "Ljava/util/concurrent/Future;", "getLastChangeTouchExFuture", "()Ljava/util/concurrent/Future;", "setLastChangeTouchExFuture", "(Ljava/util/concurrent/Future;)V", "<init>", "()V", "Companion", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
@b
/* loaded from: classes6.dex */
public final class AccessibilityService extends w implements IAccessibilityService {
    public static final String TAG = "MicroMsg.Acc.AccessibilityService";
    private Future<?> lastChangeTouchExFuture;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Loh5/f0;", "onTouchExplorationStateChanged", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.feature.AccessibilityService$onCreate$1 */
    public static final class AnonymousClass1 implements d {
        public AnonymousClass1() {
        }

        @Override // h4.d
        public final void onTouchExplorationStateChanged(boolean z16) {
            AccessibilityService.this.onTouchExEnableChange(z16);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.feature.AccessibilityService$onTouchExEnableChange$1 */
    public static final class RunnableC01311 implements Runnable {
        final /* synthetic */ long $delayTime;
        final /* synthetic */ boolean $enable;

        public RunnableC01311(boolean z16, long j16) {
            z = z16;
            j = j16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object systemService = a3.f181960a.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager == null) {
                return;
            }
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            AccessibilityService.this.setIsTouchExplorationEnable(zIsTouchExplorationEnabled);
            m2.j(AccessibilityService.TAG, "onTouchExEnableChange uiDelay: before:" + z + " curEnable:" + zIsTouchExplorationEnabled + " delayTime:" + j, null);
            AccessibilityService.this.setLastChangeTouchExFuture(null);
        }
    }

    public final void onTouchExEnableChange(boolean z16) {
        long touchExDelayConfirmTimeMs = ((IAccExptService) n0.c(IAccExptService.class)).getTouchExDelayConfirmTimeMs();
        m2.j(TAG, "onTouchExEnableChange: " + z16 + " delayTime:" + touchExDelayConfirmTimeMs, null);
        Future<?> future = this.lastChangeTouchExFuture;
        if ((future == null || future.isDone()) ? false : true) {
            Future<?> future2 = this.lastChangeTouchExFuture;
            if (future2 != null) {
                future2.cancel(false);
            }
            this.lastChangeTouchExFuture = null;
        }
        if (touchExDelayConfirmTimeMs == 0) {
            setIsTouchExplorationEnable(z16);
            return;
        }
        if (!z16) {
            setIsTouchExplorationEnable(z16);
            return;
        }
        u0 u0Var = t0.f344539d;
        RunnableC01311 runnableC01311 = new Runnable() { // from class: com.tencent.mm.accessibility.feature.AccessibilityService.onTouchExEnableChange.1
            final /* synthetic */ long $delayTime;
            final /* synthetic */ boolean $enable;

            public RunnableC01311(boolean z162, long touchExDelayConfirmTimeMs2) {
                z = z162;
                j = touchExDelayConfirmTimeMs2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object systemService = a3.f181960a.getSystemService("accessibility");
                AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                if (accessibilityManager == null) {
                    return;
                }
                boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
                AccessibilityService.this.setIsTouchExplorationEnable(zIsTouchExplorationEnabled);
                m2.j(AccessibilityService.TAG, "onTouchExEnableChange uiDelay: before:" + z + " curEnable:" + zIsTouchExplorationEnabled + " delayTime:" + j, null);
                AccessibilityService.this.setLastChangeTouchExFuture(null);
            }
        };
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.lastChangeTouchExFuture = t0Var.z(runnableC01311, touchExDelayConfirmTimeMs2, false);
    }

    public final void setIsTouchExplorationEnable(boolean z16) {
        AccUtil.INSTANCE.setTouchExplorationEnable(z16);
        notifyReport(z16);
    }

    public final Future<?> getLastChangeTouchExFuture() {
        return this.lastChangeTouchExFuture;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void needInterceptAccAction() {
        AccInterceptActionReporter.INSTANCE.tryReportInterceptInfo();
    }

    public final void notifyReport(boolean z16) {
        if (z16) {
            AccReporter accReporter = AccReporter.INSTANCE;
            accReporter.reportTouchExplorationEnable();
            accReporter.reportAppTypeIfNeed();
            AccServiceInfoReporter.INSTANCE.tryReportAccessibilityServiceInfo();
        }
        AccTouchTimeReporter.INSTANCE.onNotifyChange(z16);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        o.g(context, "context");
        AccUtil accUtil = AccUtil.INSTANCE;
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_autoaccessibility_globle_disable, 0);
        m2.j(TAG, "isGlobalDisableAcc = " + iSa, null);
        accUtil.setGlobalDisableAcc(iSa == 1);
        if (!accUtil.isEnableAccEnableForced()) {
            int iYa = ((e) ((e0) n0.c(e0.class))).ya(d0.clicfg_autoaccessibility_force_enable, y.RepairerConfig_AutoAccessibility_AccForcedEnable_Int, 0);
            m2.j(TAG, "isEnableAccEnableForced = " + iYa, null);
            accUtil.setEnableAccEnableForced(iYa == 1);
        }
        int iYa2 = ((e) ((e0) n0.c(e0.class))).ya(d0.clicfg_accessibility_expand_enable, y.RepairerConfig_AutoAccessibility_ExpandEnable_Int, 1);
        m2.j(TAG, "isEnableExpand = " + iYa2, null);
        accUtil.setEnableExpand(iYa2 == 1);
        if (v9.f182560b) {
            accUtil.setEnableExpand(false);
            m2.j(TAG, "[isMonkeyEnv] isEnableExpand = false", null);
        }
        accUtil.setDisableAccClick(((e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigAccbilityDisableClick()) == 1);
        ((IAccExptService) n0.c(IAccExptService.class)).initAccConfig();
        AccReporter.INSTANCE.initListener();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        AccReporter.INSTANCE.releaseListener();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onClearNodeInfo() {
        AccServiceInfoReporter.INSTANCE.markAccServiceHasClearInfo();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        o.g(context, "context");
        Object systemService = a3.f181960a.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return;
        }
        setIsTouchExplorationEnable(accessibilityManager.isTouchExplorationEnabled());
        c.a(accessibilityManager, new d() { // from class: com.tencent.mm.accessibility.feature.AccessibilityService.onCreate.1
            public AnonymousClass1() {
            }

            @Override // h4.d
            public final void onTouchExplorationStateChanged(boolean z16) {
                AccessibilityService.this.onTouchExEnableChange(z16);
            }
        });
        if (vs4.c.a()) {
            AccUtil accUtil = AccUtil.INSTANCE;
            Boolean boolA = s.b(context).a(".com.tencent.mm.debug.enableacc");
            accUtil.setEnableAccEnableForced(boolA == null ? false : boolA.booleanValue());
        }
        AccServiceInfoReporter accServiceInfoReporter = AccServiceInfoReporter.INSTANCE;
        accServiceInfoReporter.initListener();
        accServiceInfoReporter.tryReportAccessibilityServiceInfo();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onEvilTextChange() {
        AccEvilTextChangeReporter.INSTANCE.tryReport();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onFakeNodeInfo() {
        AccServiceInfoReporter.INSTANCE.markAccServiceHasFakeInfo();
        AccFakeInfoInstantReporter.INSTANCE.tryReport();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onInitNodeInfo() {
        AccServiceInfoReporter.INSTANCE.makeAccServiceHasInitInfo();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onInjectionIntercept() {
        AccInjectionInterceptReporter.INSTANCE.tryReport();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onPerformAccAction() {
        AccServiceInfoReporter.INSTANCE.markAccServicePerformAction();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void onScreenShotDisable() {
        AccEvilServiceReporter.INSTANCE.tryReport();
    }

    public final void setLastChangeTouchExFuture(Future<?> future) {
        this.lastChangeTouchExFuture = future;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccessibilityService
    public void triggerOnCreate() {
    }
}
