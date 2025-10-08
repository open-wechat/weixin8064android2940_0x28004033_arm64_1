package cl0;

import bv4.n0;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$SampleRate;
import com.tencent.mm.sdk.platformtools.m2;
import nk0.x;
import y33.i;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicSclViewContainer f24610d;

    public c(MagicSclViewContainer magicSclViewContainer) {
        this.f24610d = magicSclViewContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MagicSclViewContainer magicSclViewContainer = this.f24610d;
        x frameSet = magicSclViewContainer.getFrameSet();
        m2.j("MicroMsg.MagicSclViewContainer", "need check frameset is bind:" + frameSet, null);
        if (frameSet != null) {
            m2.j("MicroMsg.MagicSclViewContainer", frameSet + " bind status is:" + frameSet.e(), null);
            if (frameSet.e()) {
                return;
            }
            i iVar = (i) n0.c(i.class);
            if (iVar != null) {
                iVar.xb("MagicAdMiniProgramNotExecutedOnLayout", 1, frameSet.toString(), IMagicBrushMonitor$SampleRate.OneTenth.getValue());
            }
            magicSclViewContainer.requestLayout();
        }
    }
}
