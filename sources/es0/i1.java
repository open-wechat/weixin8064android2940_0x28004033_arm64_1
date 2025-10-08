package es0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import j1.d4;

/* loaded from: classes3.dex */
public final class i1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public MMPAGView f223406d;

    @Override // j1.d4
    public void a() {
        MMPAGView mMPAGView;
        m2.j("MicroMsg.ComposePagView", "onRemembered", null);
        MMPAGView mMPAGView2 = this.f223406d;
        boolean z16 = false;
        if (mMPAGView2 != null && !mMPAGView2.f()) {
            z16 = true;
        }
        if (!z16 || (mMPAGView = this.f223406d) == null) {
            return;
        }
        mMPAGView.g();
    }

    @Override // j1.d4
    public void c() {
        m2.j("MicroMsg.ComposePagView", "onAbandoned", null);
        d();
    }

    @Override // j1.d4
    public void d() {
        m2.j("MicroMsg.ComposePagView", "onForgotten", null);
        MMPAGView mMPAGView = this.f223406d;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
    }
}
