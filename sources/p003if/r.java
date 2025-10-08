package p003if;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269719d;

    public r(f fVar) {
        this.f269719d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        f fVar = this.f269719d;
        fVar.T = false;
        fVar.W = false;
        if (fVar.S) {
            z16 = false;
        } else {
            AtomicBoolean atomicBoolean = fVar.U;
            z16 = atomicBoolean != null && atomicBoolean.get();
            fVar.U = null;
        }
        m2.j(fVar.B(), "onRuntimeEnterForeground, mWebViewInBackground: " + fVar.S, null);
        if (!fVar.S && fVar.G() && !fVar.D) {
            m2.j(fVar.B(), "onRuntimeEnterForeground, requestFocus", null);
            fVar.f269671x1.requestFocus();
        }
        if (z16) {
            if (fVar.t()) {
                m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onRuntimeEnterForeground, cancel resume playing when relaunch", null);
            } else {
                m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onRuntimeEnterForeground, isPlayingWhenEnterBackground, try resume", null);
                fVar.K(false, true);
            }
        }
    }
}
