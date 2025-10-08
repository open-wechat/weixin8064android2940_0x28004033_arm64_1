package oq2;

import com.tencent.mm.plugin.flash.view.FaceNumberView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceNumberView f321418d;

    public c(FaceNumberView faceNumberView) {
        this.f321418d = faceNumberView;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FaceFlashManagerNumberView", "release", null);
        FaceNumberView faceNumberView = this.f321418d;
        faceNumberView.f129078f.cancel();
        faceNumberView.f129077e.clearAnimation();
    }
}
