package r03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public final class h extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f341299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String cmd, JSONObject jsonObject) {
        super(cmd, jsonObject);
        kotlin.jvm.internal.o.g(cmd, "cmd");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        this.f341299e = "url";
    }

    @Override // r03.a
    public void a(CountDownLatch latch) throws JSONException {
        kotlin.jvm.internal.o.g(latch, "latch");
        m2.j(this.f341288b, "begin " + this.f341287a, null);
        String string = this.f341287a.getString(this.f341289c);
        h0 h0Var = new h0();
        h0Var.f292782d = "";
        if (this.f341287a.has(this.f341299e)) {
            String string2 = this.f341287a.getString(this.f341299e);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            h0Var.f292782d = string2;
        }
        g gVar = new g(string, new f(this, latch));
        if (this.f341290d <= 0) {
            gVar.invoke(h0Var.f292782d);
            return;
        }
        ((t0) t0.f344539d).j(new e(gVar, h0Var), this.f341290d);
        latch.countDown();
    }
}
