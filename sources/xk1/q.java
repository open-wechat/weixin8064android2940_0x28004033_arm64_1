package xk1;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f424394a;

    public q(d0 d0Var) {
        this.f424394a = d0Var;
    }

    @JavascriptInterface
    public final String __getString() {
        String str = this.f424394a.V1;
        if (str != null) {
            r6 r6VarC = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.c(p1.f89029e, str);
            return r6VarC != null ? s6.b(r6VarC, null, 1, null) : "";
        }
        kotlin.jvm.internal.o.o("contentId");
        throw null;
    }

    @JavascriptInterface
    public final void __log(String str) throws JSONException {
        JSONObject jSONObject;
        d0 d0Var = this.f424394a;
        d0Var.getClass();
        if (str == null || (jSONObject = new JSONObject(str).getJSONObject("err")) == null) {
            return;
        }
        int i16 = jSONObject.getInt("errCode");
        String string = jSONObject.getString("msg");
        String strB1 = d0Var.B1();
        StringBuilder sb6 = new StringBuilder("onWebLog:");
        String str2 = d0Var.V1;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("contentId");
            throw null;
        }
        sb6.append(str2);
        sb6.append(',');
        sb6.append(i16);
        sb6.append(',');
        sb6.append(string);
        m2.e(strB1, sb6.toString(), null);
        tj4.a.c(114);
    }
}
