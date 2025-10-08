package com.tencent.mm.live.core.core.player;

import android.app.Activity;
import android.app.ActivityManager;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.live.core.mini.LiveForegroundService;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.plugin.finder.detector.api.detect.FinderEventDetector;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import qh0.g;
import sb5.d;
import sb5.f;
import sb5.l;
import ub5.a;
import wk5.i0;
import x52.nl;
import xh0.d0;
import xh0.t;
import xh0.w;
import xh0.y;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/live/core/core/player/FinderPageExitPlayerDetector;", "Lcom/tencent/plugin/finder/detector/api/detect/FinderEventDetector;", "Lxh0/w;", "<init>", "()V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class FinderPageExitPlayerDetector extends FinderEventDetector<w> {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct r8, sb5.f r9, ub5.a r10) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector.a(com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct, sb5.f, ub5.a):void");
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public String g() {
        return "FinderPageExitPlayerDetector";
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public long h() {
        return 2L;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public Map i(String detectorSource) throws SecurityException {
        String str;
        boolean zIsStopped;
        boolean zA;
        boolean z16;
        o.g(detectorSource, "detectorSource");
        ConcurrentHashMap concurrentHashMap = this.f201843d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            View viewS = s((f) entry.getValue());
            Activity activityF = f(viewS);
            d dVar = ((t) ((w) ((f) entry.getValue()).f354649a)).f423677f;
            l lVar = dVar != null ? dVar.f354646h : null;
            String str2 = this.f201844e;
            if (lVar != null) {
                zA = lVar.a();
            } else {
                if (activityF != null) {
                    zIsStopped = activityF instanceof MMActivity ? ((MMActivity) activityF).isStopped() : activityF.isDestroyed();
                } else {
                    d dVar2 = ((t) ((w) ((f) entry.getValue()).f354649a)).f423677f;
                    if (dVar2 == null || (str = dVar2.f354643e) == null) {
                        str = "";
                    }
                    StringBuilder sb6 = new StringBuilder("checkBindActivityDestroyed activityKey: ");
                    sb6.append(str);
                    sb6.append(" Sets: ");
                    HashSet hashSet = tb5.f.f363404b;
                    sb6.append(hashSet);
                    m2.j(str2, sb6.toString(), null);
                    zIsStopped = !hashSet.contains(str);
                }
                zA = !zIsStopped;
            }
            d dVar3 = ((t) ((w) ((f) entry.getValue()).f354649a)).f423677f;
            View view = dVar3 != null ? dVar3.f354640b : null;
            Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
                o.f(runningServices, "getRunningServices(...)");
                Iterator<T> it = runningServices.iterator();
                while (it.hasNext()) {
                    if (o.b(((ActivityManager.RunningServiceInfo) it.next()).service.getClassName(), LiveForegroundService.class.getName())) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            } else {
                z16 = false;
            }
            StringBuilder sb7 = new StringBuilder("getLeaks eventName: ");
            sb7.append(((f) entry.getValue()).b());
            sb7.append(" detectorSource: ");
            sb7.append(detectorSource);
            sb7.append(" playerView: ");
            sb7.append(viewS);
            sb7.append(" pageContext: ");
            sb7.append(activityF);
            sb7.append(" hasCode: ");
            sb7.append(activityF != null ? Integer.valueOf(activityF.hashCode()) : null);
            sb7.append(" isActive: ");
            sb7.append(zA);
            sb7.append(" miniWindowView: ");
            sb7.append(view);
            sb7.append(" detectorLifeCycle: ");
            sb7.append(lVar);
            sb7.append(" hadForeService: ");
            sb7.append(z16);
            m2.j(str2, sb7.toString(), null);
            if ((zA || r(viewS) || r(view) || z16) ? false : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public int j() {
        return 4;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public String k(f event, a detectParams) throws JSONException {
        o.g(event, "event");
        o.g(detectParams, "detectParams");
        View viewS = s(event);
        Activity activityF = f(viewS);
        Object obj = event.f354649a;
        d dVar = ((t) ((w) obj)).f423677f;
        View view = dVar != null ? dVar.f354640b : null;
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("player", obj);
        jSONObject.put("isMute", Boolean.valueOf(((t) ((w) obj)).f423680i));
        Object obj2 = viewS;
        if (viewS == null) {
            obj2 = "null";
        }
        jSONObject.put("playerView", obj2);
        jSONObject.put("detectorSource", detectParams.f372007a);
        jSONObject.put("activityContext", activityF != null ? activityF : "null");
        jSONObject.put("exptId", pInt.value);
        jSONObject.put("groupId", pInt2.value);
        jSONObject.put("isDestroyed", activityF != null ? activityF.isDestroyed() : true);
        jSONObject.put("traceDump", detectParams.f372008b);
        if (view != null) {
            View rootView = view.getRootView();
            Object layoutParams = rootView != null ? rootView.getLayoutParams() : null;
            WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
            boolean z16 = (layoutParams2 != null ? layoutParams2.type : 0) > 99;
            boolean z17 = view.isAttachedToWindow() && view.isShown();
            jSONObject.put("windowType", z16);
            jSONObject.put("isAttachShow", z17);
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public void l(f event) {
        o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("handleRecover isPlaying: ");
        Object obj = event.f354649a;
        sb6.append(((t) ((w) obj)).u());
        m2.j(this.f201844e, sb6.toString(), null);
        if (((t) ((w) obj)).u()) {
            w.s((w) obj, true, false, false, 6, null);
        }
        ((t) ((w) obj)).x();
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public boolean m() {
        g gVar = g.f336979a;
        if (g.f336980b != null) {
            return ((Number) ((o32.g) ((n) nl.f420499m0).getValue()).p()).intValue() == 1;
        }
        return false;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public void o(Map leaks) {
        o.g(leaks, "leaks");
        Iterator it = leaks.entrySet().iterator();
        while (it.hasNext()) {
            y yVar = ((t) ((w) ((f) ((Map.Entry) it.next()).getValue()).f354649a)).k().f423627w;
            Map map = d0.K;
            synchronized (map) {
                if (!map.containsKey(yVar) || map.get(yVar) == null) {
                    map.put(yVar, 1);
                } else {
                    Integer num = (Integer) map.get(yVar);
                    map.put(yVar, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
        }
        d0.H.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    @Override // com.tencent.plugin.finder.detector.api.detect.FinderEventDetector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean r(android.view.View r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto Lb8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isFloatMode view: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r2 = " it.rootView = "
            r1.append(r2)
            android.view.View r2 = r9.getRootView()
            r1.append(r2)
            java.lang.String r2 = " layoutParams: "
            r1.append(r2)
            android.view.View r2 = r9.getRootView()
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r8.f201844e
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            android.view.View r1 = r9.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r4 = r1 instanceof android.view.WindowManager.LayoutParams
            if (r4 == 0) goto L42
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
            goto L43
        L42:
            r1 = r3
        L43:
            if (r1 == 0) goto Lb8
            qh0.g r4 = qh0.g.f336979a
            sh0.g r4 = qh0.g.f336980b
            r5 = 1
            if (r4 == 0) goto L69
            oh5.g r4 = x52.nl.N4
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            o32.g r4 = (o32.g) r4
            java.lang.Object r4 = r4.p()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 != r5) goto L64
            r4 = r5
            goto L65
        L64:
            r4 = r0
        L65:
            if (r4 != r5) goto L69
            r4 = r5
            goto L6a
        L69:
            r4 = r0
        L6a:
            if (r4 == 0) goto L7b
            boolean r4 = r9.isAttachedToWindow()
            if (r4 == 0) goto L79
            boolean r4 = r9.isShown()
            if (r4 == 0) goto L79
            goto L7b
        L79:
            r4 = r0
            goto L7c
        L7b:
            r4 = r5
        L7c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "isFloatMode type = "
            r6.<init>(r7)
            int r7 = r1.type
            r6.append(r7)
            java.lang.String r7 = " isShown: "
            r6.append(r7)
            boolean r7 = r9.isShown()
            r6.append(r7)
            java.lang.String r7 = " isAttachedToWindow: "
            r6.append(r7)
            boolean r9 = r9.isAttachedToWindow()
            r6.append(r9)
            java.lang.String r9 = " floatOtherCheck: "
            r6.append(r9)
            r6.append(r4)
            java.lang.String r9 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r3)
            int r9 = r1.type
            r1 = 99
            if (r9 <= r1) goto Lb8
            if (r4 == 0) goto Lb8
            return r5
        Lb8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector.r(android.view.View):boolean");
    }

    public final View s(f fVar) {
        TXCloudVideoView tXCloudVideoViewL = ((t) ((w) fVar.f354649a)).l();
        if (tXCloudVideoViewL == null) {
            return null;
        }
        SurfaceView f64624g = tXCloudVideoViewL.getF64624g();
        return f64624g != null ? f64624g : tXCloudVideoViewL.getVideoView();
    }
}
