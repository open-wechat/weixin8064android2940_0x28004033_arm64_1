package bn3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import tw4.u7;

/* loaded from: classes.dex */
public final class e extends cn3.c {

    /* renamed from: e */
    public static final e f17128e = new e();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("content");
        if (str == null) {
            str = "";
        }
        m2.j("MicroMsg.JsApiCopy", "ScanJsApi-Call:copy content: %s", str);
        b0.d(a3.f181960a, str, str, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f25505d == 0 || System.currentTimeMillis() - this.f25505d >= 2000) {
            this.f25505d = jCurrentTimeMillis;
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            Context context = env.f247396a;
            u7.m(context, context.getString(R.string.st));
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "copy";
    }
}
