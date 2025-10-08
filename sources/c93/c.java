package c93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes9.dex */
public interface c {
    static /* synthetic */ void f(c cVar, MultiTaskInfo multiTaskInfo, k75.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFloatBallInfoChanged");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        cVar.h(multiTaskInfo, aVar);
    }

    void h(MultiTaskInfo multiTaskInfo, k75.a aVar);
}
