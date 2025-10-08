package r75;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class x0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f343092d;

    /* renamed from: e, reason: collision with root package name */
    public final String f343093e;

    public x0(String taskId, int i16, String activityName) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(activityName, "activityName");
        this.f343092d = i16;
        this.f343093e = activityName;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = e1.f343025b.entrySet().iterator();
        while (it.hasNext()) {
            if (wk5.i0.x((String) ((Map.Entry) it.next()).getKey(), String.valueOf(this.f343092d), false, 2, null)) {
                it.remove();
            }
        }
        h0 h0Var = (h0) q0.f343072j.get(this.f343093e);
        if (h0Var != null) {
            new z0(h0Var.f343038a).a();
        }
        return oh5.f0.f319900a;
    }
}
