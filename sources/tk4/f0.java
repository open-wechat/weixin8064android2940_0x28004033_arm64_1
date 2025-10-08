package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365242d;

    public f0(z0 z0Var) {
        this.f365242d = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        z0 z0Var = this.f365242d;
        if (!z0Var.N) {
            AtomicBoolean atomicBoolean = z0Var.Y;
            if (!(atomicBoolean != null ? atomicBoolean.get() : false)) {
                m2.j(z0Var.x(), "handleWebViewBackground, video not auto pause, ignore resume, type:%s", z0Var.f298015e);
                return;
            } else {
                m2.j(z0Var.x(), "handleWebViewBackground, video not auto pause, try resume, type:%s", z0Var.f298015e);
                z0Var.A(false, true);
                return;
            }
        }
        m71.e eVar = z0Var.f365315n;
        if (eVar != null && z0Var.f365323u && z0Var.Y == null) {
            boolean z16 = eVar.isPlaying();
            z0Var.Y = new AtomicBoolean(z16);
            m2.j(z0Var.x(), "handleWebViewBackground runnable, video playing state when enter background:%s", Boolean.valueOf(z16));
            z0Var.z();
        }
    }
}
