package vh4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.autogen.events.SetMPHalfScreenNotAnimEvent;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.Map;

/* loaded from: classes.dex */
public final class y extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y f381881d = new y();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.RemoveWebViewPageJSApi", "handleMsg params:" + msg.f247333a, null);
        Map map = msg.f247333a;
        boolean zC = o1.c(map, "animated", true);
        o1.d(map, oa.b.INDEX, 0);
        String strE = o1.e(map, "docInfo");
        if (strE == null) {
            strE = "";
        }
        Context context = env.f247396a;
        if (context instanceof Activity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (!zC) {
                new SetMPHalfScreenNotAnimEvent().e();
            }
            ah0.v.T(0L, new x(activity, strE));
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "removeWebviewPage";
    }
}
