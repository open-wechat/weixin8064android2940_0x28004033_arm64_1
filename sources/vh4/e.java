package vh4;

import bv4.n0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import gj4.y2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class e extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f381828d = new e();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Map map = msg.f247333a;
        if (!map.containsKey("bizName") || !map.containsKey("bizKey")) {
            return false;
        }
        Object obj = msg.f247333a.get("bizName");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        int i16 = (!kotlin.jvm.internal.o.b(str, "k1kVideo") && kotlin.jvm.internal.o.b(str, oa.a.SEARCH)) ? 30 : 27;
        Object obj2 = msg.f247333a.get("bizKey");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        String str2 = msg.f247558c;
        String str3 = msg.f247564i + ":ok";
        HashMap map2 = new HashMap();
        com.tencent.mm.plugin.multitask.l0 l0Var = (com.tencent.mm.plugin.multitask.l0) n0.c(com.tencent.mm.plugin.multitask.l0.class);
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = (String) obj2;
        multiTaskInfo.field_type = i16;
        map2.put("data", Integer.valueOf(((p1) l0Var).sa(multiTaskInfo) ? 1 : 0));
        env.f247399d.c(str2, str3, map2);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "isTaskMinimized";
    }
}
