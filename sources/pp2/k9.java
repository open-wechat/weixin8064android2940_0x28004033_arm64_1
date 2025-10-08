package pp2;

import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public interface k9 extends d05.c {
    static /* synthetic */ h42.c O0(k9 k9Var, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeedEventDispatcher");
        }
        if ((i17 & 1) != 0) {
            i16 = -1;
        }
        return ((jz) k9Var).L3(i16);
    }

    static g42.d R(k9 k9Var, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeedEventSubscriber");
        }
        if ((i17 & 1) != 0) {
            i16 = -1;
        }
        jz jzVar = (jz) k9Var;
        return jzVar.Y3() ? i16 == -1 ? jzVar.P3(jzVar.f126823d) : jzVar.P3(i16) : jzVar.F;
    }
}
