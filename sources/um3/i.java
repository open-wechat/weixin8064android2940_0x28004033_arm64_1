package um3;

import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class i implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374360d;

    public i(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374360d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        int i16 = RtosWatchLoginUI.f149253J;
        RtosWatchLoginUI rtosWatchLoginUI = this.f374360d;
        rtosWatchLoginUI.I.postUI(new t(rtosWatchLoginUI));
        rtosWatchLoginUI.finish();
    }
}
