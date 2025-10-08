package ia4;

import com.tencent.mm.plugin.transvoice.ui.TransVoicePanelLayout;

/* loaded from: classes7.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f269002d;

    public w(l0 l0Var) {
        this.f269002d = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TransVoicePanelLayout transVoicePanelLayout = this.f269002d.f268971m;
        if (transVoicePanelLayout != null) {
            transVoicePanelLayout.requestLayout();
        }
    }
}
