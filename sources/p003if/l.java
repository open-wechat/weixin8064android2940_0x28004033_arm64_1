package p003if;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269703d;

    public l(f fVar) {
        this.f269703d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        f fVar = this.f269703d;
        m2.j(fVar.B(), "*** handler(%s) handleWebViewForeground", fVar.q());
        fVar.S = false;
        if (fVar.T) {
            z16 = false;
        } else {
            AtomicBoolean atomicBoolean = fVar.U;
            z16 = atomicBoolean != null && atomicBoolean.get();
            fVar.U = null;
        }
        fVar.B();
        if (!fVar.T && fVar.G() && !fVar.D) {
            m2.j(fVar.B(), "handleWebViewForeground, requestFocus", null);
            fVar.f269671x1.requestFocus();
        }
        if (fVar.t()) {
            return;
        }
        m2.j(fVar.B(), "handleWebViewForeground, resume playing", null);
        if (fVar.f269646h != null && fVar.f269675z && z16) {
            m2.j(fVar.B(), "handleWebViewForeground runnable, video playing when enter background", null);
            fVar.K(false, false);
        }
    }
}
