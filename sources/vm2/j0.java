package vm2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public interface j0 {
    static /* synthetic */ void a(j0 j0Var, FinderJumpInfo finderJumpInfo, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSelectItem");
        }
        if ((i16 & 1) != 0) {
            finderJumpInfo = null;
        }
        ((b) j0Var).h(finderJumpInfo);
    }

    void b();
}
