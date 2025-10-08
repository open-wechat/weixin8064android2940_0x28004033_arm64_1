package s65;

import com.tencent.mm.rfx.RfxPagFrameInfo;
import com.tencent.mm.rfx.RfxPagView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class e2 implements com.tencent.mm.rfx.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f352399a;

    public e2(MMPAGView mMPAGView) {
        this.f352399a = mMPAGView;
    }

    @Override // com.tencent.mm.rfx.i
    public void a(RfxPagView rfxPagView) {
        int i16;
        MMPAGView mMPAGView = this.f352399a;
        if (!mMPAGView.getUseRfx() || (i16 = mMPAGView.f200025u) == 0) {
            return;
        }
        k2.f352543a.a(rfxPagView, mMPAGView.f200026v, i16);
        mMPAGView.f200022r = 0;
        mMPAGView.f200023s = 0.0d;
        mMPAGView.f200025u = 0;
        mMPAGView.f200026v = 0.0d;
    }

    @Override // com.tencent.mm.rfx.i
    public void b(RfxPagView rfxPagView) {
    }

    @Override // com.tencent.mm.rfx.i
    public void c(RfxPagView rfxPagView) {
    }

    @Override // com.tencent.mm.rfx.i
    public void d(RfxPagView rfxPagView) {
        int i16;
        MMPAGView mMPAGView = this.f352399a;
        if (!mMPAGView.getUseRfx() || (i16 = mMPAGView.f200025u) == 0) {
            return;
        }
        k2.f352543a.a(rfxPagView, mMPAGView.f200026v, i16);
        mMPAGView.f200022r = 0;
        mMPAGView.f200023s = 0.0d;
        mMPAGView.f200025u = 0;
        mMPAGView.f200026v = 0.0d;
    }

    @Override // com.tencent.mm.rfx.i
    public void e(RfxPagView rfxPagView, RfxPagFrameInfo rfxPagFrameInfo) {
        MMPAGView mMPAGView = this.f352399a;
        if (mMPAGView.getUseRfx() && rfxPagFrameInfo != null && mMPAGView.f200024t) {
            mMPAGView.f200025u++;
            mMPAGView.f200026v += (int) rfxPagFrameInfo.frameCpuTimeCost;
        }
    }

    @Override // com.tencent.mm.rfx.i
    public void f(RfxPagView rfxPagView) {
        MMPAGView mMPAGView = this.f352399a;
        if (mMPAGView.getUseRfx()) {
            mMPAGView.f200024t = true;
        }
    }
}
