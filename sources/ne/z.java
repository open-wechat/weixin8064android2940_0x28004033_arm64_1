package ne;

import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.s6;
import com.tencent.mm.plugin.appbrand.page.u2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class z implements s6 {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f310705d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f310706e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f310707f;

    public z(y yVar, u2 u2Var, int i16) {
        this.f310706e = u2Var;
        this.f310707f = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        u2 u2Var;
        if (this.f310705d.getAndSet(true) || (u2Var = this.f310706e) == null) {
            return;
        }
        u2Var.q(this.f310707f, qd.NAVIGATE_BACK, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.q4
    public void v5(boolean z16) {
    }
}
