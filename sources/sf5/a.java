package sf5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final b f355724a;

    /* renamed from: b, reason: collision with root package name */
    public final int f355725b;

    public a(b bVar, int i16) {
        this.f355724a = bVar;
        this.f355725b = i16;
    }

    public Map a() {
        HashMap map = new HashMap();
        b bVar = this.f355724a;
        String flutterViewId = bVar.getFlutterViewId();
        String flutterViewName = bVar.getFlutterViewName();
        Map flutterViewParams = bVar.getFlutterViewParams();
        map.put("activityId", flutterViewId);
        map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, flutterViewName);
        map.put("params", flutterViewParams);
        return map;
    }
}
