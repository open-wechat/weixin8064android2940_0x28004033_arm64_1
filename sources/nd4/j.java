package nd4;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import org.json.JSONException;
import org.json.JSONObject;
import yg.o2;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f310432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o2 o2Var) {
        super(1);
        this.f310432d = o2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        o2 o2Var = this.f310432d;
        subJson.put("currCount", ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436475b).f33976i);
        subJson.put("deadCount", ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33977j.f436550a.size());
        return oh5.f0.f319900a;
    }
}
