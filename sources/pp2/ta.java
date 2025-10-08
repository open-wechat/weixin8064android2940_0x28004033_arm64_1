package pp2;

import com.tencent.mm.plugin.finder.view.tp;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public interface ta {
    static /* synthetic */ void a(ta taVar, boolean z16, boolean z17, FinderObject finderObject, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoLive");
        }
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        ((tp) taVar).c(z16, z17, finderObject, i16);
    }
}
