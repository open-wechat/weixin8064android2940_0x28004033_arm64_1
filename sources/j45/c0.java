package j45;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes12.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f276803d;

    public c0(VASCommonFragment vASCommonFragment) {
        this.f276803d = vASCommonFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VASCommonFragment vASCommonFragment = this.f276803d;
        m2.j(vASCommonFragment.getF197751d(), "oneShotPreDraw Call!!", null);
        vASCommonFragment.startPostponedEnterTransition();
    }
}
