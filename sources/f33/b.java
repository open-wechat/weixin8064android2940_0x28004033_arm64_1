package f33;

import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.h0;
import wk5.n0;

/* loaded from: classes8.dex */
public abstract class b extends b0 implements a {
    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("url");
        if (x8.K0(strOptString)) {
            r().invoke(h(300005, "url is null or nil"));
            return;
        }
        String taskId = getTaskId();
        if (x8.K0(taskId)) {
            r().invoke(h(300004, "taskId is null or nil"));
            return;
        }
        String instanceName = e().f302069a;
        o.g(instanceName, "instanceName");
        String strO0 = n0.o0(instanceName, "-", instanceName);
        if (data.optInt("timeout", ((i5) ((v3) bv4.n0.c(v3.class))).aa(strO0).f276212d) <= 0) {
            r().invoke(h(300005, "timeout is invalid"));
            return;
        }
        HashMap map = new HashMap();
        map.put(a(), taskId);
        r().invoke(l(map));
        c(data, taskId, strOptString, strO0);
    }

    public final void t(MBJsEventBase event) {
        o.g(event, "event");
        h0 h0Var = (h0) this.f295323a;
        if (h0Var != null) {
            h0Var.C(event);
        }
    }
}
