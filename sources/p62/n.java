package p62;

import android.content.res.AssetManager;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class n implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ o f324976d;

    public n(o oVar) {
        this.f324976d = oVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        o oVar = this.f324976d;
        MMPAGView mMPAGView2 = oVar.f324998g;
        if (mMPAGView2 != null) {
            mMPAGView2.n();
        }
        MMPAGView mMPAGView3 = oVar.f324998g;
        if (mMPAGView3 != null) {
            AssetManager assets = oVar.f324996e.getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView3.k(assets, "finder_live_allowance_gift_bubble_icon_2.pag");
        }
        MMPAGView mMPAGView4 = oVar.f324998g;
        if (mMPAGView4 != null) {
            mMPAGView4.setRepeatCount(0);
        }
        MMPAGView mMPAGView5 = oVar.f324998g;
        if (mMPAGView5 != null) {
            mMPAGView5.setProgress(0.0d);
        }
        MMPAGView mMPAGView6 = oVar.f324998g;
        if (mMPAGView6 != null) {
            mMPAGView6.g();
        }
        MMPAGView mMPAGView7 = oVar.f324998g;
        if (mMPAGView7 != null) {
            mMPAGView7.d();
        }
        MMPAGView mMPAGView8 = oVar.f324998g;
        if (mMPAGView8 != null) {
            mMPAGView8.i(this);
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
