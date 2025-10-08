package com.tencent.mm.plugin.finder.detector;

import android.app.Activity;
import android.view.View;
import b42.a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.plugin.finder.detector.api.detect.FinderEventDetector;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import sb5.d;
import sb5.f;
import sb5.k;
import wk5.i0;
import x52.nl;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/detector/FinderMMPlayerDetector;", "Lcom/tencent/plugin/finder/detector/api/detect/FinderEventDetector;", "Lb42/a;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderMMPlayerDetector extends FinderEventDetector<a> {
    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public String g() {
        return "MMPlayerDetector";
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public long h() {
        return 0L;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public Map i(String detectorSource) {
        o.g(detectorSource, "detectorSource");
        ConcurrentHashMap concurrentHashMap = this.f201843d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            View playerView = ((a) ((f) entry.getValue()).f354649a).getPlayerView();
            Activity activityF = f(playerView);
            k eventDetectorAdapter = ((a) ((f) entry.getValue()).f354649a).getEventDetectorAdapter();
            View view = eventDetectorAdapter != null ? ((d) eventDetectorAdapter).f354640b : null;
            boolean zIsDestroyed = activityF != null ? activityF.isDestroyed() : true;
            StringBuilder sb6 = new StringBuilder("getLeaks eventName: ");
            sb6.append(((f) entry.getValue()).b());
            sb6.append(" detectorSource: ");
            sb6.append(detectorSource);
            sb6.append(" playerView: ");
            sb6.append(playerView);
            sb6.append(" pageContext: ");
            sb6.append(activityF);
            sb6.append(" hasCode: ");
            sb6.append(activityF != null ? Integer.valueOf(activityF.hashCode()) : null);
            sb6.append(" isActivityDestroyed: ");
            sb6.append(zIsDestroyed);
            sb6.append(" miniWindowView: ");
            sb6.append(view);
            m2.j(this.f201844e, sb6.toString(), null);
            if ((!zIsDestroyed || r(playerView) || r(view)) ? false : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public int j() {
        return 5;
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public String k(f event, ub5.a detectParams) throws JSONException {
        o.g(event, "event");
        o.g(detectParams, "detectParams");
        Object obj = event.f354649a;
        View playerView = ((a) obj).getPlayerView();
        Activity activityF = f(playerView);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("player", obj);
        jSONObject.put("isMute", Boolean.valueOf(((a) obj).isMute()));
        Object obj2 = playerView;
        if (playerView == null) {
            obj2 = "null";
        }
        jSONObject.put("playerView", obj2);
        jSONObject.put("activityContext", activityF != null ? activityF : "null");
        jSONObject.put("detectorSource", detectParams.f372007a);
        jSONObject.put("isDestroyed", activityF != null ? activityF.isDestroyed() : true);
        jSONObject.put("traceDump", detectParams.f372008b);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public void l(f event) {
        o.g(event, "event");
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public boolean m() {
        nl nlVar = nl.f420402a;
        return ((Number) ((g) ((n) nl.f420507n0).getValue()).p()).intValue() == 1;
    }
}
