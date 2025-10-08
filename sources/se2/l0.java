package se2;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import uk2.g2;

/* loaded from: classes3.dex */
public final class l0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f355045a;

    /* renamed from: b, reason: collision with root package name */
    public final g2 f355046b;

    public l0(i0 plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f355045a = new WeakReference(plugin);
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0 = plugin.X0();
        this.f355046b = k0VarX0 != null ? new g2(k0VarX0, "") : null;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.o.g(value, "value");
        m2.j("VisitorLotteryCardDoneWidget", "navigate back with value ".concat(value), null);
        try {
            JSONObject jSONObject = new JSONObject(value);
            boolean z16 = true;
            if (jSONObject.optInt("is_claim_prize", 0) == 1) {
                if (jSONObject.optInt("accept") != 1) {
                    z16 = false;
                }
                if (z16) {
                    m2.j("VisitorLotteryCardDoneWidget", "accepted", null);
                    i0 i0Var = (i0) this.f355045a.get();
                    if (i0Var != null) {
                        i0Var.t1(new k0(i0Var));
                    }
                }
            } else {
                g2 g2Var = this.f355046b;
                if (g2Var != null) {
                    g2Var.onReceiveValue(value);
                }
            }
        } catch (Exception e16) {
            m2.n("VisitorLotteryCardDoneWidget", e16, "parse back value failed", new Object[0]);
        }
    }
}
