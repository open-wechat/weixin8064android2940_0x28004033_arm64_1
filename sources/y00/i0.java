package y00;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes4.dex */
public interface i0 {
    static /* synthetic */ void a(i0 i0Var, di5.q qVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopCurrentView");
        }
        if ((i16 & 1) != 0) {
            qVar = null;
        }
        ((fg2.i0) i0Var).K(qVar);
    }

    static /* synthetic */ void b(i0 i0Var, FinderObject finderObject, View view, di5.a aVar, di5.a aVar2, di5.p pVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playFinderLive");
        }
        ((fg2.i0) i0Var).F(finderObject, view, (i16 & 4) != 0 ? null : aVar, (i16 & 8) != 0 ? null : aVar2, (i16 & 16) != 0 ? null : pVar, (i16 & 32) != 0 ? false : z16);
    }

    static void c(i0 i0Var, di5.q qVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearAndStopPlayer");
        }
        if ((i16 & 1) != 0) {
            qVar = null;
        }
        fg2.i0 i0Var2 = (fg2.i0) i0Var;
        i0Var2.m();
        i0Var2.K(qVar);
    }
}
