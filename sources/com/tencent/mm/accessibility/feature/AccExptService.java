package com.tencent.mm.accessibility.feature;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import bv4.w;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import cv4.b;
import ie0.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.f0;
import ph5.d0;
import ph5.p0;
import ph5.z;
import qy1.d;
import rd5.t0;
import rg0.j1;
import wk5.i0;
import wk5.n0;
import wt4.e;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b=\u0010>J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\b\u0010 \u001a\u00020\nH\u0016J\b\u0010!\u001a\u00020\nH\u0016J\b\u0010\"\u001a\u00020\nH\u0016J\b\u0010#\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020$H\u0016J\b\u0010&\u001a\u00020\nH\u0016J\u0016\u0010(\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020'0\bH\u0016J\b\u0010)\u001a\u00020\nH\u0016J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u001bH\u0016R\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001e\u0010+R\u0016\u0010,\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u0010/R\u0016\u0010\u001f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001f\u0010+R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b2\u00103R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b5\u0010+R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b6\u00103R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u0006078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b8\u00103R\u0016\u00109\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b9\u0010+R\u0016\u0010:\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b:\u0010-R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b;\u0010+R\u0016\u0010<\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b<\u0010-\u00a8\u0006?"}, d2 = {"Lcom/tencent/mm/accessibility/feature/AccExptService;", "Lbv4/w;", "Lcom/tencent/mm/accessibility/feature/IAccExptService;", "Lwt4/e;", "Loh5/f0;", "clearConfig", "", "tag", "", "toCheckList", "", "checkHasServiceInList", "checkNeedModifyTopActivity", "", "factor", "randomPass", "stackTraces", "isEvilTraceStrings", "Landroid/content/Context;", "context", "onCreate", "Lvn4/a;", "msg", "onReceiveStrikeMsg", "hasAccServiceInWhiteList", "hasEvilServiceInEvilList", "initAccConfig", "Landroid/app/Activity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "onActivityCreate", "isWhiteUser", "isForceStrike", "needInterceptAccAction", "needClearNodeInfo", "needUseFakeInfo", "needInterceptEvilTouch", "", "getTouchExDelayConfirmTimeMs", "isEvilTraceNow", "Ljava/lang/StackTraceElement;", "isEvilTraces", "hasEvilConfig", "checkEvilServiceStatus", "Z", "touchExDelayConfirmMs", "J", "interceptEvilTouchFactor", "I", "accInfoStrikeFactor", "accInfoClearFactor", "evilStackList", "Ljava/util/List;", "evilPkgList", "disableScreenshot", "disableScreenshotUIList", "", "whiteServiceList", "lastNeedClearInfo", "lastCheckNeedClearInfoTime", "lastNeedUseFakeInfo", "lastCheckNeedUseFakeInfoTime", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
@b
/* loaded from: classes6.dex */
public final class AccExptService extends w implements IAccExptService, e {
    private int accInfoClearFactor;
    private int accInfoStrikeFactor;
    private boolean disableScreenshot;
    private List<String> disableScreenshotUIList;
    private List<String> evilPkgList;
    private List<String> evilStackList;
    private int interceptEvilTouchFactor;
    private boolean isForceStrike;
    private boolean isWhiteUser;
    private long lastCheckNeedClearInfoTime;
    private long lastCheckNeedUseFakeInfoTime;
    private boolean lastNeedClearInfo;
    private boolean lastNeedUseFakeInfo;
    private long touchExDelayConfirmMs;
    private List<String> whiteServiceList;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.feature.AccExptService$initAccConfig$5 */
    /* loaded from: classes15.dex */
    public static final class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AccExptService.this.checkNeedModifyTopActivity();
        }
    }

    public AccExptService() {
        p0 p0Var = p0.f327427d;
        this.evilStackList = p0Var;
        this.evilPkgList = p0Var;
        this.disableScreenshotUIList = p0Var;
        this.whiteServiceList = AccExptServiceKt.DefaultWhiteServiceList;
    }

    private final boolean checkHasServiceInList(String tag, List<String> toCheckList) {
        Object next;
        Object objM311constructorimpl;
        Object next2;
        Object next3;
        if (toCheckList.isEmpty()) {
            return false;
        }
        Object systemService = a3.f181960a.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        o.d(enabledAccessibilityServiceList);
        Iterator<T> it = enabledAccessibilityServiceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AccessibilityServiceInfo accessibilityServiceInfo = (AccessibilityServiceInfo) next;
            m2.j("MicroMsg.AccExptService", "[" + tag + "]checkHasServiceInList check: pkg:" + accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName + " name:" + accessibilityServiceInfo.getResolveInfo().serviceInfo.name, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : toCheckList) {
                if (!n0.K((String) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it5.next();
                if (n0.A(accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName + '/' + accessibilityServiceInfo.getResolveInfo().serviceInfo.name, (String) next3, false, 2, null)) {
                    break;
                }
            }
            if (next3 != null) {
                break;
            }
        }
        boolean z16 = next != null;
        m2.j("MicroMsg.AccExptService", "[" + tag + "]checkHasServiceInList:" + z16, null);
        if (!z16 && enabledAccessibilityServiceList.isEmpty()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ContentResolver contentResolver = a3.f181960a.getContentResolver();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("enabled_accessibility_services");
                arrayList2.add(contentResolver);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                String str = (String) a.k(obj2, arrayList2.toArray(), "com/tencent/mm/accessibility/feature/AccExptService", "checkHasServiceInList", "(Ljava/lang/String;Ljava/util/List;)Z", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
                if (!(str == null || str.length() == 0)) {
                    TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
                    simpleStringSplitter.setString(str);
                    while (simpleStringSplitter.hasNext()) {
                        String next4 = simpleStringSplitter.next();
                        o.f(next4, "next(...)");
                        if (n0.q0(next4).toString().length() == 0) {
                            break;
                        }
                        m2.j(AccUtil.TAG, '[' + tag + "]Setting: " + next4, null);
                        if (!toCheckList.isEmpty()) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : toCheckList) {
                                if (!n0.K((String) obj3)) {
                                    arrayList3.add(obj3);
                                }
                            }
                            Iterator it6 = arrayList3.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it6.next();
                                if (n0.y(next4, (String) next2, false)) {
                                    break;
                                }
                            }
                            if (next2 != null) {
                                z16 = true;
                            }
                        }
                    }
                }
                objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.n("MicroMsg.AccExptService", thM314exceptionOrNullimpl, "", new Object[0]);
            }
        }
        return z16;
    }

    public final void checkNeedModifyTopActivity() {
        Activity activity;
        m2.j("MicroMsg.AccExptService", "checkNeedModifyTopActivity", null);
        WeakReference weakReferenceK = x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        if (activity == null) {
            return;
        }
        m2.j("MicroMsg.AccExptService", "checkNeedModifyTopActivity: ".concat(activity.getClass().getSimpleName()), null);
        if (this.disableScreenshotUIList.contains(activity.getClass().getSimpleName())) {
            activity.getWindow().setFlags(8192, 8192);
            ((IAccessibilityService) bv4.n0.c(IAccessibilityService.class)).onScreenShotDisable();
        }
    }

    private final void clearConfig() {
        m2.j("MicroMsg.AccExptService", "clearConfig", null);
        this.isWhiteUser = false;
        this.touchExDelayConfirmMs = 0L;
        this.interceptEvilTouchFactor = 0;
        this.accInfoStrikeFactor = 0;
        this.accInfoClearFactor = 0;
        this.isForceStrike = false;
        p0 p0Var = p0.f327427d;
        this.evilStackList = p0Var;
        this.evilPkgList = p0Var;
        this.disableScreenshot = false;
        this.disableScreenshotUIList = p0Var;
    }

    private final boolean isEvilTraceStrings(List<String> stackTraces) {
        Object next;
        Object next2;
        m2.j("MicroMsg.AccExptService", "[isEvilTraceStrings]: stackTraces=[" + ph5.n0.e0(stackTraces, "|", null, null, 0, null, null, 62, null) + ']', null);
        Iterator<T> it = stackTraces.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str = (String) next;
            Iterator<T> it5 = this.evilStackList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                String str2 = (String) next2;
                if ((n0.K(str2) ^ true) && i0.x(str, str2, false, 2, null)) {
                    break;
                }
            }
            if (next2 != null) {
                break;
            }
        }
        boolean z16 = next != null;
        m2.j("MicroMsg.AccExptService", "[isEvilTraceStrings]: return " + z16, null);
        return z16;
    }

    private final boolean randomPass(int factor) {
        return factor >= 100 || hi5.e.f262034d.e(1, 101) <= factor;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void checkEvilServiceStatus(android.app.Activity r20) {
        /*
            r19 = this;
            r0 = r19
            java.lang.String r1 = "context"
            r2 = r20
            kotlin.jvm.internal.o.g(r2, r1)
            java.lang.Class<com.tencent.mm.accessibility.feature.IAccExptService> r1 = com.tencent.mm.accessibility.feature.IAccExptService.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.accessibility.feature.IAccExptService r1 = (com.tencent.mm.accessibility.feature.IAccExptService) r1
            boolean r1 = r1.hasEvilServiceInEvilList()
            r3 = 1
            java.lang.Class<com.tencent.mm.accessibility.feature.IAccessibilityService> r4 = com.tencent.mm.accessibility.feature.IAccessibilityService.class
            r5 = 0
            java.lang.String r6 = "MicroMsg.AccExptService"
            r7 = 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L36
            java.lang.String r1 = "has evil service in evil list, set FLAG_SECURE"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r5)
            bv4.m r1 = bv4.n0.c(r4)
            com.tencent.mm.accessibility.feature.IAccessibilityService r1 = (com.tencent.mm.accessibility.feature.IAccessibilityService) r1
            r1.onScreenShotDisable()
            android.view.Window r1 = r20.getWindow()
            r1.setFlags(r7, r7)
            r1 = r3
            goto L37
        L36:
            r1 = 0
        L37:
            boolean r8 = r0.disableScreenshot
            if (r8 == 0) goto L9d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "disableScreenshot: "
            r8.<init>(r9)
            boolean r9 = r0.disableScreenshot
            r8.append(r9)
            java.lang.String r9 = " cur:"
            r8.append(r9)
            java.lang.Class r9 = r20.getClass()
            java.lang.String r9 = r9.getSimpleName()
            r8.append(r9)
            java.lang.String r9 = " check:"
            r8.append(r9)
            java.util.List<java.lang.String> r10 = r0.disableScreenshotUIList
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 63
            r18 = 0
            java.lang.String r9 = ph5.n0.e0(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r8, r5)
            java.util.List<java.lang.String> r8 = r0.disableScreenshotUIList
            java.lang.Class r9 = r20.getClass()
            java.lang.String r9 = r9.getSimpleName()
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L9d
            java.lang.String r1 = "disableScreenshot!!"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r5)
            bv4.m r1 = bv4.n0.c(r4)
            com.tencent.mm.accessibility.feature.IAccessibilityService r1 = (com.tencent.mm.accessibility.feature.IAccessibilityService) r1
            r1.onScreenShotDisable()
            android.view.Window r1 = r20.getWindow()
            r1.setFlags(r7, r7)
            goto L9e
        L9d:
            r3 = r1
        L9e:
            if (r3 != 0) goto La7
            android.view.Window r1 = r20.getWindow()
            r1.clearFlags(r7)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.accessibility.feature.AccExptService.checkEvilServiceStatus(android.app.Activity):void");
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public long getTouchExDelayConfirmTimeMs() {
        if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
            return 0L;
        }
        return this.touchExDelayConfirmMs;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public boolean hasAccServiceInWhiteList() {
        return checkHasServiceInList("hasAccServiceInWhiteList", this.whiteServiceList);
    }

    @Override // wt4.e
    public boolean hasEvilConfig() {
        return (this.evilStackList.isEmpty() ^ true) && randomPass(this.accInfoStrikeFactor);
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public boolean hasEvilServiceInEvilList() {
        return checkHasServiceInList("hasEvilServiceInEvilList", this.evilPkgList);
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public void initAccConfig() {
        List arrayList;
        List arrayList2;
        m2.j("MicroMsg.AccExptService", "onInitAccConfig", null);
        if (!j1.a()) {
            m2.e("MicroMsg.AccExptService", "onInitAccConfig acc not Ready!", null);
        }
        String strJ = d.g().j("clicfg_acc_white_service_list", "", true, true);
        o.f(strJ, "getMulitExpt(...)");
        List listB0 = n0.b0(strJ, new String[]{";"}, false, 0, 6, null);
        ArrayList<String> arrayList3 = new ArrayList();
        for (Object obj : listB0) {
            if (!n0.K((String) obj)) {
                arrayList3.add(obj);
            }
        }
        for (String str : arrayList3) {
            if (!this.whiteServiceList.contains(str)) {
                this.whiteServiceList.add(str);
            }
        }
        vn4.a configData = AccConfigManager.INSTANCE.getConfigData();
        if (configData == null) {
            m2.e("MicroMsg.AccExptService", "onInitAccConfig err: no data", null);
            clearConfig();
            return;
        }
        this.isWhiteUser = configData.t() == 1;
        this.touchExDelayConfirmMs = configData.y();
        this.accInfoStrikeFactor = configData.m();
        this.accInfoClearFactor = configData.k();
        this.isForceStrike = configData.s() == 1;
        String strU = configData.u();
        List arrayList4 = p0.f327427d;
        if (strU != null) {
            List listB02 = n0.b0(strU, new String[]{";"}, false, 0, 6, null);
            arrayList = new ArrayList();
            for (Object obj2 : listB02) {
                if (!n0.K((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = arrayList4;
        }
        this.evilStackList = arrayList;
        String strP = configData.p();
        if (strP != null) {
            List listB03 = n0.b0(strP, new String[]{";"}, false, 0, 6, null);
            arrayList2 = new ArrayList();
            for (Object obj3 : listB03) {
                if (!n0.K((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
        } else {
            arrayList2 = arrayList4;
        }
        this.evilPkgList = arrayList2;
        this.disableScreenshot = configData.w() == 1;
        String strX = configData.x();
        if (strX != null) {
            List listB04 = n0.b0(strX, new String[]{";"}, false, 0, 6, null);
            arrayList4 = new ArrayList();
            for (Object obj4 : listB04) {
                if (!n0.K((String) obj4)) {
                    arrayList4.add(obj4);
                }
            }
        }
        this.disableScreenshotUIList = arrayList4;
        m2.j("MicroMsg.AccExptService", "onInitAccConfig: stackList:" + ph5.n0.e0(this.evilStackList, ";", null, null, 0, null, null, 62, null) + " whiteServiceList:" + ph5.n0.e0(this.whiteServiceList, ";", null, null, 0, null, null, 62, null) + "} isWhiteUser: " + this.isWhiteUser + " touchExDelayConfirmMs: " + this.touchExDelayConfirmMs + " accInfoStrikeFactor: " + this.accInfoStrikeFactor + " accInfoClearFactor:" + this.accInfoClearFactor + " isForceStrike:" + this.isForceStrike + ' ', null);
        StringBuilder sb6 = new StringBuilder("onInitAccConfig: disableScreenshot: ");
        sb6.append(this.disableScreenshot);
        sb6.append("\ndisableScreenshotUIList: ");
        sb6.append(ph5.n0.e0(this.disableScreenshotUIList, null, null, null, 0, null, null, 63, null));
        m2.j("MicroMsg.AccExptService", sb6.toString(), null);
        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.accessibility.feature.AccExptService.initAccConfig.5
            public AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AccExptService.this.checkNeedModifyTopActivity();
            }
        });
    }

    @Override // wt4.e
    public boolean isEvilTraceNow() {
        if (!hasEvilConfig()) {
            return false;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        o.f(stackTrace, "getStackTrace(...)");
        return isEvilTraces(z.u0(stackTrace));
    }

    @Override // wt4.e
    public boolean isEvilTraces(List<StackTraceElement> stackTraces) {
        o.g(stackTraces, "stackTraces");
        if (!hasEvilConfig()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(d0.q(stackTraces, 10));
        for (StackTraceElement stackTraceElement : stackTraces) {
            arrayList.add(stackTraceElement.getClassName() + '.' + stackTraceElement.getMethodName());
        }
        return isEvilTraceStrings(arrayList);
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    /* renamed from: isForceStrike, reason: from getter */
    public boolean getIsForceStrike() {
        return this.isForceStrike;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    /* renamed from: isWhiteUser, reason: from getter */
    public boolean getIsWhiteUser() {
        return this.isWhiteUser;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public boolean needClearNodeInfo() {
        if (AccUtil.INSTANCE.isAccessibilityEnabled() || this.accInfoClearFactor == 0) {
            return false;
        }
        long jC = kc.c();
        if (jC - this.lastCheckNeedClearInfoTime < 5000) {
            return this.lastNeedClearInfo;
        }
        int iE = hi5.e.f262034d.e(1, 101);
        m2.j("MicroMsg.AccExptService", "needClearNodeInfo: " + iE, null);
        boolean z16 = iE <= this.accInfoClearFactor;
        this.lastCheckNeedClearInfoTime = jC;
        this.lastNeedClearInfo = z16;
        return z16;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public boolean needInterceptAccAction() {
        int i16;
        if (AccUtil.INSTANCE.isAccessibilityEnabled() || (i16 = this.accInfoStrikeFactor) == 0) {
            return false;
        }
        return randomPass(i16);
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public boolean needInterceptEvilTouch() {
        int i16;
        if (AccUtil.INSTANCE.isAccessibilityEnabled() || (i16 = this.interceptEvilTouchFactor) == 0) {
            return false;
        }
        return i16 == 100 || hi5.e.f262034d.e(1, 101) <= this.interceptEvilTouchFactor;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public boolean needUseFakeInfo() {
        if (AccUtil.INSTANCE.isAccessibilityEnabled() || this.accInfoStrikeFactor == 0) {
            return false;
        }
        long jC = kc.c();
        if (this.lastCheckNeedUseFakeInfoTime - jC > 0) {
            this.lastCheckNeedUseFakeInfoTime = 0L;
        }
        if (jC - this.lastCheckNeedUseFakeInfoTime < 5000) {
            return this.lastNeedUseFakeInfo;
        }
        int iE = hi5.e.f262034d.e(1, 101);
        m2.j("MicroMsg.AccExptService", "needUseFakeInfo: " + iE, null);
        boolean z16 = iE <= this.accInfoStrikeFactor;
        this.lastCheckNeedUseFakeInfoTime = jC;
        this.lastNeedUseFakeInfo = z16;
        m2.j("MicroMsg.AccExptService", "needUseFakeInfo: " + z16, null);
        return z16;
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public void onActivityCreate(Activity activity) {
        o.g(activity, "activity");
        m2.j("MicroMsg.AccExptService", "onActivityCreate: " + activity.getClass().getSimpleName() + " disableScreenshot: " + this.disableScreenshot, null);
        if (this.disableScreenshot && this.disableScreenshotUIList.contains(activity.getClass().getSimpleName())) {
            activity.getWindow().setFlags(8192, 8192);
            ((IAccessibilityService) bv4.n0.c(IAccessibilityService.class)).onScreenShotDisable();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        o.g(context, "context");
        super.onCreate(context);
        initAccConfig();
    }

    @Override // com.tencent.mm.accessibility.feature.IAccExptService
    public void onReceiveStrikeMsg(vn4.a msg) {
        o.g(msg, "msg");
        if (AccConfigManager.INSTANCE.onReceiveStrikeMsg(msg)) {
            initAccConfig();
        }
    }
}
