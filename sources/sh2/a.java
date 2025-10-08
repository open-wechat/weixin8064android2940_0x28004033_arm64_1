package sh2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.d0;
import fk2.g0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class a extends aq2.c {

    /* renamed from: e, reason: collision with root package name */
    public int f356462e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String traceName) {
        super(traceName);
        o.g(traceName, "traceName");
    }

    @Override // aq2.c
    public void b(String node) throws JSONException {
        o.g(node, "node");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        super.b(node);
        g0 g0Var = g0.f230330a;
        g0Var.e(this.f356462e);
        int i16 = this.f356462e;
        JSONObject jSONObjectD = d();
        d0 d0VarC = g0Var.c(i16, false);
        if (d0VarC != null) {
            d0VarC.f230241g = jSONObjectD;
        }
        m2.j("NearbyHomeTimeConsumingTrace", "time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }
}
