package r03;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String cmd, JSONObject jsonObject) {
        super(cmd, jsonObject);
        kotlin.jvm.internal.o.g(cmd, "cmd");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
    }

    @Override // r03.a
    public void a(CountDownLatch latch) throws JSONException {
        kotlin.jvm.internal.o.g(latch, "latch");
        m2.j(this.f341288b, "begin " + this.f341287a, null);
        String string = this.f341287a.getString(this.f341289c);
        if (this.f341290d > 0) {
            ((t0) t0.f344539d).j(new c(string, this), this.f341290d);
        } else {
            WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(string, null);
            String str = this.f341288b;
            StringBuilder sb6 = new StringBuilder("null ");
            sb6.append(wxaLiteAppInfoX != null);
            m2.j(str, sb6.toString(), null);
            if (wxaLiteAppInfoX != null) {
                z0.r().J(wxaLiteAppInfoX);
            }
            n.f341303a.c(this.f341287a, true, "");
        }
        latch.countDown();
    }
}
