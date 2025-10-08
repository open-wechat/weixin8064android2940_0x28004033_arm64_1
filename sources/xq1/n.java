package xq1;

import com.tencent.mm.modelbase.n1;

/* loaded from: classes12.dex */
public interface n {
    static void a(n nVar, n1 netSceneData, boolean z16, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: netSceneErr");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        vq1.s sVar = (vq1.s) nVar;
        sVar.getClass();
        kotlin.jvm.internal.o.g(netSceneData, "netSceneData");
        sVar.n(netSceneData, z16, i16);
    }
}
