package ck0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes14.dex */
public final class f implements v1 {

    /* renamed from: d */
    public final /* synthetic */ MMPAGView f24405d;

    public f(MMPAGView mMPAGView) {
        this.f24405d = mMPAGView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        m2.j("MicroMsg.MBBootsPlayPagManager", "stop here", null);
        MMPAGView mMPAGView2 = this.f24405d;
        mMPAGView2.n();
        m2.j(mMPAGView2.f200011d, "freeCache useRfx:" + mMPAGView2.useRfx, null);
        mMPAGView2.f200013f.freeCache();
        mMPAGView2.f200012e.freeCache();
        mMPAGView2.i(this);
        mMPAGView2.setVisibility(4);
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
