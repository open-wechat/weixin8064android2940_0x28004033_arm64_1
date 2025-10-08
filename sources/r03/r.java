package r03;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public final class r extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f341317e;

    /* renamed from: f, reason: collision with root package name */
    public final String f341318f;

    /* renamed from: g, reason: collision with root package name */
    public final String f341319g;

    /* renamed from: h, reason: collision with root package name */
    public final String f341320h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String cmd, JSONObject jsonObject) {
        super(cmd, jsonObject);
        kotlin.jvm.internal.o.g(cmd, "cmd");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        this.f341317e = "checkUpdate";
        this.f341318f = "syncCheckUpdate";
        this.f341319g = WxaLiteAppInfo.KEY_PAGE;
        this.f341320h = "query";
    }

    @Override // r03.a
    public void a(CountDownLatch latch) {
        kotlin.jvm.internal.o.g(latch, "latch");
        m2.j(this.f341288b, "begin " + this.f341287a, null);
        h0 h0Var = new h0();
        Bundle bundle = new Bundle();
        h0Var.f292782d = bundle;
        bundle.putString("appId", this.f341287a.getString(this.f341289c));
        if (this.f341287a.has(this.f341319g)) {
            ((Bundle) h0Var.f292782d).putString(ConstantsKinda.INTENT_LITEAPP_PATH, this.f341287a.getString(this.f341319g));
        }
        if (this.f341287a.has(this.f341320h)) {
            ((Bundle) h0Var.f292782d).putString("query", this.f341287a.getString(this.f341320h));
        }
        c0 c0Var = new c0();
        c0Var.f292771d = this.f341287a.getBoolean(this.f341317e);
        c0 c0Var2 = new c0();
        c0Var2.f292771d = this.f341287a.getBoolean(this.f341318f);
        if (this.f341290d <= 0) {
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).ae(a3.f181960a, (Bundle) h0Var.f292782d, c0Var.f292771d, c0Var2.f292771d, new q(this, latch));
        } else {
            ((t0) t0.f344539d).j(new p(h0Var, c0Var, c0Var2, this), this.f341290d);
            latch.countDown();
        }
    }
}
