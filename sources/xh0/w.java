package xh0;

import android.view.Surface;
import com.tencent.rtmp.ui.TXCloudVideoView;
import wq4.b02;
import wq4.jp1;
import wq4.rz3;

/* loaded from: classes13.dex */
public interface w extends sb5.m {
    static /* synthetic */ void A(w wVar, String str, int i16, rz3 rz3Var, b02 b02Var, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPlay");
        }
        if ((i17 & 8) != 0) {
            b02Var = null;
        }
        b02 b02Var2 = b02Var;
        if ((i17 & 16) != 0) {
            z16 = false;
        }
        ((t) wVar).M(str, i16, rz3Var, b02Var2, z16);
    }

    static /* synthetic */ void L(w wVar, TXCloudVideoView tXCloudVideoView, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPlayerView");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        ((t) wVar).I(tXCloudVideoView, aVar);
    }

    static /* synthetic */ void s(w wVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPlay");
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        ((t) wVar).O(z16, z17, z18);
    }

    static /* synthetic */ void t(w wVar, jp1 jp1Var, b02 b02Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPlay");
        }
        if ((i16 & 2) != 0) {
            b02Var = null;
        }
        ((t) wVar).N(jp1Var, b02Var);
    }

    static /* synthetic */ void y(w wVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        ((t) wVar).v(z16);
    }

    void F(String str);

    void callExperimentalAPI(String str);

    void n(Surface surface, int i16, int i17);

    void q(TXCloudVideoView tXCloudVideoView, int i16, int i17);

    void r(int i16, int i17);
}
