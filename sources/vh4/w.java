package vh4;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.stub.z0;
import gj4.y2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class w extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w f381878d = new w();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        z0 z0VarB;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Map map = msg.f247333a;
        if (!map.containsKey("bizName") || !map.containsKey("bizKey")) {
            return false;
        }
        Object obj = msg.f247333a.get("bizName");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        si4.c cVar = si4.d.f356659a;
        int iB = cVar.b((String) obj);
        Object obj2 = msg.f247333a.get("bizKey");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        cVar.f(iB, str, env.f247396a);
        if (iB == 30 && (z0VarB = env.b()) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("bizKey", str);
            z0VarB.callback(163, bundle);
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", new HashMap());
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "removeMinimizeTask";
    }
}
